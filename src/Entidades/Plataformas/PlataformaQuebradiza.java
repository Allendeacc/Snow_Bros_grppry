package Entidades.Plataformas;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PlataformaQuebradiza extends Plataforma{
    
    protected static int puntaje = 300;

    public PlataformaQuebradiza(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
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
        nombreTextura = "plataformaQuebradiza_"+grupoDePisos+".png";
        skin.setTexturas(nombreTextura);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPlataformaQuebradiza(this);
    }

    public void eliminarse(){
        nivel.agregarPuntaje(puntaje);

        nivel.eliminarEntidad(this);
        nivel.eliminarEntidadPisable(this);
        
        observer.eliminarse();
    }

}
