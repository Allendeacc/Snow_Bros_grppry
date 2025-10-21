package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Obstaculo extends Entidad{

    public Obstaculo(int x, int y, Skin skin, Nivel nivel, int[] hitbox, char direccion) {
        super(x, y, skin, nivel, hitbox, direccion);
    }
}