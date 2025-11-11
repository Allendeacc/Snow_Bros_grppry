package Entidades.Plataformas;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PlataformaEstatica extends Plataforma{
    
    public PlataformaEstatica(int x, int y, Skin skin, Nivel nivel, char orientacion){
        super(x,y,skin,nivel);

        setTexturas(orientacion);
    }

    private void setTexturas(char orientacion){
        String nombreTextura;
        String grupoDePisos = getGrupoPisos();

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
