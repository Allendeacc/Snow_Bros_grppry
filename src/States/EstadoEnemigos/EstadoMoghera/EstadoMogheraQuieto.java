package States.EstadoEnemigos.EstadoMoghera;
import Entidades.Bro.Bro;
import Entidades.Enemigos.Moghera;

public class EstadoMogheraQuieto extends EstadoMoghera {
    public EstadoMogheraQuieto(Moghera moghera){
        super(moghera);
        moghera.getSkin().setTexturas("static_"+(moghera.getDireccion() == 'r'? "right" : "left")+".png");
    }

    @Override
    public void accionar() {}

    @Override
    public void actualizarEstado() {
        moghera.setEstado(new EstadoMogheraEstatico(moghera));
    }

    @Override
    public void visitBro(Bro bro) {}
}
