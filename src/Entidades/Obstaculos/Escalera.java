package Entidades.Obstaculos;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Escalera extends Obstaculo {

    public Escalera(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x, y, skin, nivel, direccion);
        hitbox = new int[] {ConstantesVista.TAMANIO_TILES/3,ConstantesVista.TAMANIO_TILES*2/3};

        skin.setTexturas("escalera_"+getGrupoPisos()+".png");
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEscalera(this);
    }

}
