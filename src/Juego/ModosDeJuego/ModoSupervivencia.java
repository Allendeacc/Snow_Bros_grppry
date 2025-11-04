package Juego.ModosDeJuego;

import Juego.ConstantesJuego;
import Juego.Juego;
import Observers.ObserverPuntaje;

public class ModoSupervivencia extends ModoDeJuego{

    private int puntajeMaximo;

    public ModoSupervivencia(Juego juego) {
        super(juego, 1);
        puntajeMaximo = ConstantesJuego.PUNTAJE_A_CONSEGUIR_SUPERVIVENCIA;
        juego.getJugadorActual().setObserverPuntaje(new ObserverPuntaje(this));
    }

    public void seGano() {
        hiloJugador.destruir();
        nivelActual.destruirHilos();
        juego.limpiarPantallaNivel();
        juego.mostrarSeGano();
    }

    public void sePerdio() {
        hiloJugador.destruir();
        nivelActual.destruirHilos();
        juego.limpiarPantallaNivel();
        juego.mostrarSePerdio();
    }

    public void noQuedanEnemigosVivos() {
        // TODO: oleadas
    }

    public void chequearPuntaje(){
        if (juego.getJugadorActual().getPuntaje() >= puntajeMaximo){
            seGano();
        }
    }
}
