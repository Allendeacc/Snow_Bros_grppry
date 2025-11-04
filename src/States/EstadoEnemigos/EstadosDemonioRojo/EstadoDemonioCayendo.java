package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;

public class EstadoDemonioCayendo extends EstadosDemonio {
    private DemonioRojo demonio;

    public EstadoDemonioCayendo(DemonioRojo demonio){
        this.demonio= demonio;
    }

    public void accionar() {
        if (demonio.getTocandoPiso() && !demonio.getEstadoInterrumpido()){// Es decir si toco piso y no lo atacaron
            demonio.setEstado(new EstadoDemonioEstatico(demonio));
        }
        // else if(demonio.getEstadoInterrumpido()){
        //     demonio.setEstado(new EstadoEnemigoMuriendo(demonio));
        // }
    }

    public String getClaveState() {
        return "falling";
    }
}
