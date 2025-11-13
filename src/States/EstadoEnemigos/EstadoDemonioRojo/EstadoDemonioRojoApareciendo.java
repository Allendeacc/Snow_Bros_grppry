package States.EstadoEnemigos.EstadoDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoDemonioRojoApareciendo extends EstadoDemonioRojo{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*ConstantesJuego.TIEMPO_EN_EL_QUE_LOS_ENEMIGOS_NO_PEGAN;

    public EstadoDemonioRojoApareciendo(DemonioRojo demonio){
        super(demonio);
        demonio.setPuedeGolpear(false);
    }

    public void accionar() {
        demonio.getSkin().setTexturas("spawning_"+(demonio.getDireccion() == 'r' ? "right" : "left")+".png");
        
        contadorAcciones++;
        
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }
    
    public void actualizarEstado() {
        demonio.setPuedeGolpear(true);
        demonio.setEstado(new EstadoDemonioRojoEstatico(demonio));
    }
}
