package States;

import Visitor.MovibleColisionante;

public class EstadoCaminando implements EstadoEntidad{
    private MovibleColisionante entidad;

    public EstadoCaminando(MovibleColisionante entidad){
        this.entidad = entidad;
    }

    public void accionar(){
        entidad.moverse();
    }

    @Override
    public String getClaveState() {
        return "walking";
    }
}
