package States;

import Entidades.Entidad;

public class EstadoEstatico implements EstadoEntidad{

    private Entidad entidad;

    public EstadoEstatico (Entidad entidad){
        this.entidad = entidad;
    }

    public void accionar(){}

    public String getClaveState(){
        return entidad.getClaveEstado();
    } 
}
