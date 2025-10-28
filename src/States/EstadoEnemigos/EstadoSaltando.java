package States;

import Visitor.MovibleColisionante;

public class EstadoSaltando implements EstadoEntidad{
    private MovibleColisionante entidad;

    public EstadoSaltando(MovibleColisionante entidad){
        this.entidad = entidad;
    }

    @Override
    public void accionar() {
        entidad.moverse();
    }

    @Override
    public String getClaveState() {
        return "jumping";
    }

}
