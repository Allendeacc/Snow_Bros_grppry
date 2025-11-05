package States.EstadoEnemigos.EstadoFantasma;

import Entidades.Enemigos.Fantasma;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoFantasmaApareciendo extends EstadoFantasma{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*ConstantesJuego.TIEMPO_EN_EL_QUE_LOS_ENEMIGOS_NO_PEGAN;

    public EstadoFantasmaApareciendo(Fantasma fantasma){
        super(fantasma);
        fantasma.setPuedeGolpear(false);
    }

    public void accionar() {
        fantasma.getSkin().setTexturas("spawning_"+(fantasma.getDireccion() == 'r' ? "right" : "left")+".png");
        
        contadorAcciones++;
        if(contadorAcciones==1){
            //fantasma.getNivel().reproducirSonido("src/Assets/audio/audioEstadosFantasma/fantasmaApareciendo.wav");
        }
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }
    
    public void actualizarEstado() {
        fantasma.setPuedeGolpear(true);
        fantasma.setEstado(new EstadoFantasmaCaminando(fantasma));
        fantasma.setVelocidad(2, 0);
    }
}
