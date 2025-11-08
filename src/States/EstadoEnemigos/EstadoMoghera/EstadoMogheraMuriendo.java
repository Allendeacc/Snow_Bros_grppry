package States.EstadoEnemigos.EstadoMoghera;

import Entidades.Enemigos.Moghera;
import Grafica.ConstantesVista;

public class EstadoMogheraMuriendo extends EstadoMoghera{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoMogheraMuriendo(Moghera moghera) {
        super(moghera);
        moghera.setPuedeGolpear(false);
        moghera.setNivelDeCongelamiento(0);
    }

    public void accionar() {
        moghera.getSkin().setTexturas("dying_"+(moghera.getDireccion() == 'r' ? "right" : "left")+".gif");
        contadorAcciones++;
        if(contadorAcciones==1){
            moghera.getNivel().cargarSonido("mogheraMuriendo", "src/Assets/audio/audioEstadosMoghera/mogheraMuriendo.wav");
            moghera.getNivel().reproducirSonido("mogheraMuriendo", false);
        }
        if (contadorAcciones>=INTERVALO_CAMBIO_ESTADO){
            moghera.eliminarse();
        }
    }

    public void actualizarEstado(){
        
    }
}
