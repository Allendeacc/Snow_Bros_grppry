package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Trampa extends Obstaculo{
    public Trampa(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitTrampa(this);
    }

}
