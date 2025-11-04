package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;

public class EstadoDemonioMuriendo extends EstadosDemonio{

  public EstadoDemonioMuriendo(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        demonio.eliminarse();
    }

    public void actualizarEstado() {}

    public String getClaveState() {
        return "dying";
    }
}
