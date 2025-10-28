package States.EstadoBro;

import Entidades.Bro.Bro;

public class EstadoBroSaltando extends EstadoBro{

    public EstadoBroSaltando(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "jumping";
    }

    public void accionar() {
        
    }


}
