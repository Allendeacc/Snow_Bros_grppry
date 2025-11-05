package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoRanaDeFuegoApareciendo extends EstadoRanaDeFuego{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*ConstantesJuego.TIEMPO_EN_EL_QUE_LOS_ENEMIGOS_NO_PEGAN;

    public EstadoRanaDeFuegoApareciendo(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
        ranaDeFuego.setPuedeGolpear(false);
    }

    public void accionar() {
        ranaDeFuego.getSkin().setTexturas("spawning_"+(ranaDeFuego.getDireccion() == 'r' ? "right" : "left")+".png");
        
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO || ranaDeFuego.getEstadoInterrumpido()){
            actualizarEstado();
        }
    }
    
    public void actualizarEstado() {
        ranaDeFuego.setPuedeGolpear(true);
        ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatico(ranaDeFuego));
        ranaDeFuego.setVelocidad(2, 0);
    }
}
