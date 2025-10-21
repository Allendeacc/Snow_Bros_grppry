package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Pared extends Entidad {
    public Pared(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x, y, skin, nivel, new int[]{2,2}, direccion);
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
