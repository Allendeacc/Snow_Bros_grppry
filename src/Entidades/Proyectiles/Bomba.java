package Entidades.Proyectiles;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Utilities.Pair;

public class Bomba extends Proyectil{

    public Bomba(int x, int y, Skin skin, Nivel nivel,char direccion){
        super(x,y,skin,nivel,direccion);
    }

    public void accionar(){
        moverse();
    }

    @Override
    public void aplicarGravedad() {
        //TODO
    }

    @Override
    public void setVelocidad(int vx, int vy) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setVelocidad'");
    }

    @Override
    public Pair<Integer, Integer> getVelocidad() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getVelocidad'");
    }
}
