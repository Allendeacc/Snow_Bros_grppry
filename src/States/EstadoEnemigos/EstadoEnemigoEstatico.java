package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoEstatico extends EstadoEnemigo {

    public EstadoEnemigoEstatico(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar() {
        enemigo.aplicarGravedad();
        enemigo.accionar();
    }

    public String getClaveState() {
        return "static";
    }
}
