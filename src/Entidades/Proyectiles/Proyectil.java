package Entidades.Proyectiles;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Proyectil extends Entidad{ 

    public Proyectil(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
    }

    protected float velocidad;

    public abstract void moverse(float velocidad);
}
