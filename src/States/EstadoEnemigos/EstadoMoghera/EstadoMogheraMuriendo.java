package States.EstadoEnemigos.EstadoMoghera;

import Entidades.Enemigos.Moghera;
import Grafica.ConstantesVista;

public class EstadoMogheraMuriendo extends EstadoMoghera{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoMogheraMuriendo(Moghera moghera) {
        super(moghera);
    }

    public void accionar() {
        contadorAcciones++;
        if (contadorAcciones>=INTERVALO_CAMBIO_ESTADO){
            moghera.eliminarse();
        }
    }

    public void actualizarEstado(){
        
    }
    
    //TODO: sacar los getClavesState
    public String getClaveState() {
        return "dying";
    }
}
