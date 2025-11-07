package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
public class EstadoDemonioMuriendo extends EstadoDemonio{

  public EstadoDemonioMuriendo(DemonioRojo demonio){
        super(demonio);
        contadorAcciones = 0;
        demonio.setPuedeGolpear(false);
    }

    public void accionar() {
        contadorAcciones++;

        demonio.getSkin().setTexturas("demonio_dying.png");
        if (contadorAcciones>=ConstantesVista.FPS){
            demonio.eliminarse();
            demonio.getNivel().agregarPuntaje(300);
        }
    }

    public void actualizarEstado() {}
}
