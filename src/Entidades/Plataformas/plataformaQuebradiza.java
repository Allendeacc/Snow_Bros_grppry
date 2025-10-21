package Entidades.Plataformas;

import Entidades.Skin;
import Entidades.Obstaculos.Pared;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PlataformaQuebradiza extends Plataforma{
    
    protected static int puntaje = 300;

    public PlataformaQuebradiza(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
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
