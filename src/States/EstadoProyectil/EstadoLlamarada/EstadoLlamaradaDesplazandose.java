package States.EstadoProyectil.EstadoLlamarada;

import Entidades.Proyectiles.Llamarada;
import Grafica.ConstantesVista;

public class EstadoLlamaradaDesplazandose extends EstadoLlamarada{
    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2; 
    
    public EstadoLlamaradaDesplazandose(Llamarada llamarada){
        super(llamarada);
        llamarada.getSkin().setTexturas("static_"+(llamarada.getDireccion()=='r'?"right":"left")+".png");
        contadorAcciones=0;
    }

    @Override
    public void accionar() {
        contadorAcciones++;
        
        if(contadorAcciones<= INTERVALO_CAMBIO_ESTADO){
            llamarada.moverse();
        }
        else{
            llamarada.setEstado(new EstadoLlamaradaMuriendo(llamarada));
        }
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}
}
