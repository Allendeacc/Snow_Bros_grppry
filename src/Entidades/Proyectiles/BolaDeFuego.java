package Entidades.Proyectiles;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Utilities.Pair;

public class BolaDeFuego extends Proyectil  {
    public BolaDeFuego(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x,y,skin,nivel,direccion);
    }

    public void accionar(){
        moverse();
    }

    @Override
    public void setVelocidad(int vx, int vy) {
        velocidadActual.setFirst(vx);
        velocidadActual.setFirst(vy);
    }

    @Override
    public Pair<Integer, Integer> getVelocidad() {
        return velocidadActual;
    }

    @Override
    public void aplicarGravedad() {
        // no aplica
    }
}

