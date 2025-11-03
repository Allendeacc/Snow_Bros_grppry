package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Grafica.ConstantesVista;

public class EstadoEnemigoEstatico extends EstadoEnemigo {
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*0.6;

    public EstadoEnemigoEstatico(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar() {
        contadorAcciones++;
        if (contadorAcciones >= INTERVALO_CAMBIO_ESTADO && enemigo.getTocandoPiso() && !enemigo.getEstadoInterrumpido()) {
            enemigo.actualizarEstado();
        }
    }

    public String getClaveState() {
        return "static";
    }
}
