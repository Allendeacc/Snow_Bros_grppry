package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;

public class EstadoTrollAmarilloMuriendo extends EstadoTrollAmarillo {

    public EstadoTrollAmarilloMuriendo(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    @Override
    public void accionar() {
        trollAmarillo.eliminarse();
    }

    @Override
    public void actualizarEstado() {}

    @Override
    public String getClaveState() {
        return "dying";
    }
}
