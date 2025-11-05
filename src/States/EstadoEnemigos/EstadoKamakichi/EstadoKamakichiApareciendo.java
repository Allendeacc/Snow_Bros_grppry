package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.Enemigos.Kamakichi;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoKamakichiApareciendo extends EstadoKamakichi{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*ConstantesJuego.TIEMPO_EN_EL_QUE_LOS_ENEMIGOS_NO_PEGAN;

    public EstadoKamakichiApareciendo(Kamakichi kamakichi){
        super(kamakichi);
        kamakichi.setPuedeGolpear(false);
    }

    public void accionar() {
        kamakichi.getSkin().setTexturas("spawning_"+(kamakichi.getDireccion() == 'r' ? "right" : "left")+".png");
        
        contadorAcciones++;
        if(contadorAcciones==1){
            // kamakichi.getNivel().reproducirSonido("src/Assets/audio/audioEstadosKamakichi/kamakichiApareciendo.wav");
        }
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }
    
    public void actualizarEstado() {
        kamakichi.setPuedeGolpear(true);
        kamakichi.setEstado(new EstadoKamakichiEstatico(kamakichi));
        kamakichi.setVelocidad(2, 0);
    }
}
