package Efectos;

import Hilos.HiloEfectosPowerUps;
import Observers.ObserverEfectos;

public abstract class Efecto {

    protected HiloEfectosPowerUps hiloEfectosPowerUps;
    protected long tiempoDeDuracionEnIntervalosDeActualizacion;
    protected ObserverEfectos observerEfecto;
    protected boolean activo = true;

    public abstract void decrementarTiempo();

    public abstract void eliminarEfecto();
    public abstract void aplicarEfecto();

    public void agregarHiloEfectosPowerUps(HiloEfectosPowerUps hiloEfectosPowerUps){
        this.hiloEfectosPowerUps = hiloEfectosPowerUps;
    }

    public void setObserverEfecto(ObserverEfectos observerEfecto){
        this.observerEfecto = observerEfecto;
    }

    public boolean estaActivo() {
        return activo;
    }
}

