package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.Enemigos.Kamakichi;
import States.EstadoEntidad;

public abstract class EstadoKamakichi implements EstadoEntidad{

    protected int contadorAcciones;
    protected Kamakichi kamakichi;

    public EstadoKamakichi(Kamakichi kamakichi){
        this.kamakichi = kamakichi;
        contadorAcciones = 0;
    }

    public abstract void accionar();
    
    public abstract void actualizarEstado();
}
