package Entidades.Enemigos;

import Entidades.Obstaculos.Pared;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Moghera extends Jefe {
    
    public Moghera(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }
    
    @Override
    public void accept(MovibleColisionante colisionante) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }

    @Override
    public void invocar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'invocar'");
    }

    @Override
    public void moverse(float velocidad) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moverse'");
    }

    @Override
    public void updateEstado() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateEstado'");
    }

    @Override
    public void recibirAtaque(int danio) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'recibirAtaque'");
    }

    @Override
    public void accionar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accionar'");
    }

    @Override
    public void visitPared(Pared pared) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPared'");
    }
    
}
