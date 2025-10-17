package Entidades.Obstaculos;

import Entidades.Entidad;

public class Pared extends Entidad {
    public Pared(int x, int y, Skin skin, Nivel nivel){
        int[] position= {x,y};
        setPosition(position);
        this.skin= skin;
        hitbox= //TODO;
        this.nivel= nivel;
    }
}
