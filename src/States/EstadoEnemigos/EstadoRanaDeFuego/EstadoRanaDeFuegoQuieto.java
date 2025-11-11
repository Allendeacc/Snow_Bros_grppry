package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Bro.Bro;
import Entidades.Enemigos.RanaDeFuego;
import Entidades.Obstaculos.Escalera;

public class EstadoRanaDeFuegoQuieto extends EstadoRanaDeFuego{
    public EstadoRanaDeFuegoQuieto(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
        ranaDeFuego.getSkin().setTexturas("static_"+(ranaDeFuego.getDireccion() == 'r'? "right" : "left")+".png");
    }

    @Override
    public void accionar() {}

    @Override
    public void actualizarEstado() {
        ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatico(ranaDeFuego));
    }

    @Override
    public void visitBro(Bro bro) {}

    @Override
    public void visitEscalera(Escalera escalera) {}
}
