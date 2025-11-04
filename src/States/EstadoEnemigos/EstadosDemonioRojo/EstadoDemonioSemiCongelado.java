package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoDemonioSemiCongelado extends EstadosDemonio{

    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*1.5;
    
    public EstadoDemonioSemiCongelado(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }

    public void actualizarEstado() {
        if(demonio.getNivelDeCongelamiento() > 0){
            demonio.descongelarse();
        }
        else{
            demonio.setEstado(new EstadoDemonioEstatico(demonio));
            demonio.setVelocidad(2, 0);
        }
    }

    public String getClaveState() {
        return "semi-frozen" + (demonio.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX ? "1" : "2");
    } 
}
