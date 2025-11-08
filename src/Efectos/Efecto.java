package Efectos;

import Hilos.HiloEfectosPowerUps;
import Observers.ObserverEfectos;

public abstract class Efecto {

    protected HiloEfectosPowerUps hiloEfectosPowerUps;
    protected long tiempoDeDuracionEnIntervalosDeActualizacion;
    protected ObserverEfectos observerEfecto;

    protected char ID;
    
    public void decrementarTiempo(){
        tiempoDeDuracionEnIntervalosDeActualizacion--;
        if (tiempoDeDuracionEnIntervalosDeActualizacion <= 0){
            hiloEfectosPowerUps.eliminarEfecto(this);
        }
    }

    public void agregarHiloEfectosPowerUps(HiloEfectosPowerUps hiloEfectosPowerUps){
        this.hiloEfectosPowerUps = hiloEfectosPowerUps;
    }

    public abstract void eliminarEfecto();
    public abstract void aplicarEfecto();

    public void setObserverEfecto(ObserverEfectos observerEfecto){
        this.observerEfecto = observerEfecto;
    }

    public char getID(){
        return ID;
    }
}
