package Entidades.Proyectiles;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Llamarada extends Proyectil {
    
    public Llamarada(int x, int y, Skin skin, Nivel nivel, boolean direccion) {
        super(x, y, skin, nivel, direccion);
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
}
