package States.EstadoEnemigos.EstadoTrollAmarillo;

import java.util.random.RandomGenerator;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;

public class EstadoTrollAmarilloEstatico extends EstadoTrollAmarillo{
    private static double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*0.6;

    public EstadoTrollAmarilloEstatico(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    public void accionar() {
        contadorAcciones++;
        if (contadorAcciones >= INTERVALO_CAMBIO_ESTADO && trollAmarillo.getEstadoInterrumpido()) {
            actualizarEstado();
        }
    }

    @Override
    public void actualizarEstado() {
        if(!trollAmarillo.getEstadoInterrumpido()){
            int r = RandomGenerator.getDefault().nextInt(2);
            switch (r){
                case 0 -> {trollAmarillo.setEstado(new EstadoTrollAmarilloCaminando(trollAmarillo));}
                case 1 -> {trollAmarillo.setEstado(new EstadoTrollAmarilloSaltando(trollAmarillo));}
            }
        }
        else {
            trollAmarillo.setEstado(new EstadoTrollAmarilloSemiCongelado(trollAmarillo));
        }
    }

    public String getClaveState() {
        return "static";
    }

    public void setIntervaloCambioEstado(double intervalo){
        INTERVALO_CAMBIO_ESTADO = intervalo;
    }
}
