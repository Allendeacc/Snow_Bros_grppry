package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoTrollAmarilloApareciendo extends EstadoTrollAmarillo{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*ConstantesJuego.TIEMPO_EN_EL_QUE_LOS_ENEMIGOS_NO_PEGAN;

    public EstadoTrollAmarilloApareciendo(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        trollAmarillo.setPuedeGolpear(false);
    }

    public void accionar() {
        trollAmarillo.getSkin().setTexturas("spawning_"+(trollAmarillo.getDireccion() == 'r' ? "right" : "left")+".png");
        
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }
    
    public void actualizarEstado() {
        trollAmarillo.setPuedeGolpear(true);
        trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
        trollAmarillo.setVelocidad(2, 0);
    }
}
