package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Entidades.BolaDeNieve.BolaDeNieve;
import Juego.Nivel;

public abstract class Obstaculo extends Entidad{

    public Obstaculo(int x, int y, Skin skin, Nivel nivel, int[] hitbox) {
        super(x, y, skin, nivel, hitbox);
    }
    
    public void golpear(BolaDeNieve bolaDeNieve){
        bolaDeNieve.eliminarse();
    };
}