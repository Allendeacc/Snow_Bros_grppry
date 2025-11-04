package States.EstadoEnemigos.EstadoTrollAmarillo;

import java.util.random.RandomGenerator;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;

public class EstadoTrollAmarilloCaminando extends EstadoTrollAmarillo {

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2; //Simula 2 segundos 
    
    public EstadoTrollAmarilloCaminando(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    @Override
    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            trollAmarillo.elegirDireccion();// definir direccion
        }
        else{
            if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && trollAmarillo.getTocandoPiso() && !trollAmarillo.getEstadoInterrumpido()) {
                switch(trollAmarillo.getDireccion()) {
                    case 'r' -> moverADere();
                    case 'l' -> moverAIzq();
                }
            } 
            else{
                actualizarEstado();
            }
        }
    }

    @Override
    public String getClaveState() {
        return "walking";
    }

    @Override
    public void actualizarEstado() {
        if(!trollAmarillo.getEstadoInterrumpido() && trollAmarillo.getTocandoPiso()){
            int r = RandomGenerator.getDefault().nextInt(2);
            switch (r){
                case 0 -> trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
                case 1 -> trollAmarillo.setEstado(new EstadoTrollAmarilloSaltando(trollAmarillo));
            }
        }
        else if (trollAmarillo.getEstadoInterrumpido()){
            trollAmarillo.setEstado(new EstadoTrollAmarilloSemiCongelado(trollAmarillo));
        }
        else if (!trollAmarillo.getTocandoPiso()){
            trollAmarillo.setEstado(new EstadoTrollAmarilloCayendo(trollAmarillo));
        }
    }

    private void moverAIzq(){
        trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst()-trollAmarillo.getVelocidad().getFirst());
    }

    private void moverADere(){
        trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst()+trollAmarillo.getVelocidad().getFirst());
    }
}