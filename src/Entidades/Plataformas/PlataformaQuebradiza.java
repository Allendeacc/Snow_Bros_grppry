package Entidades.Plataformas;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PlataformaQuebradiza extends Plataforma{
    
    protected static int puntaje = 300;

    public PlataformaQuebradiza(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        
        skin.setTexturas("plataformaQuebradiza_"+getGrupoPisos()+".png");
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
