package Entidades.Plataformas;

import Entidades.Entidad;
import Entidades.Skin;
import Entidades.Bro.Bro;
import Juego.Nivel.Nivel;

public abstract class Plataforma extends Entidad{

    public Plataforma(int x, int y, Skin skin, Nivel nivel, char direccion) {
        super(x, y, skin, nivel, new int[]{2,2},direccion);
    }

    public void visitBro(Bro bro) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitBro'");
    }  
   
}