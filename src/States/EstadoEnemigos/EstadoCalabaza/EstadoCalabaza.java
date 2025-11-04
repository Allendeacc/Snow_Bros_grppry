package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;
import Entidades.Skin;
import States.EstadoEntidad;

public abstract class EstadoCalabaza implements EstadoEntidad{
    protected Skin skin;
    protected Calabaza calabaza;
    protected int contadorAcciones;

    public EstadoCalabaza(Calabaza calabaza){
        this.calabaza = calabaza;
        contadorAcciones = 0;
    }

    public abstract void accionar();
    public abstract void actualizarEstado();
}
