package Entidades.Plataformas;

import Entidades.Skin;
import Entidades.Obstaculos.Pared;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PlataformaEstatica extends Plataforma{
    
    public PlataformaEstatica(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x,y,skin,nivel, direccion);
    }

    @Override
    public void accept(MovibleColisionante colisionante) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }

    @Override
    public void visitPared(Pared pared) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPared'");
    }
     
}
