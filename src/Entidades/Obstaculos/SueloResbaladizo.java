package Entidades.Obstaculos;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class SueloResbaladizo extends Obstaculo{

    private static final int VELOCIDAD_REDUCIDA = 1; 
    
    public SueloResbaladizo(int x, int y, Skin skin, Nivel nivel,char direccion){
        super(x, y, skin, nivel, direccion);
        
        skin.setTexturas("sueloResbaladizo_"+getGrupoPisos()+".png");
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
