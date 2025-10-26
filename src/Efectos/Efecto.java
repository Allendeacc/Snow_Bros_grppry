package Efectos;

import Hilos.HiloEfectos;

public abstract class Efecto {

    protected HiloEfectos hiloEfectos;
    protected long tiempoDeDuracionEnMilisegundos;
    
    public void decrementarTiempo(){
        tiempoDeDuracionEnMilisegundos--;
        if (tiempoDeDuracionEnMilisegundos == 0) hiloEfectos.eliminarEfecto(this);
    }

    public abstract void eliminarEfecto();

    public abstract void aplicarEfecto();

    public void agregarHiloEfectos(HiloEfectos hiloEfectos){
        this.hiloEfectos = hiloEfectos;
    }
}
