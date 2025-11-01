package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Obstaculo extends Entidad{

    public Obstaculo(int x, int y, Skin skin, Nivel nivel, char direccion) {
        super(x, y, skin, nivel);
        this.direccion= direccion;
    }
}