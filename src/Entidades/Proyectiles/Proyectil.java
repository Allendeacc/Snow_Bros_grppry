package Entidades.Proyectiles;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Proyectil extends Entidad{ 
    protected char direccion; // r right, l left, u up, d down
    protected float velocidad;

    public Proyectil(int x, int y, Skin skin, Nivel nivel){
        super(x , y,skin,nivel);
    }

    public abstract void moverse(float velocidad);
}
