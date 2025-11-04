package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;
import Grafica.ConstantesVista;

public class EstadoCalabazaAturdido extends EstadoCalabaza{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;

    public EstadoCalabazaAturdido(Calabaza calabaza){
        super(calabaza);
    }
    
    @Override
    public void accionar() {
        contadorAcciones++;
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
        return "stunned";
    }
}
