package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class EnemigoNoCongelable extends Enemigo{

    protected boolean aturdido;
    
    public EnemigoNoCongelable(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }

    public void setAturdido(){
        aturdido = true;
    }

    public boolean getAturdido(){
        return aturdido;
    }
}