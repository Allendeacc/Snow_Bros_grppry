package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Grafica.ConstantesVista;

public class EstadoRanaDeFuegoMuriendo extends EstadoRanaDeFuego{

    public EstadoRanaDeFuegoMuriendo(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
        ranaDeFuego.setPuedeGolpear(false);
        ranaDeFuego.setNivelDeCongelamiento(0);
    }

    public void accionar() {
        contadorAcciones++;

        ranaDeFuego.getSkin().setTexturas("dying.gif");
        if (contadorAcciones>=ConstantesVista.FPS){
            ranaDeFuego.eliminarse();
            ranaDeFuego.getNivel().agregarPuntaje(300);
        }
    }

    public void actualizarEstado() {}

    public void visitEscalera(){}

    public void visitEnemigoCongelable(){}

    public void visitBro(){}

    public void visitBolaDeNieve(){}
}