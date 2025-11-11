package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Grafica.ConstantesVista;

public class EstadoRanaDeFuegoQuieto extends EstadoRanaDeFuego{
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    public EstadoRanaDeFuegoQuieto(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
        contadorAcciones=0;
    }

    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            ranaDeFuego.getSkin().setTexturas("static_"+(ranaDeFuego.getDireccion() == 'r'? "right" : "left")+".png");
        }

        actualizarEstado();
       
    }

    public void actualizarEstado() {
        if(contadorAcciones==INTERVALO_CAMBIO_ESTADO){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatico(ranaDeFuego));
        }
    }
}
