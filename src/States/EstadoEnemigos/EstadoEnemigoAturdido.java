package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoAturdido extends EstadoEnemigo {
    
    public EstadoEnemigoAturdido(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar(){
        enemigo.aplicarGravedad();
    }

    @Override
    public String getClaveState() {
        return "stunned";
    }
}
