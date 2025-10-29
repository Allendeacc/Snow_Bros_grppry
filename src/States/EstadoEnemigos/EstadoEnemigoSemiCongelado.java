package States.EstadoEnemigos;

import Entidades.Enemigos.EnemigoCongelable;

public class EstadoEnemigoSemiCongelado extends EstadoEnemigo{

    public EstadoEnemigoSemiCongelado(EnemigoCongelable enemigo){
        super(enemigo);
    }

    public void accionar(){
        enemigo.aplicarGravedad();
        if(((EnemigoCongelable)enemigo).getNivelDeCongelamiento() >= 5){
            enemigo.setEstado(new EstadoEnemigoCongelado(((EnemigoCongelable)enemigo)));
        } else {
            ((EnemigoCongelable)enemigo).descongelarse();
        }
    }

    public String getClaveState() {
        return "semi-frozen";
    }
}
