package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.Enemigos.Kamakichi;
import Grafica.ConstantesVista;

public class EstadoKamakichiQuieto extends EstadoKamakichi{
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    public EstadoKamakichiQuieto(Kamakichi kamakichi){
        super(kamakichi);
        contadorAcciones=0;
    }

    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            kamakichi.getSkin().setTexturas("static_"+(kamakichi.getDireccion() == 'r'? "right" : "left")+".png");
        }

        actualizarEstado();
       
    }

    public void actualizarEstado() {
        if(contadorAcciones==INTERVALO_CAMBIO_ESTADO){
            kamakichi.setEstado(new EstadoKamakichiEstatico(kamakichi));
        }
    }
}
