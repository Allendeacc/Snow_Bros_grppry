package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class TrollAmarillo extends EnemigoCongelable {

    public TrollAmarillo(int x, int y, Skin skin, Nivel nivel, int[] hitbox) {
        super(x, y, skin, nivel, hitbox);
    }
    
    //TODO
    public void updateEstado(){

    }

    public void recibirAtaque(int danio){

    }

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
    
}
