package Entidades.PowerUps;

import Entidades.Entidad;

public abstract class PowerUp extends Entidad{  
    protected static int puntajeObtenido;
    protected int tiempoEnPantalla;

    public int getPuntaje(){
        return puntajeObtenido;
    }

    public abstract void aplicarEfecto();
}
