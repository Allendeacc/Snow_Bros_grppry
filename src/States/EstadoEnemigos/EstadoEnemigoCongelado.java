package States.EstadoEnemigos;

import Entidades.Enemigos.EnemigoCongelable;

public class EstadoEnemigoCongelado extends EstadoEnemigo{

    public EstadoEnemigoCongelado(EnemigoCongelable enemigo){
        super(enemigo);
    }

    public void accionar(){
        enemigo.aplicarGravedad();
        ((EnemigoCongelable)enemigo).descongelarse();
    }

    public String getClaveState() {
        return "frozen";
    }
}
