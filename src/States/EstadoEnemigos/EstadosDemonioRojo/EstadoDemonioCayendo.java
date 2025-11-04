package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;

public class EstadoDemonioCayendo extends EstadosDemonio {

    public EstadoDemonioCayendo(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        if (demonio.getTocandoPiso()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        if(!demonio.getEstadoInterrumpido()){
            demonio.setEstado(new EstadoDemonioEstatico(demonio));
        }
        else {
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
        }
    }
    
    public String getClaveState() {
        return "falling";
    }
}