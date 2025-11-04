package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Grafica.ConstantesVista;

public class EstadoEnemigoEstatico extends EstadoEnemigo {
    private static double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*0.6;

    public EstadoEnemigoEstatico(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar() {
        contadorAcciones++;
        if (contadorAcciones >= INTERVALO_CAMBIO_ESTADO && enemigo.getTocandoPiso() && !enemigo.getEstadoInterrumpido()) {
            enemigo.actualizarEstado();
            System.out.println("quieto");
        }
    }

    public String getClaveState() {
        return "static";
    }

    public void setIntervaloCambioEstado(double intervalo){
        INTERVALO_CAMBIO_ESTADO = intervalo;
    }
}
