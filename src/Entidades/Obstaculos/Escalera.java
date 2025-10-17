package Entidades.Obstaculos;

import Entidades.Entidad;

public class Escalera extends Entidad {
    public Escalera(int x, int y, Skin skin, Nivel nivel){
        int[] position= {x,y};
        setPosition(position);
        this.skin= skin;
        hitbox= //TODO;
        this.nivel= nivel;
    }
}
