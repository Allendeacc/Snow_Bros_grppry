package Entidades.Enemigos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.EstadoEnemigo;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public abstract class Enemigo extends Entidad implements MovibleColisionante{
    protected Pair<Integer,Integer> velocidadActual;
    protected int puntaje;

    public Enemigo(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
        velocidadActual = new Pair<>(2, 0);
    }

    public int getPuntaje(){
        return puntaje;
    }
    
    public Pair<Integer,Integer> getVelocidad(){
        return velocidadActual;
    }

    public void setVelocidad(int vx, int vy){
        velocidadActual.setFirst(vx);
        velocidadActual.setSecond(vy);
    }
    
    public abstract void resetarVelocidad();

    public abstract void moverseIzq();
    public abstract void moverseDere();
    public abstract void moverseArriba();
    public abstract void moverseAbajo();

    public abstract void accionar(); //a chequear si debe ser abstracto

    public abstract void aplicarGravedad();

    public void accept(MovibleColisionante colisionante){
        colisionante.visitEnemigo(this);
    }

}