package States.EstadoEnemigos.EstadoDemonioRojo;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.DemonioRojo;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Obstaculos.Escalera;
import Grafica.ConstantesVista;
public class EstadoDemonioRojoMuriendo extends EstadoDemonioRojo{

  public EstadoDemonioRojoMuriendo(DemonioRojo demonio){
        super(demonio);
        demonio.setPuedeGolpear(false);
        demonio.setNivelDeCongelamiento(0);
    }

    public void accionar() {
        demonio.getSkin().setTexturas("dying.gif");

        contadorAcciones++;

        if (contadorAcciones>=ConstantesVista.FPS){
            demonio.eliminarse();
            demonio.getNivel().agregarPuntaje(300);
        }
    }

    public void actualizarEstado() {}

    public void visitEscalera(Escalera escalera){}

    public void visitEnemigoCongelable(EnemigoCongelable enemigoCongelable){}

    public void visitBro(Bro bro){}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){}

    public void dormirse(){}
}
