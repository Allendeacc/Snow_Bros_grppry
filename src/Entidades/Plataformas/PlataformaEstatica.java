package Entidades.Plataformas;

import Entidades.Obstaculos.Pared;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PlataformaEstatica extends Plataforma{
    
    public PlataformaEstatica(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
    }

    @Override
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPlataformaEstatica(this);
    }
     
}
