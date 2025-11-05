package Entidades.Plataformas;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PlataformaEstatica extends Plataforma{
    
    public PlataformaEstatica(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        hitbox = new int[]{50,50};
        skin.setTexturas("static_middle.png");
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPlataformaEstatica(this);
    }
}
