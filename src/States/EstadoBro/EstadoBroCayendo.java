package States.EstadoBro;

import Entidades.Bro.Bro;

public class EstadoBroCayendo extends EstadoBro{

    public EstadoBroCayendo(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "falling";
    }

    public void accionar() {
        
    }

}
