package Entidades.Proyectiles;

import Entidades.Skin;
import Entidades.Obstaculos.Pared;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Llamarada extends Proyectil {
    
    public Llamarada(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }
    
    @Override
    public void moverse(float velocidad){
        this.velocidad= velocidad;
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
