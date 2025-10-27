package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoCaminando extends EstadoEnemigo {

    public EstadoCaminando(Enemigo enemigo) {
        super(enemigo);
        claveState = "walking";
    }

    @Override
    public void accionar() {
        enemigo.moverse();
    }
}