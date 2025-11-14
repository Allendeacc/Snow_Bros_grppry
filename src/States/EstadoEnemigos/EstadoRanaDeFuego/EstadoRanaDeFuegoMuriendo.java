package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.RanaDeFuego;
import Entidades.Obstaculos.Escalera;
import Grafica.ConstantesVista;

public class EstadoRanaDeFuegoMuriendo extends EstadoRanaDeFuego{

    public EstadoRanaDeFuegoMuriendo(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
        ranaDeFuego.setPuedeGolpear(false);
        ranaDeFuego.setNivelDeCongelamiento(0);
    }

    public void accionar() {
        ranaDeFuego.getSkin().setTexturas("dying.gif");

        contadorAcciones++;

        if (contadorAcciones>=ConstantesVista.FPS){
            ranaDeFuego.eliminarse();
            ranaDeFuego.getNivel().agregarPuntaje(300);
        }
    }

    public void actualizarEstado() {}

    public void visitEscalera(Escalera escalera){}

    public void visitEnemigoCongelable(EnemigoCongelable enemigoCongelable){}

    public void visitBro(Bro bro){}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){}

    public void dormirse(){}
}