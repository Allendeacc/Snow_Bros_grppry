package Entidades.Obstaculos;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Escalera extends Obstaculo {

    public Escalera(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEscalera(this);
    }

}
