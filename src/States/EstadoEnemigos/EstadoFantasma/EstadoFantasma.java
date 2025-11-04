package States.EstadoEnemigos.EstadoFantasma;

import Entidades.Skin;
import Entidades.Enemigos.Fantasma;
import States.EstadoEntidad;

public abstract class EstadoFantasma implements EstadoEntidad{

   protected Skin skin;
    protected Fantasma fantasma;
    protected int contadorAcciones;

    public EstadoFantasma(Fantasma fantasma){
        this.fantasma = fantasma;
        contadorAcciones = 0;
    }

    public abstract void accionar();
    public abstract void actualizarEstado();
    
}
