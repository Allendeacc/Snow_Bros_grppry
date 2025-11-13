package States.EstadoProyectil.EstadoBolaDeFuego;

import Entidades.Proyectiles.BolaDeFuego;
import Grafica.ConstantesVista;

public class EstadoBolaDeFuegoDesplazandose extends EstadoBolaDeFuego{
    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS; 
    
    public EstadoBolaDeFuegoDesplazandose(BolaDeFuego bolaDeFuego){
        super(bolaDeFuego);
        bolaDeFuego.getSkin().setTexturas("static_"+(bolaDeFuego.getDireccion()=='r'?"right":"left")+".png");
        contadorAcciones=0;
    }

    @Override
    public void accionar() {
        contadorAcciones++;
        
        if(contadorAcciones< INTERVALO_CAMBIO_ESTADO){
            bolaDeFuego.moverse();
        }
        else{
            bolaDeFuego.setEstado(new EstadoBolaDeFuegoMuriendo(bolaDeFuego));
        }
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}
}
