package States.EstadoEnemigos.EstadoMoghera;

import Entidades.Enemigos.Moghera;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoMogheraApareciendo extends EstadoMoghera{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*ConstantesJuego.TIEMPO_EN_EL_QUE_LOS_ENEMIGOS_NO_PEGAN;

    public EstadoMogheraApareciendo(Moghera moghera){
        super(moghera);
        moghera.setPuedeGolpear(false);
    }

    public void accionar() {
        moghera.getSkin().setTexturas("spawning_"+(moghera.getDireccion() == 'r' ? "right" : "left")+".png");
        
        contadorAcciones++;
        
        if(contadorAcciones==1){
            moghera.getNivel().cargarSonido("mogheraApareciendo", "src/Assets/audio/audioEstadosMoghera/mogheraMuriendo.wav");
            moghera.getNivel().reproducirSonido("mogheraApareciendo", false);
        
        }

        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }
    
    public void actualizarEstado() {
        moghera.setPuedeGolpear(true);
        moghera.setEstado(new EstadoMogheraEstatico(moghera));
    }
}
