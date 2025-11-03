package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import States.EstadoEntidad;

public abstract class EstadoEnemigo implements EstadoEntidad{
    protected int contadorAcciones;
    protected Enemigo enemigo;

    public EstadoEnemigo(Enemigo enemigo){
        this.enemigo = enemigo;
        contadorAcciones = 0;
    }

    public abstract void accionar();
}
