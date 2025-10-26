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
import Juego.ConstantesJuego;
import Juego.Jugador;
import Juego.Nivel.Nivel;
import States.EstadoAtacando;
import States.EstadoCaminando;
import States.EstadoCayendo;
import States.EstadoEstatico;
import States.EstadoSaltando;
import Utilities.Pair;
import Visitor.MovibleColisionante;
import java.util.Set;

public class Bro extends Entidad implements MovibleColisionante {

    protected Jugador jugador;

    private static final int DANIO_BASE = 1;
    private static final int VELOCIDAD_BASE_X = 4;
    private static final int VELOCIDAD_BASE_Y = 0;

    protected int danio;
    protected Pair<Integer,Integer> velocidadActual;
    protected Pair<Integer,Integer> checkpoint;

    public Bro (int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        danio = DANIO_BASE;
        velocidadActual = new Pair<>(VELOCIDAD_BASE_X, VELOCIDAD_BASE_Y);
        hitbox = new int[]{44, 48};
    }

    public void setJugadorActual(Jugador jugadorActual){
        jugador = jugadorActual;
    }

    public void agregarVida(){
        jugador.sumarVida();
    }

    public void restarVida(){
        xyposition = checkpoint.clonePair();
        jugador.restarVida();
        if (jugador.getVidas() == 0) eliminarse();
        else estadoActual = new EstadoEstatico(this);
        observer.actualizar();
        
    }

    public void moverse(Set<Character> teclasPresionadas){
        tocandoPiso = false;
        nivel.chequearColisiones(this);
        if(teclasPresionadas.contains(ConstantesTeclado.IZQUIERDA)) moverAIzq();
        if(teclasPresionadas.contains(ConstantesTeclado.DERECHA)) moverADere();
        if(teclasPresionadas.contains(ConstantesTeclado.ARRIBA)) saltar();
        if(teclasPresionadas.isEmpty()&&tocandoPiso) estadoActual = new EstadoEstatico(this);

        xyposition.setSecond(xyposition.getSecond()+velocidadActual.getSecond());

        observer.actualizar();
        
        if(velocidadActual.getSecond() < 0){
            estadoActual = new EstadoCayendo(this);
        }
    }

    private void moverAIzq(){
        xyposition.setFirst(xyposition.getFirst()-velocidadActual.getFirst());
        if(tocandoPiso){
            setEstado(new EstadoCaminando(this));
        }
        direccion = ConstantesTeclado.IZQUIERDA;
    }

    private void moverADere(){
        xyposition.setFirst(xyposition.getFirst()+velocidadActual.getFirst());

        if(tocandoPiso){
            setEstado(new EstadoCaminando(this));
        }
        direccion = ConstantesTeclado.DERECHA;
    }

    public void saltar(){
        if(tocandoPiso){
            velocidadActual.setSecond(ConstantesJuego.ALTURA_SALTO);
            tocandoPiso = false;
            estadoActual = new EstadoSaltando(this);
        }
    }

    private void bajar(){
        xyposition.setSecond(xyposition.getSecond()-velocidadActual.getSecond());
        if(ultDir == 'r')    
            setEstado("falling-r");
        else 
            setEstado("falling-l");
    }

    public void invocar(){
        // TODO: arreglar esto generalizando el atacar
        setEstado(new EstadoAtacando(this));
        switch (direccion){
            case 'r': {nivel.getCreadorDeEntidad().createEntity('s',xyposition.getFirst()+1,xyposition.getSecond(),direccion); break;}
            case 'l': {nivel.getCreadorDeEntidad().createEntity('s',xyposition.getFirst()-1,xyposition.getSecond(),direccion); break;}
        }
        observer.actualizar();
    }

    public Pair<Integer,Integer> getVelocidad(){
        return velocidadActual;
    }

    public void setVelocidad(int vx, int vy){
        velocidadActual.setFirst(vx);
        velocidadActual.setSecond(vy);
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
        restarVida();
        System.out.println(jugador.getVidas()); //TODO: eliminar esta linea en versiones futuras
    }

    public void visitBolaDeNieve(BolaDeNieve boladenieve){}

    public void visitBro(Bro bro){}

    public void visitTrampa(Trampa trampa){
        jugador.restarVida();
        xyposition.setFirst(checkpoint.getFirst());
        xyposition.setSecond(checkpoint.getSecond());
    }

    public void visitParedDestructible(ParedDestructible plataforma){
        // TODO: una vez implementado correctamente el visitPared, copiar y pegar aca
    }

    public void visitEscalera(Escalera escalera){
        // TODO
    }

    public void visitPared(Pared pared) {
        // TODO: ver si se puede implementar de una mejor manera (evitar rebotes), quizas anulando la velocidad por un instante
        if (pared.getPosition().getFirst()>xyposition.getFirst()) 
            xyposition.setFirst(xyposition.getFirst()-velocidadActual.getFirst());
        else 
            xyposition.setFirst(xyposition.getFirst()+velocidadActual.getFirst());
    }


    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO: implementar igual que PlataformaEstatica, sumando el comportamiento unico de la movil
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond()> yPlataforma+20) {

            xyposition.setSecond(yPlataforma + hitbox[1]);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO: implementar igual que PlataformaEstatica
    }

    public void visitProyectil(Proyectil proyectil) {
        jugador.restarVida();
        xyposition.setFirst(checkpoint.getFirst());
        xyposition.setSecond(checkpoint.getSecond());
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        //TODO
    }

    public void alterarDanio(int danio){
        this.danio += danio;
    }

    public void alterarVelocidad(int vx, int vy){
        int velocidadNuevaX = velocidadActual.getFirst()+vx;
        int velocidadNuevaY = velocidadActual.getSecond()+vy;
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
        checkpoint = nuevoCheckpointXY;
    }

    public void accept(MovibleColisionante colisionante){
        colisionante.visitBro(this);
    }

    public void accionar(){ 
        //TODO
    }

    public void aplicarGravedad() {
        if(!tocandoPiso){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        } 
    }
}