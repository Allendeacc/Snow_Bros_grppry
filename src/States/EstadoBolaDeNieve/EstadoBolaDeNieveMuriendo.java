package States.EstadoBolaDeNieve;

import Entidades.BolaDeNieve.BolaDeNieve;
import Grafica.ConstantesVista;

public class EstadoBolaDeNieveMuriendo extends EstadoBolaDeNieve{
    protected int contadorAcciones;
    
    public EstadoBolaDeNieveMuriendo(BolaDeNieve bolaDeNieve) {
        super(bolaDeNieve);
        contadorAcciones=0;
        bolaDeNieve.setEstadoInterrumpido(true);
    }

    @Override
    public void accionar() {
        contadorAcciones++;

        bolaDeNieve.getSkin().setTexturas("snowball_dying.gif");
        
        if (contadorAcciones>=ConstantesVista.FPS/6){
            bolaDeNieve.eliminarse();
        }
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}
    
}
