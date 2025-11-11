package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Bro.Bro;
import Entidades.Enemigos.TrollAmarillo;

public class EstadoTrollAmarilloQuieto extends EstadoTrollAmarillo{
    public EstadoTrollAmarilloQuieto(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        trollAmarillo.getSkin().setTexturas("static_"+(trollAmarillo.getDireccion() == 'r'? "right" : "left")+".png");
    }

    @Override
    public void accionar() {}

    @Override
    public void actualizarEstado() {
        trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
    }

    @Override
    public void visitBro(Bro bro) {}
}
