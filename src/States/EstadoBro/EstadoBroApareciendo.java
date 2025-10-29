package States.EstadoBro;

import Entidades.Bro.Bro;

public class EstadoBroApareciendo extends EstadoBro{

    public EstadoBroApareciendo(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "spawning";
    }

    public void accionar() {
        bro.moverse();
    }


}
