package States.EstadoProyectil.EstadoLlamarada;

import Entidades.Proyectiles.Llamarada;
import States.EstadoEntidad;

public abstract class EstadoLlamarada implements EstadoEntidad{

    protected Llamarada llamarada;

    public EstadoLlamarada(Llamarada llamarada){
        this.llamarada = llamarada;
    }

    public abstract void accionar();

    public abstract void onEnter();

    public abstract void onExit();
}
