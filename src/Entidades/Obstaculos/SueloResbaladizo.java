package Entidades.Obstaculos;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class SueloResbaladizo extends Obstaculo{
    
    public SueloResbaladizo(int x, int y, Skin skin, Nivel nivel,char direccion){
        super(x, y, skin, nivel, direccion);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitSueloResbaladizo(this);
    }
}
