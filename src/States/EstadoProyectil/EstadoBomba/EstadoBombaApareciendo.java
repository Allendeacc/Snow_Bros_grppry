package States.EstadoProyectil.EstadoBomba;

import Entidades.Bro.Bro;
import Entidades.Proyectiles.Bomba;
import Grafica.ConstantesVista;

public class EstadoBombaApareciendo extends EstadoBomba{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS/5;
    private int contadorAcciones;

    public EstadoBombaApareciendo(Bomba bomba){
        super(bomba);
        contadorAcciones=0;
    }

    public void accionar() {
        bomba.getSkin().setTexturas("spawning_"+(bomba.getDireccion() == 'r' ? "right" : "left")+".png");
        
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }
    
    public void actualizarEstado() {
        bomba.setEstado(new EstadoBombaDesplazandose(bomba));
    }

    @Override
    public void visitBro(Bro bro) {}

    @Override
    public void onEnter() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void onExit() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
