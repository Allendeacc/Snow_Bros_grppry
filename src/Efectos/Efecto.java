package Efectos;

import Hilos.HiloEfectosPowerUps;

public abstract class Efecto {

    protected HiloEfectosPowerUps hiloEfectosPowerUps;
    protected long tiempoDeDuracionEnMilisegundos;
    
    
    
    public void decrementarTiempo(){
        tiempoDeDuracionEnMilisegundos--;
        if (tiempoDeDuracionEnMilisegundos == 0){
            hiloEfectosPowerUps.eliminarEfecto(this);
        }
    }

    public void agregarHiloEfectosPowerUps(HiloEfectosPowerUps hiloEfectosPowerUps){
        this.hiloEfectosPowerUps = hiloEfectosPowerUps;
    }

    public abstract void eliminarEfecto();
    public abstract void aplicarEfecto();
}
