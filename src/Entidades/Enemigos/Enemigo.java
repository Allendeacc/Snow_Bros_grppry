package Entidades.Enemigos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.EstadoEnemigoEstatico;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public abstract class Enemigo extends Entidad implements MovibleColisionante{
    protected Pair<Integer,Integer> velocidadActual;
    protected int puntaje;
    protected boolean estadoInterrumpido;

    public Enemigo(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
        velocidadActual = new Pair<>(2, 0);
        estadoActual = new EstadoEnemigoEstatico(this);
        estadoInterrumpido = false;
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
 
    public abstract void moverse();

    public abstract void accionar(); //a chequear si debe ser abstracto

    public abstract void aplicarGravedad();
    
    public abstract void elegirDireccion();
    
    public abstract void actualizarEstado();

    public void accept(MovibleColisionante colisionante){
        colisionante.visitEnemigo(this);
    }

    public void setDireccion(char direccion){
        this.direccion = direccion;
    }

    public boolean getEstadoInterrumpido(){
        return estadoInterrumpido;
    }

    public void eliminarse(){
        nivel.eliminarEntidad(this);
        nivel.eliminarEnemigo(this);
        observer.eliminarse();
    }
}