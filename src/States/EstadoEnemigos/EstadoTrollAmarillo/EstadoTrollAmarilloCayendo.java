package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;

public class EstadoTrollAmarilloCayendo extends EstadoTrollAmarillo{

    public EstadoTrollAmarilloCayendo(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    public void accionar() {
        trollAmarillo.getSkin().setTexturas("falling_"+(trollAmarillo.getDireccion() == 'r' ? "right" : "left")+".png");
        if (trollAmarillo.getTocandoPiso()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        trollAmarillo.getSkin().setTexturas("static_"+(trollAmarillo.getDireccion() == 'r'? "right" : "left")+".png");
        if(!trollAmarillo.getEstadoInterrumpido()){
            trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
        }
        else {
            trollAmarillo.setEstado(new EstadoTrollAmarilloCongelado(trollAmarillo));
        }
    }
}
