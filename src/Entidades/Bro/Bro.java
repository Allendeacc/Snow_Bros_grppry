package Entidades.Bro;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Enemigos.Enemigo;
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

    private Set<Character> teclasPresionadas;
    private Set<Character> teclasUnicas;

    public Bro (int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        danio = DANIO_BASE;
        velocidadActual = new Pair<>(VELOCIDAD_BASE_X, VELOCIDAD_BASE_Y);
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES*2/3, ConstantesVista.TAMANIO_TILES};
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
        ((EstadoBro) estadoActual).accionar();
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

    public void visitEnemigo(Enemigo enemigo){
        enemigo.visitBro(this);
        // if(enemigo.getClaveEstado() == "frozen"){
        //     enemigo.visitBro(this); //El enemigo debe manejar el movimiento propio
        //     // Si el bro choca con el enemigo congelado sale para la direccion donde mira el bro
        // } else if (enemigo.getClaveEstado() != "semi-frozen"){
        //     restarVida();
        // }//Lo tengo tengo que pasar a visitBro de enemigo
    }

    public void visitBolaDeNieve(BolaDeNieve boladenieve){}

    public void visitBro(Bro bro){}

    public void visitTrampa(Trampa trampa){
        restarVida();
    }

    public void visitParedDestructible(ParedDestructible paredDestructible){
        if (paredDestructible.getPosition().getFirst()>xyposition.getFirst()) {
            xyposition.setFirst(paredDestructible.getPosition().getFirst()-hitbox[0]);
        } 
        else {
            xyposition.setFirst(paredDestructible.getPosition().getFirst()+hitbox[0]);
        }
    }

    public void visitEscalera(Escalera escalera){
        if(teclasPresionadas.contains(ConstantesTeclado.ARRIBA) || teclasPresionadas.contains(ConstantesTeclado.ABAJO)){
            estadoActual = new EstadoBroEscalando(this);
            tocandoEscalera = true;
        }
    }

    public void visitPared(Pared pared) {
        int mitadAnchoEntidad = hitbox[0] / 2;
        int mitadAnchoPared = pared.getHitBox()[0] / 2;
    
        if (pared.getPosition().getFirst() > xyposition.getFirst()) {
            // La pared está a la derecha
            xyposition.setFirst(pared.getPosition().getFirst() - (mitadAnchoEntidad + mitadAnchoPared));
        } else {
            // La pared está a la izquierda
            xyposition.setFirst(pared.getPosition().getFirst() + (mitadAnchoEntidad + mitadAnchoPared));
        }
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        int yPlataforma = plataformaMovil.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond()> yPlataforma+20) {
            xyposition.setSecond(yPlataforma + hitbox[1]);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        // plataforma.visitBro(this);
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            xyposition.setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        int yPlataforma = plataformaQuebradiza.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaQuebradiza.getHitBox()[1]*2/3) {
            plataformaQuebradiza.eliminarse();
        }
    }

    public void visitProyectil(Proyectil proyectil) {
        proyectil.visitBro(this);
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond()> yPlataforma+20) {

            xyposition.setSecond(yPlataforma + hitbox[1]);
            velocidadActual.setSecond(0);
            tocandoPiso = true;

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
        if(!tocandoPiso && !tocandoEscalera){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        } 

        tocandoEscalera = false;
        nivel.chequearColisiones(this);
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

}