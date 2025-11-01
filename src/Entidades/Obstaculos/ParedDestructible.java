package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class ParedDestructible extends Obstaculo {
    private int vida; 

    public ParedDestructible(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
        vida=3; 
    }

    public void restarVida(){
        if(vida!=0){
            vida--;
        }
    }

    public int getVida(){
        return vida;
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitParedDestructible(this);
    }

}
