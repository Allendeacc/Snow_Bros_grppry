package Efectos;

import Hilos.HiloEfectosPowerUps;

public abstract class Efecto {

    protected HiloEfectosPowerUps hiloEfectosPowerUps;
    protected long tiempoDeDuracionEnIntervalosDeActualizacion;
    
    
    
    public void decrementarTiempo(){
        tiempoDeDuracionEnIntervalosDeActualizacion--;
        if (tiempoDeDuracionEnIntervalosDeActualizacion == 0){
            hiloEfectosPowerUps.eliminarEfecto(this);
        }
    }

    public void agregarHiloEfectosPowerUps(HiloEfectosPowerUps hiloEfectosPowerUps){
        this.hiloEfectosPowerUps = hiloEfectosPowerUps;
    }

    public abstract void eliminarEfecto();
    public abstract void aplicarEfecto();
}
