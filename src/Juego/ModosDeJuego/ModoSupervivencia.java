package Juego.ModosDeJuego;

import Juego.Juego;

public class ModoSupervivencia extends ModoDeJuego{

    public ModoSupervivencia(Juego juego) {
        super(juego);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void seGano() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void sePerdio() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void noQuedanEnemigosVivos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'noQuedanEnemigosVivos'");
    }

}
