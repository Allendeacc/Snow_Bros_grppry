package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Pared extends Entidad {
    public Pared(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
    }

    @Override
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPared(this);
    }
}
