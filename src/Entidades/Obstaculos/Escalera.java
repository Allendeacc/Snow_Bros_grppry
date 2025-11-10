package Entidades.Obstaculos;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Escalera extends Obstaculo {

    public Escalera(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x, y, skin, nivel, direccion);
        hitbox = new int[] {ConstantesVista.TAMANIO_TILES/3,ConstantesVista.TAMANIO_TILES*2/3};
        String nombreTextura;
        String grupoDePisos;
        switch (nivel.getNroPisoActual()) {
            case 3,4 -> {grupoDePisos = "2";}
            case 5,6 -> {grupoDePisos = "3";}
            case 7,8 -> {grupoDePisos = "4";}
            case 9 -> {grupoDePisos = "5";}
            case 10 -> {grupoDePisos = "6";}
            default -> {grupoDePisos = "1";}
        }
        nombreTextura = "escalera_"+grupoDePisos+".png";
        skin.setTexturas(nombreTextura);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEscalera(this);
    }

}
