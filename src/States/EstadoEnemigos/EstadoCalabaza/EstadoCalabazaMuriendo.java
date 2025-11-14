package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;

public class EstadoCalabazaMuriendo extends EstadoCalabaza{
    public EstadoCalabazaMuriendo(Calabaza calabaza){
        super(calabaza);
        calabaza.setPuedeGolpear(false);
    }
    
    public void accionar() {
        calabaza.eliminarse();
    }
    
    public void actualizarEstado() {
        calabaza.getSkin().setTexturas("dying_"+(calabaza.getDireccion() == 'r' ? "right" : "left")+".gif");
    }

    public void dormirse(){}
}
