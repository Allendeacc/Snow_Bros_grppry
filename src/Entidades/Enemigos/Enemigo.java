package Entidades.Enemigos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoEnemigo;
import Visitor.MovibleColisionante;

public abstract class Enemigo extends Entidad implements MovibleColisionante{
    protected float velocidad;
    protected int puntaje;
    protected EstadoEnemigo estadoActual;

    public Enemigo(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
    }

    public int getPuntaje(){
        return puntaje;
    }
    
    public float getVelocidad(){
        return velocidad;
    }

    public void setVelocidad(float velocidad){
        this.velocidad=velocidad;
    }
 
    public abstract void moverse(float velocidad);

    public abstract void updateEstado();

    public abstract void accionar(); //a chequear si debe ser abstracto

    public void accept(MovibleColisionante colisionante){
        colisionante.visitEnemigo(this);
    }
}