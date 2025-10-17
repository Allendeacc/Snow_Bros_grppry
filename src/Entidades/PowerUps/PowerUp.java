package Entidades.PowerUps;

import Entidades.Entidad;

public abstract class PowerUp extends Entidad{  
    protected static int puntajeObtenido= 300;
    protected static int tiempoEnPantalla;

    public int getPuntaje(){
        return puntajeObtenido;
    }

    public abstract void aplicarEfecto();
}
