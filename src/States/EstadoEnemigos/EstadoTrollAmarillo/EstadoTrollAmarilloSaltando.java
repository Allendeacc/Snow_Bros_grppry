package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Juego.ConstantesJuego;

public class EstadoTrollAmarilloSaltando extends EstadoTrollAmarillo {

    private boolean preparado;

    public EstadoTrollAmarilloSaltando(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        preparado = false;
    }

    public void accionar() {
        if (!preparado && trollAmarillo.getTocandoPiso()) {
            preparandoParaSaltar(); // setea la velocidad en y
            preparado = true;
        }
        else{
            saltar();
            cambiarEstado();
        }
    }

    private void cambiarEstado() {
        if(trollAmarillo.getVelocidad().getSecond()<0){ 
            trollAmarillo.setEstado(new EstadoTrollAmarilloCayendo(trollAmarillo));
        } else if (trollAmarillo.getTocandoPiso()) trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
    }

    private void preparandoParaSaltar(){
        //puedeSaltar();
        trollAmarillo.getVelocidad().setSecond(ConstantesJuego.ALTURA_SALTO); // setea la velocidad en y
    }

    private void saltar(){
        trollAmarillo.getPosition().setSecond(trollAmarillo.getPosition().getSecond()+trollAmarillo.getVelocidad().getSecond());
        //trollAmarillo.setTocandoPiso(false);
    }

    @Override
    public void actualizarEstado(){}
}
