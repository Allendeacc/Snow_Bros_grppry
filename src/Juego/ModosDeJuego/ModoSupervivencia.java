package Juego.ModosDeJuego;

import Juego.ConstantesJuego;
import Juego.Juego;
import Observers.ObserverPuntaje;

public class ModoSupervivencia extends ModoDeJuego{

    public ModoSupervivencia(Juego juego) {
        super(juego, 1);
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

    public void actualizarModoDeJuego(char tipoNotificacion){
        if(tipoNotificacion!='v' && tipoNotificacion!='p') return;
        
        if(juego.getJugadorActual().getVidas()<=0){
            sePerdio();
        } else if(!nivelActual.quedanPisos() || juego.getJugadorActual().getPuntaje()>=ConstantesJuego.PUNTAJE_A_CONSEGUIR_SUPERVIVENCIA){
            seGano();
        }
    }
}
