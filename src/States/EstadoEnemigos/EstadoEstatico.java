package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEstatico extends EstadoEnemigo {

    public EstadoEstatico(Enemigo enemigo) {
        super(enemigo, "static");
    }

    @Override
    public void accionar() {}
}
