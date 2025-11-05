package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.Enemigos.Kamakichi;
import Grafica.ConstantesVista;

public class EstadoKamakichiMuriendo extends EstadoKamakichi{

        private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;
    
    public EstadoKamakichiMuriendo(Kamakichi kamakichi){
        super(kamakichi);
    }

    public void accionar() {
        kamakichi.getSkin().setTexturas("attacking.png");
        contadorAcciones++;
        if (contadorAcciones>=INTERVALO_CAMBIO_ESTADO){
            kamakichi.eliminarse();
        }
    }

    public void actualizarEstado(){}

}
