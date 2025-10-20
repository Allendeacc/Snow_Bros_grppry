package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Fantasma extends EnemigoNoCongelable{

    public Fantasma(int x, int y, Skin skin, Nivel nivel, int[] hitbox) {
        super(x, y, skin, nivel, hitbox);
    }
    
    //TODO
    public void updateEstado(){

    }

    public void recibirAtaque(int danio){

    }

    public void accionar(){

    }
    
}
