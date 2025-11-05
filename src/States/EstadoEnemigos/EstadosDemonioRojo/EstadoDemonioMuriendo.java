package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;

public class EstadoDemonioMuriendo extends EstadoDemonio{

  public EstadoDemonioMuriendo(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        //TODO: hacer animacion de muerte :P
        demonio.eliminarse();
        demonio.getNivel().agregarPuntaje(100);
    }

    public void actualizarEstado() {}
}
