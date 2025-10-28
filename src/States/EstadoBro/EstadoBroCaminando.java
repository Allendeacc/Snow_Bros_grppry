package States.EstadoBro;

import Entidades.Bro.Bro;

public class EstadoBroCaminando extends EstadoBro{

    public EstadoBroCaminando(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "walking";
    }

    public void accionar() {
        
    }

}
