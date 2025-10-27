package Entidades.Enemigos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoEntidad;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public abstract class Enemigo extends Entidad implements MovibleColisionante{
    protected Pair<Integer,Integer> velocidadActual;
    protected int puntaje;
    protected EstadoEntidad estadoActual;

    public Enemigo(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
        velocidadActual = new Pair<>(2, 1);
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

    public void resetarVelocidad(){
        velocidadActual.setFirst(3);
        velocidadActual.setSecond(1);
    }
 
    public abstract void moverse();

    public abstract void updateEstado();

    public abstract void accionar(); //a chequear si debe ser abstracto

    public void accept(MovibleColisionante colisionante){
        colisionante.visitEnemigo(this);
    }

    public boolean getTocandoPiso(){
        return tocandoPiso;
    }
}