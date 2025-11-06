package Entidades.Bro;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Entidad;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Entidades.Plataformas.PlataformaQuebradiza;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Entidades.Skin;
import Grafica.ConstantesTeclado;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Jugador;
import Juego.Nivel.Nivel;
import States.EstadoBro.*;
import Utilities.Pair;
import Visitor.MovibleColisionante;
import java.util.HashSet;
import java.util.Set;

public class Bro extends Entidad implements MovibleColisionante {

    protected Jugador jugador;

    private static final int DANIO_BASE = 1;
    private static final int VELOCIDAD_BASE_X = 5;
    private static final int VELOCIDAD_BASE_Y = 0;

    private boolean tocandoEscalera;
    private boolean invulnerable;
    protected int danio;
    protected Pair<Integer,Integer> velocidadActual;
    protected Pair<Integer,Integer> checkpoint;

    private EstadoBro estadoActual;

    private Set<Character> teclasPresionadas;
    private Set<Character> teclasUnicas;

    public Bro (int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        danio = DANIO_BASE;
        velocidadActual = new Pair<>(VELOCIDAD_BASE_X, VELOCIDAD_BASE_Y);
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES*2/3, ConstantesVista.TAMANIO_TILES-2};
        teclasPresionadas = new HashSet<>();
        teclasUnicas = new HashSet<>();
        estadoActual = new EstadoBroApareciendo(this);
        invulnerable = false;
        tocandoEscalera = false;
    }

    public void setJugadorActual(Jugador jugadorActual){
        jugador = jugadorActual;
    }

    public void agregarVida(){
        jugador.sumarVida();
    }

    public void restarVida(){ //TODO SACAR EFECTOS TAMBIEN
        if (!invulnerable){
            setEstado(new EstadoBroMuriendo(this));
            jugador.restarVida();
            invulnerable = true;
            
            nivel.purgarNoMatables();
            nivel.purgarEfectos();
            if (jugador.getVidas() == 0) {
                eliminarse();
            }
            
            observer.actualizar();
        }
        
    }

    public void accionar(){ 
        estadoActual.accionar();
    }

    public void moverAIzquierda(){
        xyposition.setFirst(xyposition.getFirst() - velocidadActual.getFirst());

        if(tocandoPiso){
            setEstado(new EstadoBroCaminando(this));
        }
        direccion = ConstantesTeclado.IZQUIERDA;
    }

    public void moverADerecha(){
        xyposition.setFirst(xyposition.getFirst() + velocidadActual.getFirst());

        if(tocandoPiso){
            setEstado(new EstadoBroCaminando(this));
        }
        direccion = ConstantesTeclado.DERECHA;
    }

    public void saltar(){
        if(tocandoPiso){
            velocidadActual.setSecond(ConstantesJuego.ALTURA_SALTO);
            tocandoPiso = false;
            estadoActual = new EstadoBroSaltando(this);
        }
    }

    public void invocar(){
        setEstado(new EstadoBroAtacando(this));
        observer.actualizar();
        switch (direccion){
            case 'r' -> {
                nivel.getCreadorDeEntidad().createEntity('s', xyposition.getFirst()-hitbox[0]/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2,direccion);
            }
            case 'l' -> {
                nivel.getCreadorDeEntidad().createEntity('s', xyposition.getFirst()-hitbox[0]/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2,direccion);
            }
        }
    }

    public Pair<Integer,Integer> getVelocidad(){
        return velocidadActual;
    }

    public void setVelocidad(int velocidadX, int velocidadY){
        velocidadActual.setFirst(velocidadX);
        velocidadActual.setSecond(velocidadY);
    }

    public void setDanio(int danio){
        this.danio=danio;
    }

    public void setDireccion(char direccion) {
        this.direccion = direccion;
    }

    public void visitPowerUp(PowerUp powerUp){
        powerUp.aplicarEfecto();
    }

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){
        enemigo.visitBro(this);
    }

    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        enemigo.visitBro(this);
    }

    public void visitBolaDeNieve(BolaDeNieve boladenieve){}

    public void visitBro(Bro bro){}

    public void visitTrampa(Trampa trampa){
        restarVida();
    }

    public void visitParedDestructible(ParedDestructible paredDestructible){
    
       int xPared = paredDestructible.getPosition().getFirst();
        int yPared = paredDestructible.getPosition().getSecond();
    
       if (xPared-paredDestructible.getHitBox()[0]/2>xyposition.getFirst()+hitbox[0]/3) {
            xyposition.setFirst(xPared - paredDestructible.getHitBox()[0]/2 - hitbox[0]/2 - velocidadActual.getFirst());
            direccion = 'l';
        } else if (xPared+paredDestructible.getHitBox()[0]/2<xyposition.getFirst()-hitbox[0]/3) {
            xyposition.setFirst(xPared + paredDestructible.getHitBox()[0]/2 + hitbox[0]/2 + velocidadActual.getFirst());
            direccion = 'r';
        } else if (yPared-paredDestructible.getHitBox()[1]/2>xyposition.getSecond()+hitbox[1]/3){
            xyposition.setSecond(yPared - paredDestructible.getHitBox()[1]/2 - hitbox[1]/2);
            velocidadActual.setSecond(0);

        } else if (yPared+paredDestructible.getHitBox()[1]/2<xyposition.getSecond()-hitbox[1]/3){
            xyposition.setSecond(yPared + paredDestructible.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

    public void visitEscalera(Escalera escalera){
        if(teclasPresionadas.contains(ConstantesTeclado.ARRIBA) || teclasPresionadas.contains(ConstantesTeclado.ABAJO)){
            estadoActual = new EstadoBroEscalando(this);
            tocandoEscalera = true;
        }
    }

    public void visitPared(Pared pared) {
        int xPared = pared.getPosition().getFirst();
        int yPared = pared.getPosition().getSecond();
    
       if (xPared-pared.getHitBox()[0]/2>xyposition.getFirst()+hitbox[0]/3) {
            xyposition.setFirst(xPared - pared.getHitBox()[0]/2 - velocidadActual.getFirst() - hitbox[0]/2);
            direccion = 'l';
        } else if (xPared+pared.getHitBox()[0]/2<xyposition.getFirst()-hitbox[0]/3) {
            xyposition.setFirst(xPared + pared.getHitBox()[0]/2 + velocidadActual.getFirst() + hitbox[0]/2);
            direccion = 'r';
        } else if (yPared-pared.getHitBox()[1]/2>xyposition.getSecond()+hitbox[1]/3){
            xyposition.setSecond(yPared - pared.getHitBox()[1]/2 - hitbox[1]/2);
            velocidadActual.setSecond(0);

        } else if (yPared+pared.getHitBox()[1]/2<xyposition.getSecond()-hitbox[1]/3){
            xyposition.setSecond(yPared + pared.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        int yPlataforma = plataformaMovil.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaMovil.getHitBox()[1]/2) {
            xyposition.setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }

        if( velocidadActual.getSecond()==0 && xyposition.getSecond()> yPlataforma){
            velocidadActual.setSecond(plataformaMovil.getVelocidad().getSecond());
            velocidadActual.setFirst(plataformaMovil.getVelocidad().getFirst());
            xyposition.setFirst(plataformaMovil.getPosition().getFirst());
        }
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]/2) {
            xyposition.setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        int yPlataforma = plataformaQuebradiza.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaQuebradiza.getHitBox()[1]/2) {
            
            xyposition.setSecond(yPlataforma + plataformaQuebradiza.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;

            // TODO: hacer que se elimine con retraso
            plataformaQuebradiza.eliminarse();
        }
    }

    public void visitProyectil(Proyectil proyectil) {
        proyectil.visitBro(this);
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
         if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]/2) {
            
            xyposition.setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;

            // TODO: arreglar esto
            if (direccion == ConstantesTeclado.DERECHA) {
                xyposition.setFirst(xyposition.getFirst()+2); // si va derecha, lo mueve adicionalmente otras 2 unidades
            }
            else {
                xyposition.setFirst(xyposition.getFirst()-2); // si va izquierda, lo mueve adicionalmente otras 2 unidades
            }
        }
    }

    public void alterarDanio(int danio){
        this.danio += danio;
    }

    public void alterarVelocidad(int velocidadX, int velocidadY){
        int velocidadNuevaX = velocidadActual.getFirst()+velocidadX;
        int velocidadNuevaY = velocidadActual.getSecond()+velocidadY;
        velocidadActual.setFirst(velocidadNuevaX);
        velocidadActual.setSecond(velocidadNuevaY);
    }

    public void resetarVelocidad(){
        velocidadActual.setFirst(VELOCIDAD_BASE_X);
    }

    public void resetearDanio(){
        danio = DANIO_BASE;
    }

    public void agregarPuntaje(int puntaje){
        jugador.sumarPuntaje(puntaje);
    }

    public void setCheckpoint(Pair<Integer,Integer> nuevoCheckpointXY){
        checkpoint = nuevoCheckpointXY.clonePair();
    }

    public void accept(MovibleColisionante colisionante){
        colisionante.visitBro(this);
    }

    public void volverAlCheckpoint(){
        tocandoPiso = true;
        xyposition = checkpoint.clonePair();
        observer.actualizar();
    }

    public void aplicarGravedad() {
        if(!tocandoPiso && !tocandoEscalera && velocidadActual.getSecond()>=ConstantesJuego.VELOCIDAD_MAXIMA_CAIDA){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
        } 

        tocandoEscalera = false;
        nivel.chequearColisiones(this);
        xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
    }

    public void addATeclas(Character c){
        if(!teclasPresionadas.contains(c)){
            teclasUnicas.add(c);
        }
        teclasPresionadas.add(c);
    }

    public void removeATeclas(Character c){
        teclasPresionadas.remove(c);
        teclasUnicas.remove(c);
    }

    public Set<Character> getTeclasPresionadas(){return teclasPresionadas;}

    public Set<Character> getTeclasUnicas(){return teclasUnicas;}

    public boolean getTocandoPiso(){return tocandoPiso;}

    public void setInvulnerable(boolean invulnerable){
        this.invulnerable = invulnerable;
    }

    public boolean getInvulnerable() {return invulnerable; }

    public Pair<Integer,Integer> getCheckpoint(){return checkpoint;}

    public boolean getTocandoEscalera() {
        return tocandoEscalera;
    }

    public void setEstado(EstadoBro estadoActual){
        this.estadoActual = estadoActual;
    }

    public int getDanio(){
        return danio;
    }

}