package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import States.EstadoEntidad;

public abstract class EstadoTrollAmarillo implements EstadoEntidad{
    protected int contadorAcciones;
    protected TrollAmarillo trollAmarillo;

    public EstadoTrollAmarillo(TrollAmarillo trollAmarillo){
        this.trollAmarillo = trollAmarillo;
        contadorAcciones = 0;
    }

    public abstract void accionar();

    public abstract void actualizarEstado();
}
