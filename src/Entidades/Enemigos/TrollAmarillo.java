package Entidades.Enemigos;

import Entidades.Obstaculos.Pared;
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
        moverse(30);
        observer.actualizar();
        if (direccionActual=='r') setDireccion('l');
        else setDireccion('r');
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
