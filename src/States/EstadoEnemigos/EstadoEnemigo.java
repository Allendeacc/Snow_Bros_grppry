package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import States.EstadoEntidad;

public abstract class EstadoEnemigo implements EstadoEntidad{
    protected Enemigo enemigo;
    protected String claveState;

    public EstadoEnemigo(Enemigo enemigo) {
        this.enemigo = enemigo;
    }

    public String getClaveState() { 
        return claveState;
    }

    public abstract void accionar();
}