package Juego.ModosDeJuego;

import Juego.Juego;

public class ModoClasico extends ModoDeJuego{

    public ModoClasico(Juego juego) {
        super(juego);
    }

    @Override
    public void seGano() {
        juego.mostrarSeGano();
        nivelActual.detenerHiloEnemigos();
        nivelActual.detenerHiloMoviblesColisionantes();
    }

    @Override
    public void sePerdio() {
        juego.mostrarSePerdio();
        nivelActual.detenerHiloEnemigos();
        nivelActual.detenerHiloMoviblesColisionantes();
    }

    @Override
    public void noQuedanEnemigosVivos() {
        nivelActual.siguientePiso();
        juego.iniciar();
        System.out.println("siguiente piso");
    }
    
}
