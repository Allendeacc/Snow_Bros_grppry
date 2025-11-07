package States.EstadoBolaDeNieve;

import Entidades.BolaDeNieve.BolaDeNieve;

public class EstadoBolaDeNieveDesplazando extends EstadoBolaDeNieve{

    public EstadoBolaDeNieveDesplazando(BolaDeNieve bolaDeNieve) {
        super(bolaDeNieve);
        bolaDeNieve.getSkin().setTexturas("snowball_"+(bolaDeNieve.getDireccion() == 'r' ? "right" : "left")+".gif");
    }
    
    @Override
    public void accionar() {
        bolaDeNieve.moverse();
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}
    
}
