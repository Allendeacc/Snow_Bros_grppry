package States.EstadoEnemigos;

import Entidades.Enemigos.EnemigoCongelable;

public class EstadoEnemigoCongelado extends EstadoEnemigo{

    public EstadoEnemigoCongelado(EnemigoCongelable enemigo){
        super(enemigo);
    }

    public void accionar(){
        ((EnemigoCongelable)enemigo).descongelarse();
    }

    public void moverEnemigoCongelado(){
        enemigo.aplicarGravedad();
        enemigo.moverse();
    }

    public String getClaveState() {
        return "frozen";
    }
}
