package Entidades.Plataformas;

import Entidades.Bro.Bro;
import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Plataforma extends Entidad{

    public Plataforma(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }

    public void visitBro(Bro bro) {
        int xDeBro= bro.getPosition().getFirst();
        int yDeBro= bro.getPosition().getFirst();
        if(bro.getPosition())
    }  
   
}