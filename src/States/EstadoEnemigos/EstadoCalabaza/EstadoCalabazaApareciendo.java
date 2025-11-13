package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoCalabazaApareciendo extends EstadoCalabaza{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*ConstantesJuego.TIEMPO_EN_EL_QUE_LOS_ENEMIGOS_NO_PEGAN;

    public EstadoCalabazaApareciendo(Calabaza calabaza){
        super(calabaza);
        calabaza.setPuedeGolpear(false);
    }

    public void accionar() {
        calabaza.getSkin().setTexturas("spawning_"+(calabaza.getDireccion() == 'r' ? "right" : "left")+".png");
        
        contadorAcciones++;
        
        if(contadorAcciones==1){
            calabaza.getNivel().cargarSonido("calabazaApareciendo", "src/Assets/audio/audioEstadosCalabaza/calabazaApareciendo.wav");
            calabaza.getNivel().reproducirSonido("calabazaApareciendo", false);
        }

        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }
    
    public void actualizarEstado() {
        calabaza.setPuedeGolpear(true);
        calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
    }
}
