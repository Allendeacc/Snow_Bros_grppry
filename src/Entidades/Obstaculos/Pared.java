package Entidades.Obstaculos;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Pared extends Obstaculo {
    public Pared(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x, y, skin, nivel, direccion);
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES+5,ConstantesVista.TAMANIO_TILES};

        skin.setTexturas("pared_"+getGrupoPisos()+".png");
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPared(this);
    }
}
