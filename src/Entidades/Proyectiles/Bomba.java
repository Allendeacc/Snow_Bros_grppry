package Entidades.Proyectiles;
import Entidades.Entidad;
import Entidades.Skin;

public class Bomba extends Entidad{

    public Bomba(int x, int y){
        int[] pos= {x,y};
        setPosition(pos);
    }

    public void moverse(float velocidad){
        this.velocidad= velocidad;
        
    }
}
