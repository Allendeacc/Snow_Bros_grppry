package Entidades.Proyectiles;

import Entidades.Skin;
import Juego.Nivel.Nivel;

public class BolaDeFuego extends Proyectil  {
    

    public BolaDeFuego(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
    }

    @Override
    public void moverse(float velocidad){
        this.velocidad= velocidad;
    }
}
