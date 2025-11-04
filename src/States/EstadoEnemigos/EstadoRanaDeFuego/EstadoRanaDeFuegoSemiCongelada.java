package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoRanaDeFuegoSemiCongelada extends EstadoRanaDeFuego{

    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*1.5;

    public EstadoRanaDeFuegoSemiCongelada(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }

    public void actualizarEstado() {
        if(ranaDeFuego.getNivelDeCongelamiento() > 0){
            ranaDeFuego.descongelarse();
        }
        else{
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatica(ranaDeFuego));
            ranaDeFuego.setVelocidad(2, 0);
        }
    }

    public String getClaveState() {
        return "semi-frozen" + (ranaDeFuego.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX ? "1" : "2");
    }
    
}