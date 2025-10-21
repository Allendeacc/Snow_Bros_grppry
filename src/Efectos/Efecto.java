package Efectos;

import Hilos.HiloEfectos;
import Juego.Nivel.Nivel;

public abstract class Efecto {

    protected HiloEfectos hiloEfectos;
    protected int tiempoDeDuracionEnSegundos;
    
    public void decrementarTiempo(){
        tiempoDeDuracionEnSegundos--;
        if (tiempoDeDuracionEnSegundos == 0) hiloEfectos.eliminarEfecto(this);
    }

    public abstract void eliminarEfecto();

    public abstract void aplicarEfecto();

    public void agregarHiloEfectos(HiloEfectos hiloEfectos){
        this.hiloEfectos = hiloEfectos;
    }
}
