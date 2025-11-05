package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;

public class EstadoTrollAmarilloMuriendo extends EstadoTrollAmarillo {

    public EstadoTrollAmarilloMuriendo(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    public void accionar() {
        trollAmarillo.eliminarse();
        trollAmarillo.getNivel().agregarPuntaje(100);
    }
}
