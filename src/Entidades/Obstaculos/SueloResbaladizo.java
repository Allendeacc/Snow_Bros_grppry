package Entidades.Obstaculos;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class SueloResbaladizo extends Obstaculo{

    private static final int VELOCIDAD_REDUCIDA = 1; 
    
    public SueloResbaladizo(int x, int y, Skin skin, Nivel nivel,char direccion){
        super(x, y, skin, nivel, direccion);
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
        nombreTextura = "sueloResbaladizo_"+grupoDePisos+".png";
        skin.setTexturas(nombreTextura);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitSueloResbaladizo(this);
    }

    public int getVelocidadReducida(){
        return VELOCIDAD_REDUCIDA;
    }

    public void eliminarse(){
        nivel.eliminarEntidad(this);
        nivel.eliminarEntidadPisable(this);

        observer.eliminarse();
    }
}
