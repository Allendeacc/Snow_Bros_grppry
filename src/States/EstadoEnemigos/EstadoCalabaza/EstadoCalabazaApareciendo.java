package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;
import Grafica.ConstantesVista;

public class EstadoCalabazaApareciendo extends EstadoCalabaza{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*1;

    public EstadoCalabazaApareciendo(Calabaza calabaza){
        super(calabaza);
    }

    @Override
    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            calabaza.getNivel().reproducirSonido("src/Assets/audio/audioEstadosCalabaza/calabazaApareciendo.wav");
        }
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }
    
    @Override
    public void actualizarEstado() {
        calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
        calabaza.setVelocidad(2, 0);
    }
    
    @Override
    public String getClaveState() {
        return "spawning";
    }
}
