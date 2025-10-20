package Entidades.Proyectiles;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Bomba extends Proyectil{

    public Bomba(int x, int y, Skin skin, Nivel nivel, boolean direccion){
        super(x,y,skin,nivel,direccion);
    }

    @Override
    public void accept(MovibleColisionante colisionante) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }

    @Override
    public void moverse(float velocidad) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moverse'");
    }
}
