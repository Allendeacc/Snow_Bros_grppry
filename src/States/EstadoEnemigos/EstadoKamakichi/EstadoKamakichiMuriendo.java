package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.Enemigos.Kamakichi;
import Grafica.ConstantesVista;

public class EstadoKamakichiMuriendo extends EstadoKamakichi{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;
    
    public EstadoKamakichiMuriendo(Kamakichi kamakichi){
        super(kamakichi);
    }

    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            kamakichi.getNivel().reproducirSonido("src/Assets/audio/audioEstadosKamakichi/kamakichiMuriendo.wav");

        }
        if (contadorAcciones>=INTERVALO_CAMBIO_ESTADO){
            kamakichi.eliminarse();
        }
    }

    public void actualizarEstado(){}
    
    //TODO: sacar los getClavesState
    public String getClaveState() {
        return "dying";
    }
}
