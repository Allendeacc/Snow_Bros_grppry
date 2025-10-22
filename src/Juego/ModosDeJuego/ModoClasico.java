package Juego.ModosDeJuego;

import Juego.Juego;

public class ModoClasico extends ModoDeJuego{

    public ModoClasico(Juego juego) {
        super(juego);
    }

    @Override
    public void seGano() {
        juego.mostrarSeGano();
    }

    @Override
    public void sePerdio() {
        juego.mostrarSePerdio();
    }

    @Override
    public void noQuedanEnemigosVivos() {
        //TO DO
    }
    
}
