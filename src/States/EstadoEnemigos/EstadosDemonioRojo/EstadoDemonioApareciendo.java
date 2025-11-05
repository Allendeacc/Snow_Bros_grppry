package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoDemonioApareciendo extends EstadoDemonio{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*ConstantesJuego.TIEMPO_EN_EL_QUE_LOS_ENEMIGOS_NO_PEGAN;

    public EstadoDemonioApareciendo(DemonioRojo demonio){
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
        demonio.setEstado(new EstadoDemonioEstatico(demonio));
        demonio.setVelocidad(2, 0);
    }
}
