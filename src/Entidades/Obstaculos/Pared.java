package Entidades.Obstaculos;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Pared extends Obstaculo {
    public Pared(int x, int y, Skin skin, Nivel nivel,int[] hitbox, char direccion){
        super(x, y, skin, nivel, hitbox, direccion);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPared(this);
    }
}
