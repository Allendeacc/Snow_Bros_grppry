package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Entidades.Bro.Bro;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Escalera extends Entidad {

    public Escalera(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
    }

    public void visitBro(Bro bro) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitBro'");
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
