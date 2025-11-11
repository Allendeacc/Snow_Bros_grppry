package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;
import Grafica.ConstantesVista;

public class EstadoCalabazaQuieto extends EstadoCalabaza{
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    public EstadoCalabazaQuieto(Calabaza calabaza){
        super(calabaza);
        contadorAcciones=0;
    }

    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            calabaza.getSkin().setTexturas("static_"+(calabaza.getDireccion() == 'r'? "right" : "left")+".png");
        }

        actualizarEstado();
       
    }

    public void actualizarEstado() {
        if(contadorAcciones==INTERVALO_CAMBIO_ESTADO){
            calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
        }
    }
}
