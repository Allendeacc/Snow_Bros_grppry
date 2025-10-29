package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoAtacando extends EstadoEnemigo {
    
    public EstadoEnemigoAtacando(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar(){
        enemigo.aplicarGravedad();
        enemigo.setEstado(new EstadoEnemigoEstatico(enemigo));
    }

    public String getClaveState() {
        return "attacking";
    }
}
