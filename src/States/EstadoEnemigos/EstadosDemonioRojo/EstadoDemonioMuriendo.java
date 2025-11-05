package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;

public class EstadoDemonioMuriendo extends EstadosDemonio{

  public EstadoDemonioMuriendo(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        //TODO: hacer animacion de muerte :P
        demonio.eliminarse();
    }

    public void actualizarEstado() {}
}
