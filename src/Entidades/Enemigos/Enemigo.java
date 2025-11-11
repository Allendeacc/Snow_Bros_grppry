package Entidades.Enemigos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.EstadoEnemigo;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public abstract class Enemigo extends Entidad implements MovibleColisionante{
    protected Pair<Integer,Integer> velocidadActual;
    protected int puntaje;
    protected boolean estadoInterrumpido;
    protected boolean puedeGolpear;
    protected EstadoEnemigo estadoActual;

    public Enemigo(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
        velocidadActual = new Pair<>(3, 0);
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

    public void accionar(){
        tocandoPiso = false;
        aplicarGravedad();
        estadoActual.accionar();
        observer.actualizar();
    }

    public abstract void aplicarGravedad();
    
    public abstract void elegirDireccion();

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

    public Nivel getNivel(){//para el sonido
        return nivel;
    }

    public void setPuedeGolpear(boolean puedeGolpear){
        this.puedeGolpear = puedeGolpear;
    }

    public abstract void dormirse();

    public abstract void despertarse();
}