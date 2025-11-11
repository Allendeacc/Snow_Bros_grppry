package States.EstadoProyectil.EstadoBomba;

import Entidades.Bro.Bro;
import Entidades.Obstaculos.Pared;
import Entidades.Proyectiles.Bomba;
import Grafica.ConstantesVista;

public class EstadoBombaMuriendo extends EstadoBomba{
    private int contadorAcciones;
    
    public EstadoBombaMuriendo(Bomba bomba) {
        super(bomba);
        contadorAcciones=0;
    }

    @Override
    public void accionar() {
        contadorAcciones++;

        bomba.getSkin().setTexturas("dying.png");
        if (contadorAcciones>=ConstantesVista.FPS/4){
            bomba.eliminarse();
        }
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}

    @Override
    public void visitBro(Bro bro) {}

    @Override
    public void visitPared(Pared pared) {}
}
