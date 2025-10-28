package States;

import Visitor.MovibleColisionante;

public class EstadoAtacando implements EstadoEntidad {
    private MovibleColisionante entidad;
    
    public EstadoAtacando(MovibleColisionante entidad){
        this.entidad = entidad;
    }

    public void accionar(){
        //TODO
    }

    @Override
    public String getClaveState() {
        return "attacking";
    }
    
}
