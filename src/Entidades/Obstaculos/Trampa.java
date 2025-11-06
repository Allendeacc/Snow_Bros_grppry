package Entidades.Obstaculos;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Trampa extends Obstaculo{
    public Trampa(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x, y, skin, nivel, direccion);
        skin.setTexturas("trampa.png");
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES, ConstantesVista.TAMANIO_TILES-6};
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitTrampa(this);
    }

}
