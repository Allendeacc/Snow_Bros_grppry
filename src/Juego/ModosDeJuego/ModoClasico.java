package Juego.ModosDeJuego;

import Juego.Juego;

public class ModoClasico extends ModoDeJuego{

    public ModoClasico(Juego juego) {
        super(juego, 0);
    }

    @Override
    public void noQuedanEnemigosVivos() {
        juego.siguientePiso();
        nivelActual.siguientePiso();
    }
    
    @Override
    public void actualizarModoDeJuego(char tipoNotificacion){
        if(tipoNotificacion!='v' && tipoNotificacion!='z') return;
        
        if(juego.getJugadorActual().getVidas()<=0){
            sePerdio();
        } else if(!nivelActual.quedanPisos()){
            seGano();
        }
    }
}
