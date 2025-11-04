package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;

public class EstadoRanaDeFuegoMuriendo extends EstadoRanaDeFuego{

    public EstadoRanaDeFuegoMuriendo(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar() {
        ranaDeFuego.eliminarse();
    }

    public void actualizarEstado() {}

    public String getClaveState() {
        return "dying";
    }
}