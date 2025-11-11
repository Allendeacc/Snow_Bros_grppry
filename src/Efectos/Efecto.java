package Efectos;

import Hilos.HiloEfectosPowerUps;
import Observers.ObserverEfectos;

public abstract class Efecto {

    protected HiloEfectosPowerUps hiloEfectosPowerUps;
    protected long tiempoDeDuracionEnIntervalosDeActualizacion;
    protected ObserverEfectos observerEfecto;
    
    public abstract void decrementarTiempo();

    public void agregarHiloEfectosPowerUps(HiloEfectosPowerUps hiloEfectosPowerUps){
        this.hiloEfectosPowerUps = hiloEfectosPowerUps;
    }

    public abstract void eliminarEfecto();
    public abstract void aplicarEfecto();

    public void setObserverEfecto(ObserverEfectos observerEfecto){
        this.observerEfecto = observerEfecto;
    }
}
