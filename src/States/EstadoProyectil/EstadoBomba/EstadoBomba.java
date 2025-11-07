package States.EstadoProyectil.EstadoBomba;

import Entidades.Proyectiles.Bomba;
import States.EstadoEntidad;

public abstract class EstadoBomba implements EstadoEntidad{

    protected Bomba bomba;

    public EstadoBomba(Bomba bomba){
        this.bomba = bomba;
    }

    public abstract void accionar();

    public abstract void onEnter();

    public abstract void onExit();
}
