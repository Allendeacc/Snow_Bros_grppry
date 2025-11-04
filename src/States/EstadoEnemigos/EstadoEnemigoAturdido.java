package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Grafica.ConstantesVista;

public class EstadoEnemigoAturdido extends EstadoEnemigo {
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2;
    
    public EstadoEnemigoAturdido(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar(){
        contadorAcciones++;
        if (contadorAcciones > INTERVALO_CAMBIO_ESTADO) {
            enemigo.actualizarEstado();
        }
    }

    public String getClaveState() {
        return "stunned";
    }
}
