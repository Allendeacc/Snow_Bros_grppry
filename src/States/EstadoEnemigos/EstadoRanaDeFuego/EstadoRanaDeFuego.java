package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Skin;
import Entidades.Enemigos.RanaDeFuego;
import States.EstadoEntidad;

public abstract class EstadoRanaDeFuego implements EstadoEntidad{

    protected Skin skin;
    protected RanaDeFuego ranaDeFuego;
    protected int contadorAcciones;

    public EstadoRanaDeFuego(RanaDeFuego ranaDeFuego){
        this.ranaDeFuego = ranaDeFuego;
        contadorAcciones = 0;
    }

    public abstract void accionar();
    public abstract void actualizarEstado();
}
