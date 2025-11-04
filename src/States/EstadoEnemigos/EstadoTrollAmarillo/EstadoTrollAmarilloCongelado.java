package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;
import Juego.Nivel.ConstanteEntidades;

public class EstadoTrollAmarilloCongelado extends EstadoTrollAmarillo {

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;

    public EstadoTrollAmarilloCongelado(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    @Override
    public void accionar() { //TODO
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO && trollAmarillo.getVelocidad().getFirst() == 0){//vx==0 aporq cuando se congela queda en 0
            trollAmarillo.descongelarse();
            trollAmarillo.setEstado(new EstadoTrollAmarilloSemiCongelado(trollAmarillo));
        } 
        else if (trollAmarillo.getVelocidad().getFirst() == ConstanteEntidades.VELOCIDAD_BOLA_NIEVE_X){// El enemigo se va a chocar con la pared
            trollAmarillo.setEstado(new EstadoTrollAmarilloCaminando(trollAmarillo));
        }
        trollAmarillo.getObserver().actualizar();
    }

    private void cambiarEstado(){
        //TODO
    }

    @Override
    public String getClaveState() {
        return "frozen";
    }
}
