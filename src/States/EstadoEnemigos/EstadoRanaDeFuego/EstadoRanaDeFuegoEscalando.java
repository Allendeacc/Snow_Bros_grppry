package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Grafica.ConstantesVista;
import States.EstadoEstatico;

public class EstadoRanaDeFuegoEscalando extends EstadoRanaDeFuego {
    
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoRanaDeFuegoEscalando(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar(){
        contadorAcciones++;
        if(contadorAcciones >=1 && contadorAcciones < INTERVALO_CAMBIO_ESTADO && ranaDeFuego.getTocandoPiso() && !ranaDeFuego.getEstadoInterrumpido()){
            subirEscalera();
        }
        else {
            actualizarEstado();
        }
    }
    
    private void subirEscalera(){
        ranaDeFuego.getVelocidad().setSecond(2);
    }

    public String getClaveState() {
        return "climbing";
    }

    public void actualizarEstado() {
        if(ranaDeFuego.getTocandoPiso() && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            ranaDeFuego.setEstado(new EstadoEstatico(ranaDeFuego));
        }
    }
}
