package Entidades.Bro;

import Entidades.Entidad;
import Entidades.Enemigos.Enemigo;
import Entidades.Skin;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.Plataforma;

import Grafica.ConstantesTeclado;

import Juego.Jugador;
import Juego.Nivel.Nivel;
import Observers.ObserverEntidad;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class Bro extends Entidad implements MovibleColisionante {

    protected Jugador jugador;

    private static final int DANIO_BASE = 1;
    private static final float VELOCIDAD_BASE = 20;

    protected int danio;
    protected char direccion;
    protected float velocidadActual;
    protected Pair<Integer,Integer> checkpoint;

    public Bro (int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel,new int[]{6,8});//checkear hitbox
        danio = DANIO_BASE;
        direccion = ConstantesTeclado.DERECHA;
        velocidadActual = VELOCIDAD_BASE;
        observer = new ObserverEntidad(this);
    }

    public void agregarVida(){
        jugador.sumarVida();
    }

    public void restarVida(){
        jugador.restarVida();
        xyposition = checkpoint;
    }

    public void moverse(float velocidad){
       velocidadActual = velocidad;
       switch (direccion){
            case 'r':{moverADere();break;}
            case 'l':{moverAIzq();break;}
            case 'u':{saltar();break;}
            case 'd':{bajar();break;}
       }
       observer.actualizar();
    }

    private void moverAIzq(){
        direccion = ConstantesTeclado.IZQUIERDA;
        xyposition.setFirst(xyposition.getFirst()-(int)velocidadActual);
    }

    private void moverADere(){
        direccion = ConstantesTeclado.DERECHA;
        xyposition.setFirst(xyposition.getFirst()+(int)velocidadActual);
    }

    private void saltar(){
        direccion = ConstantesTeclado.ARRIBA;
        xyposition.setSecond(xyposition.getSecond()+(int)VELOCIDAD_BASE);
    }

    private void bajar(){
        direccion = ConstantesTeclado.ABAJO;
        xyposition.setSecond(xyposition.getSecond()-(int)VELOCIDAD_BASE);
    }

    public void invocar(){
        switch (direccion){
            case 'r': {nivel.getCreadorDeEntidad().createEntity('s',xyposition.getFirst()+6,xyposition.getSecond()+6,true); break;}
            case 'l': {nivel.getCreadorDeEntidad().createEntity('s',xyposition.getFirst()-6,xyposition.getSecond()+6,false); break;}
        }
    }//lo apropiado seria trabajar la invocacion de la bola de nieve usando la hitbox de bro?

    public float getVelocidad(){
        return velocidadActual;
    }

    public void setVelocidad(float velocidad){
        velocidadActual = velocidad;
    }

    public void setDanio(int danio){
        this.danio=danio;
    }

    public void setDireccion(char direccion) {
        switch (direccion){
            case 'r':{this.direccion = ConstantesTeclado.DERECHA; break;}
            case 'l':{this.direccion = ConstantesTeclado.IZQUIERDA; break;}
        }
    }

    public void visitPowerUp(PowerUp powerUp){
        powerUp.aplicarEfecto();
    }

    public void visitEnemigo(Enemigo enemigo){
        jugador.restarVida();
        xyposition.setFirst(checkpoint.getFirst());
        xyposition.setSecond(checkpoint.getSecond());
    }

    public void visitBolaDeNieve(BolaDeNieve boladenieve){}

    public void visitBro(Bro bro){}

    public void visitTrampa(Trampa trampa){
        jugador.restarVida();
        xyposition.setFirst(checkpoint.getFirst());
        xyposition.setSecond(checkpoint.getSecond());
    }

    public void visitParedDestructible(ParedDestructible plataforma){}

    public void visitEscalera(Escalera escalera){
        escalera.visitBro(this);
    }

    public void visitPared(Pared pared){}

    public void visitPlataforma(Plataforma plataforma) {
        plataforma.visitBro(this);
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
        this.danio = danio;
    }

    public void alterarVelocidad(int velocidad){
        velocidadActual = velocidad;
    }

    public void resetarVelocidad(){
        velocidadActual = VELOCIDAD_BASE;
    }

    public void resetearDaño(){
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
}