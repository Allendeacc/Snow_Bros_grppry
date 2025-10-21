package Entidades.Proyectiles;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Proyectil extends Entidad{ 

    protected float velocidad;

    public Proyectil(int x, int y, Skin skin, Nivel nivel, int[] hitbox, char direccion){
        super(x , y,skin,nivel, hitbox, direccion);
    }

    public abstract void moverse(float velocidad);
}
