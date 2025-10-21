package Entidades.Enemigos;

import Entidades.Obstaculos.Pared;

import java.util.random.RandomGenerator;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class TrollAmarillo extends EnemigoCongelable {

    public TrollAmarillo(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }
    
    //TODO

    public void accionar(){
        // TODO: cambiar esto
        moverse(1);
        observer.actualizar();
        int r = RandomGenerator.getDefault().nextInt();
        if (r % 3 == 1) setDireccion('r');
        else if(r % 3 == 2) setDireccion('l');
    }
    @Override
    public void accept(MovibleColisionante colisionante) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }

    @Override
    public void moverse(float velocidad) {
        if (direccionActual=='r') xyposition.setFirst((int)(xyposition.getFirst()+velocidad));
        else xyposition.setFirst((int)(xyposition.getFirst()-velocidad));
    }

    @Override
    public void updateEstado() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateEstado'");
    }
    
}
