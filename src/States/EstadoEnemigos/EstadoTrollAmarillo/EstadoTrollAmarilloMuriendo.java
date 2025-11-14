package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.TrollAmarillo;
import Entidades.Obstaculos.Escalera;
import Grafica.ConstantesVista;

public class EstadoTrollAmarilloMuriendo extends EstadoTrollAmarillo {

    public EstadoTrollAmarilloMuriendo(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        trollAmarillo.setPuedeGolpear(false);
        trollAmarillo.setNivelDeCongelamiento(0);
    }

    public void accionar() {
        trollAmarillo.getSkin().setTexturas("dying.gif");

        contadorAcciones++;

        if (contadorAcciones>=ConstantesVista.FPS){
            trollAmarillo.eliminarse();
            trollAmarillo.getNivel().agregarPuntaje(500);
        }
    }

    public void visitEscalera(Escalera escalera){}

    public void visitEnemigoCongelable(EnemigoCongelable enemigoCongelable){}

    public void visitBro(Bro bro){}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){}

    @Override
    public void actualizarEstado() {}

    public void dormirse(){}
}
