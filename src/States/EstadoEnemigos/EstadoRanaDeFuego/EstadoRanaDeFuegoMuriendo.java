package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;

public class EstadoRanaDeFuegoMuriendo extends EstadoRanaDeFuego{

    public EstadoRanaDeFuegoMuriendo(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar() {
        ranaDeFuego.eliminarse();
        ranaDeFuego.getNivel().agregarPuntaje(100);
    }

    public void actualizarEstado() {
        //TODO: poner skin
    }

}