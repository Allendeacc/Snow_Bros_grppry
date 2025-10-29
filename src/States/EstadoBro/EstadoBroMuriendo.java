package States.EstadoBro;

import Entidades.Bro.Bro;

public class EstadoBroMuriendo extends EstadoBro{

    public EstadoBroMuriendo(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "dying";
    }

    public void accionar() {
        //TODO: a implementar bien 
    }


}
