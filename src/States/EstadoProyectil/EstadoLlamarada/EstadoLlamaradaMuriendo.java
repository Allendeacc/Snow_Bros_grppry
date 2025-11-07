package States.EstadoProyectil.EstadoLlamarada;

import Entidades.Proyectiles.Llamarada;
import Grafica.ConstantesVista;

public class EstadoLlamaradaMuriendo extends EstadoLlamarada{
    private int contadorAcciones;
    
    public EstadoLlamaradaMuriendo(Llamarada llamarada) {
        super(llamarada);
        contadorAcciones=0;
        llamarada.setEstadoInterrumpido(true);
    }

    @Override
    public void accionar() {
        contadorAcciones++;

        llamarada.getSkin().setTexturas("dying.png");
        if (contadorAcciones>=ConstantesVista.FPS/4){
            llamarada.eliminarse();
        }
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}
    
}
