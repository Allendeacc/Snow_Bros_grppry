package States.EstadoEnemigos.EstadoMoghera;
import Entidades.Enemigos.Moghera;
import Grafica.ConstantesVista;

public class EstadoMogheraQuieto extends EstadoMoghera {
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    public EstadoMogheraQuieto(Moghera moghera){
        super(moghera);
        contadorAcciones=0;
    }

    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            moghera.getSkin().setTexturas("static_"+(moghera.getDireccion() == 'r'? "right" : "left")+".png");
        }

        actualizarEstado();
       
    }

    public void actualizarEstado() {
        if(contadorAcciones==INTERVALO_CAMBIO_ESTADO){
            moghera.setEstado(new EstadoMogheraEstatico(moghera));
        }
    }
}
