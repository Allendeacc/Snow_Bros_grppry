package States;

import Entidades.Entidad;

public class EstadoEstatico implements EstadoEntidad{
    private Entidad entidad;

    public EstadoEstatico(Entidad entidad){
        this.entidad = entidad;
    }

    @Override
    public void accionar() {
        //TODO , aunque creo que no debería hacer nada
    }

    @Override
    public String getClaveState() {
        return "static";
    }

}
