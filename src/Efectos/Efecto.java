package Efectos;

import Hilos.HiloEfectosPowerUps;
import Observers.ObserverEfecto;

public abstract class Efecto {

    protected HiloEfectosPowerUps hiloEfectosPowerUps;
    protected long tiempoDeDuracionEnIntervalosDeActualizacion;
    protected ObserverEfecto observerEfecto;
    protected boolean activo;

    public Efecto(){
        activo = true;
    }

    public abstract void decrementarTiempo();

    public abstract void eliminarEfecto();
    public abstract void aplicarEfecto();

    public void agregarHiloEfectosPowerUps(HiloEfectosPowerUps hiloEfectosPowerUps){
        this.hiloEfectosPowerUps = hiloEfectosPowerUps;
    }

    public void setObserverEfecto(ObserverEfecto observerEfecto){
        this.observerEfecto = observerEfecto;
    }

    public boolean estaActivo() {
        return activo;
    }
}

