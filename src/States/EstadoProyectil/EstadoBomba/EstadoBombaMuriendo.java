package States.EstadoProyectil.EstadoBomba;

import Entidades.Obstaculos.Pared;
import Entidades.Proyectiles.Bomba;
import Grafica.ConstantesVista;
import Utilities.Pair;

public class EstadoBombaMuriendo extends EstadoBomba{
    private int contadorAcciones;
    
    public EstadoBombaMuriendo(Bomba bomba) {
        super(bomba);
        contadorAcciones=0;

        bomba.setHitBox(new int[] {ConstantesVista.TAMANIO_TILES*2,ConstantesVista.TAMANIO_TILES*2});
        bomba.getObserver().setEscalado(new Pair<>(ConstantesVista.TAMANIO_TILES*2, ConstantesVista.TAMANIO_TILES*2));
    }


    @Override
    public void accionar() {
        contadorAcciones++;

        bomba.getSkin().setTexturas("dying.png");
        if (contadorAcciones>=ConstantesVista.FPS*4/5){
            bomba.eliminarse();
        }
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}

    @Override
    public void visitPared(Pared pared) {}
}
