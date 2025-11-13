package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;

public class EstadoTrollAmarilloCaminando extends EstadoTrollAmarillo {

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2; //Simula 2 segundos 
    
    public EstadoTrollAmarilloCaminando(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    public void accionar(){
        trollAmarillo.getSkin().setTexturas("walking_"+(trollAmarillo.getDireccion() == 'r' ? "right" : "left")+".gif");

        contadorAcciones++;

        if(contadorAcciones==1){
            trollAmarillo.elegirDireccion();
        }
        
        if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && trollAmarillo.isTocandoPiso() && !trollAmarillo.getEstadoInterrumpido()){
            switch(trollAmarillo.getDireccion()){
                case 'l' -> {trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst() - trollAmarillo.getVelocidad().getFirst());}
                case 'r' -> {trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst() + trollAmarillo.getVelocidad().getFirst());}
            }
        }
        else {
            actualizarEstado();
        }

        if(trollAmarillo.getVelocidad().getFirst() == 1){
            trollAmarillo.resetarVelocidad();
        }
    }

    public void actualizarEstado(){
        if(!trollAmarillo.getEstadoInterrumpido() && trollAmarillo.isTocandoPiso()){
            trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
        }
        else if(trollAmarillo.getEstadoInterrumpido()){
            trollAmarillo.setEstado(new EstadoTrollAmarilloSemiCongelado(trollAmarillo));
        }
        else if(!trollAmarillo.isTocandoPiso()){
            trollAmarillo.setEstado(new EstadoTrollAmarilloCayendo(trollAmarillo));
        }
    }
}