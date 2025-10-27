package States;

import Entidades.Bro.Bro;

public class EstadoApareciendo implements EstadoEntidad{
    private Bro bro;

    public EstadoApareciendo(Bro bro){
        this.bro = bro;
    }

    @Override
    public void accionar() {
        //creo que en este estado no debería hacer nada
    }

    @Override
    public String getClaveState() {
        return "spawning";
    }
    
}
