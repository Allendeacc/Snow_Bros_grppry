package Entidades.Proyectiles;

import Entidades.Entidad;

public abstract class Proyectil extends Entidad{  
    protected float velocidad;

    public abstract void moverse(float velocidad);
}
