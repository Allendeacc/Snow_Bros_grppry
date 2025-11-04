package Observers;

import Juego.Jugador;
import Juego.ModosDeJuego.ModoDeJuego;

public class ObserverVida implements Observer{ // Observer Logico
    protected Jugador jugadorObservado;
    protected ModoDeJuego modoDeJuegoActual;

    public ObserverVida(Jugador jugadorObservado){
        this.jugadorObservado = jugadorObservado;
        this.modoDeJuegoActual = jugadorObservado.getJuego().getModoDeJuegoActual();
    }

    public void actualizar(){
        modoDeJuegoActual.actualizarModoDeJuego('v');;
    }
}
