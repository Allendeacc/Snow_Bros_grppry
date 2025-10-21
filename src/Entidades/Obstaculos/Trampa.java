package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Trampa extends Entidad{
    public Trampa(int x, int y, Skin skin, Nivel nivel){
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
