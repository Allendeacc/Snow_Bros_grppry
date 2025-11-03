package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class EnemigoNoCongelable extends Enemigo{

    protected boolean aturdido;
    
    public EnemigoNoCongelable(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        aturdido = false;
    }

    public void aturdirse(){
        aturdido = true;
        this.setVelocidad(0,0);
    }
}