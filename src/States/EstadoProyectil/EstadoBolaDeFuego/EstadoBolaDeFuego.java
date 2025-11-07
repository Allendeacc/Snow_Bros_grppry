package States.EstadoProyectil.EstadoBolaDeFuego;

import Entidades.Proyectiles.BolaDeFuego;
import States.EstadoEntidad;

public abstract class EstadoBolaDeFuego implements EstadoEntidad{

    protected BolaDeFuego bolaDeFuego;

    public EstadoBolaDeFuego(BolaDeFuego bolaDeFuego){
        this.bolaDeFuego = bolaDeFuego;
    }

    public abstract void accionar();

    public abstract void onEnter();

    public abstract void onExit();
}
