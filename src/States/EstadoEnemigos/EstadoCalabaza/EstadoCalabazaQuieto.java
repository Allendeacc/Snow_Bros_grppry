package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Bro.Bro;
import Entidades.Enemigos.Calabaza;
import Entidades.Obstaculos.Escalera;

public class EstadoCalabazaQuieto extends EstadoCalabaza{
    public EstadoCalabazaQuieto(Calabaza calabaza){
        super(calabaza);
        calabaza.getSkin().setTexturas("static_"+(calabaza.getDireccion() == 'r'? "right" : "left")+".png");
    }

    @Override
    public void accionar() {}

    @Override
    public void actualizarEstado() {
        calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
    }

    @Override
    public void visitBro(Bro bro) {}
}
