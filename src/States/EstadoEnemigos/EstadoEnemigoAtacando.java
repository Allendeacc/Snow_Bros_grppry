package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoNoCongelable;
import Grafica.ConstantesVista;

public class EstadoEnemigoAtacando extends EstadoEnemigo {
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS; 
    
    public EstadoEnemigoAtacando(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar(){
        contadorAcciones++;
        if (contadorAcciones == 1) {
            ((EnemigoNoCongelable) enemigo).atacando();//implementar metodo en enemigos q pueden atacar, ver de implementer interfaz // Por que NoCongelable????
        }
        else{
            if(contadorAcciones>= INTERVALO_CAMBIO_ESTADO){ 
                enemigo.actualizarEstado();
            }
        }
    }

    public String getClaveState() {
        return "attacking";
    }
}
