package States.EstadoEnemigos.EstadoMoghera;

import Entidades.Enemigos.Moghera;
import States.EstadoEntidad;

public abstract class EstadoMoghera implements EstadoEntidad{

    protected int contadorAcciones;
    protected Moghera moghera;

    public EstadoMoghera(Moghera moghera){
        this.moghera = moghera;
        contadorAcciones = 0;
    }

    public abstract void accionar();
    
    public abstract void actualizarEstado();
}
