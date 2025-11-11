package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.Bro.Bro;
import Entidades.Enemigos.Kamakichi;

public class EstadoKamakichiQuieto extends EstadoKamakichi{
    public EstadoKamakichiQuieto(Kamakichi kamakichi){
        super(kamakichi);
        kamakichi.getSkin().setTexturas("static_"+(kamakichi.getDireccion() == 'r'? "right" : "left")+".png");
    }

    @Override
    public void accionar() {}

    @Override
    public void actualizarEstado() {
        kamakichi.setEstado(new EstadoKamakichiEstatico(kamakichi));
    }

    @Override
    public void visitBro(Bro bro) {}
}
