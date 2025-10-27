package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public abstract class EstadoEnemigo {
    protected Enemigo enemigo;
    protected String claveState;

    public EstadoEnemigo(Enemigo enemigo, String clave) {
        this.enemigo = enemigo;
        this.claveState = clave;
    }

    public String getClaveState() { 
        return claveState;
    }

    public abstract void accionar();
}