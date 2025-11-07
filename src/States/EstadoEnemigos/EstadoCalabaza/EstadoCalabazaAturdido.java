package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;
import Grafica.ConstantesVista;

public class EstadoCalabazaAturdido extends EstadoCalabaza{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;

    public EstadoCalabazaAturdido(Calabaza calabaza){
        super(calabaza);
    }
    
    public void accionar() {
        //TODO: hacer texturas para los stunned
        
        calabaza.getSkin().setTexturas("static_"+(calabaza.getDireccion() == 'r' ? "right" : "left")+".png");
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }
    
    public void actualizarEstado() {
        calabaza.setEstadoInterrumpido(false);
        calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
        calabaza.setVelocidad(2, 0);
    }
}
