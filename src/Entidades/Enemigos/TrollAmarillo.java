package Entidades.Enemigos;

import Entidades.Skin;
import Entidades.Obstaculos.Pared;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class TrollAmarillo extends EnemigoCongelable {

    public TrollAmarillo(int x, int y, Skin skin, Nivel nivel, char direccion) {
        super(x, y, skin, nivel, new int[]{2,2}, direccion);
    }
    
    //TODO

    public void accionar(){

    }
    @Override
    public void accept(MovibleColisionante colisionante) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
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
    public void visitPared(Pared pared) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPared'");
    }
    
}
