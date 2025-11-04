package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;

public class EstadoTrollAmarilloCayendo extends EstadoTrollAmarillo{

    public EstadoTrollAmarilloCayendo(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    public void accionar() {
        if (trollAmarillo.getTocandoPiso()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        if(!trollAmarillo.getEstadoInterrumpido()){
            trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
        }
        else {
            trollAmarillo.setEstado(new EstadoTrollAmarilloCongelado(trollAmarillo));
        }
    }

    public String getClaveState() {
        return "falling";
    }
}
