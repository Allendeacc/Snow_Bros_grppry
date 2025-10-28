package States;

import Visitor.MovibleColisionante;

public class EstadoCayendo implements EstadoEntidad{
    private MovibleColisionante entidad;

    public EstadoCayendo(MovibleColisionante entidad){
        this.entidad = entidad;
    }

    @Override
    public void accionar() {
        entidad.aplicarGravedad(); //??'?'
    }

    @Override
    public String getClaveState() {
        return "falling";
    }

}
