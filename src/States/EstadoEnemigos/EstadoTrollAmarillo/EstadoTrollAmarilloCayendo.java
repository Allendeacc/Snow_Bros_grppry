package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;

public class EstadoTrollAmarilloCayendo extends EstadoTrollAmarillo{

    public EstadoTrollAmarilloCayendo(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        contadorAcciones = 0;
    }

    public void accionar() {
        trollAmarillo.getSkin().setTexturas("falling_"+(trollAmarillo.getDireccion() == 'r' ? "right" : "left")+".png");
        if (trollAmarillo.getBajando() == true && contadorAcciones<10){
            contadorAcciones++;
        } else{
            trollAmarillo.setBajando(false);
        }
        if (trollAmarillo.getTocandoPiso() && !trollAmarillo.getBajando()){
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
