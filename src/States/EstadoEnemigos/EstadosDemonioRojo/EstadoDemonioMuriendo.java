package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
public class EstadoDemonioMuriendo extends EstadoDemonio{

  public EstadoDemonioMuriendo(DemonioRojo demonio){
        super(demonio);
        demonio.setPuedeGolpear(false);
        demonio.setNivelDeCongelamiento(0);
    }

    public void accionar() {
        contadorAcciones++;

        demonio.getSkin().setTexturas("dying.gif");
        if (contadorAcciones>=ConstantesVista.FPS){
            demonio.eliminarse();
            demonio.getNivel().agregarPuntaje(300);
        }
    }

    public void actualizarEstado() {}

    public void visitEscalera(){}

    public void visitEnemigoCongelable(){}

    public void visitBro(){}

    public void visitBolaDeNieve(){}
}
