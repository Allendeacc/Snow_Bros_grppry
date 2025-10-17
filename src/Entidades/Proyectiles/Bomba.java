package Entidades.Proyectiles;
import Entidades.Entidad;
import Entidades.Skin;

public class Bomba extends Entidad{

    public Bomba(int x, int y, Skin skin, Nivel nivel){
        int[] position= {x,y};
        setPosition(position);
        this.skin= skin;
        hitbox= //TODO;
        this.nivel= nivel;
    }

    public void moverse(float velocidad){
        this.velocidad= velocidad;
        
    }
}
