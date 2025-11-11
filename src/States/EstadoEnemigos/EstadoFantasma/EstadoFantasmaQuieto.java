package States.EstadoEnemigos.EstadoFantasma;

import Entidades.Enemigos.Fantasma;
import Grafica.ConstantesVista;

public class EstadoFantasmaQuieto extends EstadoFantasma {
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    public EstadoFantasmaQuieto(Fantasma fantasma){
        super(fantasma);
        contadorAcciones=0;
    }

    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            fantasma.getSkin().setTexturas("static_"+(fantasma.getDireccion() == 'r'? "right" : "left")+".png");
        }

        actualizarEstado();
       
    }

    public void actualizarEstado() {
        if(contadorAcciones==INTERVALO_CAMBIO_ESTADO){
            fantasma.setEstado(new EstadoFantasmaCaminando(fantasma));
        }
    }
}
