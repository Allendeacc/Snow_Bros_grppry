package Juego.ModosDeJuego;

import Juego.Juego;

public class ModoSupervivencia extends ModoDeJuego{

    public ModoSupervivencia(Juego juego) {
        super(juego);
        //TODO Auto-generated constructor stub
    }

    @Override
    public boolean seGano() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public boolean sePerdio() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public boolean quedanEnemigosVivos() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
