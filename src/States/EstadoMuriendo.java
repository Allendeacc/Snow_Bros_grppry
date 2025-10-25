package States;

import Entidades.Bro.Bro;

public class EstadoMuriendo implements EstadoEntidad{
    private Bro bro;

    public EstadoMuriendo(Bro bro){
        this.bro = bro;
    }

    @Override
    public void accionar() {
        //TODO bro.morir()
    }

    @Override
    public String getClaveState() {
        return "dying";
    }


}
