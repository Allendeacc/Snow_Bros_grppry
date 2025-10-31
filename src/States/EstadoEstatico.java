package States;

import Entidades.Entidad;

public class EstadoEstatico implements EstadoEntidad{
    
    private Entidad entidad;

    public EstadoEstatico(Entidad entidad){
        this.entidad = entidad;
    }

    @Override
    public String getClaveState() {
        return "static";
    }

}
