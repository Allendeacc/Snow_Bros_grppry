package

import States.EstadoEnemigos.EstadoEnemigo;

public class EstadoCaminandoEnemigoNoCongelable extends EstadoEnemigoNoCongelable {

    public EstadoCaminandoEnemigoNoCongelable(Enemigo enemigo) {
        super(enemigo, "caminando");
    }

    @Override
    public void accionar() {
        enemigo.moverseHorizontalmente();
        if (!enemigo.estaEnElPiso()) {
            enemigo.setEstado(new EstadoCayendoEnemigo(enemigo));
        }
    }
}