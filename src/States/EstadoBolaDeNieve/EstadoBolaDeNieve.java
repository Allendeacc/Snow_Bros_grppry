package States.EstadoBolaDeNieve;

import Entidades.BolaDeNieve.BolaDeNieve;
import States.EstadoEntidad;

public abstract class EstadoBolaDeNieve implements EstadoEntidad{
    protected BolaDeNieve bolaDeNieve;
    
    public EstadoBolaDeNieve(BolaDeNieve bolaDeNieve){
        this.bolaDeNieve = bolaDeNieve;
    }

    public abstract void accionar();

    public abstract void onEnter();

    public abstract void onExit();
}
