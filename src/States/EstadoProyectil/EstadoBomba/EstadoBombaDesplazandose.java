package States.EstadoProyectil.EstadoBomba;

import Entidades.Proyectiles.Bomba;
import Grafica.ConstantesVista;

public class EstadoBombaDesplazandose extends EstadoBomba{
    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*5; 
    
    public EstadoBombaDesplazandose(Bomba bomba){
        super(bomba);
        bomba.getSkin().setTexturas("static.png");
        contadorAcciones=0;
    }

    @Override
    public void accionar() {
        contadorAcciones++;
        
        if(contadorAcciones<= INTERVALO_CAMBIO_ESTADO){
            bomba.moverse();
        }
        else{
            bomba.setEstado(new EstadoBombaMuriendo(bomba));
        }
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}
}
