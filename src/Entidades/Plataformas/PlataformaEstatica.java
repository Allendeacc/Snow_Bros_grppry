package Entidades.Plataformas;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PlataformaEstatica extends Plataforma{
    
    public PlataformaEstatica(int x, int y, Skin skin, Nivel nivel, char orientacion){
        super(x,y,skin,nivel);
        String nombreTextura;
        switch (orientacion) {
            case 'r' -> {nombreTextura = "static_right.png";}
            case 'l' -> {nombreTextura = "static_left.png";}
            default -> {nombreTextura = "static_middle.png";}
        }
        skin.setTexturas(nombreTextura);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPlataformaEstatica(this);
    }

    public void eliminarse(){
        nivel.eliminarEntidad(this);
        nivel.eliminarEntidadPisable(this);
        
        observer.eliminarse();
    }
}
