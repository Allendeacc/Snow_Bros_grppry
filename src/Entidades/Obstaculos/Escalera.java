package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Entidades.Bro.Bro;
import Juego.Nivel.Nivel;

public class Escalera extends Entidad {

    public Escalera(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
    }

    public void visitBro(Bro bro) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitBro'");
    }
}
