package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoSaltando extends EstadoEnemigo{

    public EstadoEnemigoSaltando(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar() {
        enemigo.aplicarGravedad();
        enemigo.accionar();
    }

    public String getClaveState() {
        return "jumping";
    }

}
