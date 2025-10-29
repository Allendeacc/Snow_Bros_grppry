package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import States.EstadoEntidad;

public abstract class EstadoEnemigo implements EstadoEntidad{
    
    protected Enemigo enemigo;

    public EstadoEnemigo(Enemigo enemigo){
        this.enemigo = enemigo;
    }

    public abstract void accionar();
}
