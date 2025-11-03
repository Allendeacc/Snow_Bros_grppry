package Entidades.Proyectiles;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Utilities.Pair;

public class Llamarada extends Proyectil {
    
    public Llamarada(int x, int y, Skin skin, Nivel nivel, char direccion) {
        super(x, y, skin, nivel, direccion);
    }

    public void accionar(){
        moverse();
    }

    @Override
    public void aplicarGravedad() {
        //no aplica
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
