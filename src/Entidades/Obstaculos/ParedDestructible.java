package Entidades.Obstaculos;

import Entidades.Entidad;

public class ParedDestructible extends Entidad {
    private int vida;

    public ParedDestructible(int x, int y, Skin skin, Nivel nivel){
        int[] position= {x,y};
        setPosition(position);
        this.skin= skin;
        hitbox= //TODO;
        this.nivel= nivel;
        vida=3;
    }
}
