package States.EstadoProyectil;

import Entidades.Proyectiles.Proyectil;
import States.EstadoEntidad;

public abstract class EstadoProyectil implements EstadoEntidad{
    protected Proyectil proyectil;

    public EstadoProyectil(Proyectil proyectil){
        this.proyectil = proyectil;
    }

    public abstract void accionar();

    public abstract void onEnter();

    public abstract void onExit();
}
