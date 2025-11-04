package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class EnemigoNoCongelable extends Enemigo{
    
    public EnemigoNoCongelable(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }
}