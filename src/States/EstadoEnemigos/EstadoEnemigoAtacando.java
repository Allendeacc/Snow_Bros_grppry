package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoNoCongelable;

public class EstadoEnemigoAtacando extends EstadoEnemigo {
    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_ESTADO = 45; 
    
    public EstadoEnemigoAtacando(Enemigo enemigo){
        super(enemigo);
        contadorAcciones=0;
    }

    public void accionar(){
        contadorAcciones++;
        if (contadorAcciones == 1) {
            ((EnemigoNoCongelable) enemigo).atacando();//implementar metodo en enemigos q pueden atacar, ver de implementer interfaz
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
