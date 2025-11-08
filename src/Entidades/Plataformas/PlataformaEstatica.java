package Entidades.Plataformas;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PlataformaEstatica extends Plataforma{
    
    public PlataformaEstatica(int x, int y, Skin skin, Nivel nivel, char orientacion){
        super(x,y,skin,nivel);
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

        switch (orientacion) {
            case 'r' -> {nombreTextura = "static_right_"+grupoDePisos+".png";}
            case 'l' -> {nombreTextura = "static_left_"+grupoDePisos+".png";}
            default -> {nombreTextura = "static_middle_"+grupoDePisos+".png";}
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
