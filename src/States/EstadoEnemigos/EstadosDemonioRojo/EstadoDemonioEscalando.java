package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
import States.EstadoEstatico;

public class EstadoDemonioEscalando extends EstadosDemonio{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoDemonioEscalando(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar(){
        contadorAcciones++;
        if(contadorAcciones >=1 && contadorAcciones < INTERVALO_CAMBIO_ESTADO && demonio.getTocandoPiso() && !demonio.getEstadoInterrumpido()){
            subirEscalera();
        }
        else {
            actualizarEstado();
        }
    }
    
    private void subirEscalera(){
        demonio.getVelocidad().setSecond(2);
    }

    public String getClaveState() {
        return "climbing";
    }

    public void actualizarEstado() {
        if(demonio.getTocandoPiso() && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            demonio.setEstado(new EstadoEstatico(demonio));
        }
    }
}
