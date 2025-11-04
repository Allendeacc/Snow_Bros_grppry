package Juego.ModosDeJuego;

import Juego.ConstantesJuego;
import Juego.Juego;
import Juego.Nivel.Nivel;
import Observers.ObserverTiempo;

public class ModoContrarreloj extends ModoDeJuego{
    public ModoContrarreloj(Juego juego) {
        super(juego, 2);
    }

    @Override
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
        nivelActual.siguientePiso();
    }

    public ObserverTiempo registrarReloj(Nivel nivel){
        return juego.registrarRelojInvertido(nivel);
    }

    public void actualizarModoDeJuego(char tipoNotificacion){
        if(tipoNotificacion!='v' && tipoNotificacion!='t') return;

        if(nivelActual.getTiempoTranscurrido()>ConstantesJuego.TIEMPO_CONTRARRELOJ || juego.getJugadorActual().getVidas()<=0){
            sePerdio();
        } else if(!nivelActual.quedanPisos()){
            seGano();
        }
    }

}
