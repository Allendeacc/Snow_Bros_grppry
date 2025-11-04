package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;

public class EstadoCalabazaMuriendo extends EstadoCalabaza{
    public EstadoCalabazaMuriendo(Calabaza calabaza){
        super(calabaza);
    }
    
    @Override
    public void accionar() {
        calabaza.eliminarse();
    }
    
    @Override
    public void actualizarEstado() {}
    
    @Override
    public String getClaveState() {
        return "dying";
    }
}
