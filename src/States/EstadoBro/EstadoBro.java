package States.EstadoBro;

import Entidades.Bro.Bro;
import States.EstadoEntidad;

public abstract class EstadoBro implements EstadoEntidad {
    protected Bro bro;
    
    public EstadoBro(Bro bro){
        this.bro = bro;
    }

    public abstract void accionar();
}
