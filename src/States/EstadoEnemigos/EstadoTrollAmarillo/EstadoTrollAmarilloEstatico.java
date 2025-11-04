package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;

public class EstadoTrollAmarilloEstatico extends EstadoTrollAmarillo{
    private static double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*0.6;

    public EstadoTrollAmarilloEstatico(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    public void accionar() {
        contadorAcciones++;
        if (contadorAcciones >= INTERVALO_CAMBIO_ESTADO && trollAmarillo.getTocandoPiso() && !trollAmarillo.getEstadoInterrumpido()) {
            trollAmarillo.actualizarEstado();
        }
    }

    public String getClaveState() {
        return "static";
    }

    public void setIntervaloCambioEstado(double intervalo){
        INTERVALO_CAMBIO_ESTADO = intervalo;
    }

}
