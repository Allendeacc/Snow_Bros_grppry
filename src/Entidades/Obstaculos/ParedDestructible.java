package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel;

public class ParedDestructible extends Entidad {
    private int vida;

    public ParedDestructible(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
        vida=3;
    }
}
