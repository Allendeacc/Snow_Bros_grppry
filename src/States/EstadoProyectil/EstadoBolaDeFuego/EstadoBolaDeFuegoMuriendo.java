package States.EstadoProyectil.EstadoBolaDeFuego;

import Entidades.Proyectiles.BolaDeFuego;
import Grafica.ConstantesVista;

public class EstadoBolaDeFuegoMuriendo extends EstadoBolaDeFuego{
    private int contadorAcciones;
    
    public EstadoBolaDeFuegoMuriendo(BolaDeFuego bolaDeFuego) {
        super(bolaDeFuego);
        contadorAcciones=0;
        bolaDeFuego.setEstadoInterrumpido(true);
    }

    @Override
    public void accionar() {
        contadorAcciones++;
        bolaDeFuego.getSkin().setTexturas("dying.png");
        if (contadorAcciones>=ConstantesVista.FPS/4){
            bolaDeFuego.eliminarse();
        }
        bolaDeFuego.getObserver().actualizar();
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}
    
}
