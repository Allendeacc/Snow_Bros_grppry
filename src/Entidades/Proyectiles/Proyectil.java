package Entidades.Proyectiles;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Proyectil extends Entidad{ 

    protected float velocidad;
    private boolean direccion; //true=dere, false=izq

    public Proyectil(int x, int y, Skin skin, Nivel nivel, boolean direccion){
        super(x,y,skin,nivel, new int[]{3,3});
        this.direccion = direccion;
    }

    public abstract void moverse(float velocidad);
}
