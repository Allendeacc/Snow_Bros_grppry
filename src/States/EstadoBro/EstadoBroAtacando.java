package States.EstadoBro;

import Entidades.Bro.Bro;

public class EstadoBroAtacando extends EstadoBro {

    public EstadoBroAtacando(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "attacking";
    }

    public void accionar() {

    }
    

}
