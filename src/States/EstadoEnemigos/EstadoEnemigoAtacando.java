package States.EstadoEnemigos;

import Entidades.Enemigos.Atacante;
import Entidades.Enemigos.Enemigo;
import Grafica.ConstantesVista;

public class EstadoEnemigoAtacando extends EstadoEnemigo {
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS; 
    
    public EstadoEnemigoAtacando(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar(){
        contadorAcciones++;
        if (contadorAcciones == 1) {
            enemigo.getObserver().actualizar();
            ((Atacante)enemigo).atacar();
        }
        else{
            if(contadorAcciones>= INTERVALO_CAMBIO_ESTADO){ 
                enemigo.setEstado(new EstadoEnemigoEstatico(enemigo));
            }
        }
    }

    public String getClaveState() {
        return "attacking";
    }
}
