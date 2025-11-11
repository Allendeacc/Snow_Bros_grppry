package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;

public class EstadoTrollAmarilloQuieto extends EstadoTrollAmarillo{
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    public EstadoTrollAmarilloQuieto(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        contadorAcciones=0;
    }

    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            trollAmarillo.getSkin().setTexturas("static_"+(trollAmarillo.getDireccion() == 'r'? "right" : "left")+".png");
        }

        actualizarEstado();
       
    }

    public void actualizarEstado() {
        if(contadorAcciones==INTERVALO_CAMBIO_ESTADO){
            trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
        }
    }
}
