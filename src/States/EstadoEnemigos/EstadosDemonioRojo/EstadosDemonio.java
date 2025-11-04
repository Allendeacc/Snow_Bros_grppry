package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Skin;
import Entidades.Enemigos.DemonioRojo;
import States.EstadoEntidad;

public abstract class EstadosDemonio implements EstadoEntidad{

    protected Skin skin;
    protected DemonioRojo demonio;
    protected int contadorAcciones;

    public EstadosDemonio(DemonioRojo demonio){
        contadorAcciones = 0;
        this.demonio = demonio;
    }

    public abstract void accionar();
    public abstract void actualizarEstado();
}
