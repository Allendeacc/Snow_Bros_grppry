package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoDemonioMuriendo extends EstadoDemonio{

  public EstadoDemonioMuriendo(DemonioRojo demonio){
        super(demonio);
        contadorAcciones = 0;
        demonio.setEliminado();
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
