package States.EstadoEnemigos.EstadoFantasma;

import Entidades.Bro.Bro;
import Entidades.Enemigos.Fantasma;

public class EstadoFantasmaQuieto extends EstadoFantasma {
    public EstadoFantasmaQuieto(Fantasma fantasma){
        super(fantasma);
        fantasma.getSkin().setTexturas("static_"+(fantasma.getDireccion() == 'r'? "right" : "left")+".png");
    }

    @Override
    public void accionar() {}

    @Override
    public void actualizarEstado() {
        fantasma.setEstado(new EstadoFantasmaCaminando(fantasma));
    }

    @Override
    public void visitBro(Bro bro) {}
}
