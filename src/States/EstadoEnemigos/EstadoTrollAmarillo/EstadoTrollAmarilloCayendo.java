package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;

public class EstadoTrollAmarilloCayendo extends EstadoTrollAmarillo{

    public EstadoTrollAmarilloCayendo(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    @Override
    public void accionar() {
        if (trollAmarillo.getTocandoPiso() && !trollAmarillo.getEstadoInterrumpido()){// Es decir si toco piso y no lo atacaron
            trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
        }
        else if(trollAmarillo.getEstadoInterrumpido()){
            trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
        }
    }

    @Override
    public void actualizarEstado() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public String getClaveState() {
        return "falling";
    }
}
