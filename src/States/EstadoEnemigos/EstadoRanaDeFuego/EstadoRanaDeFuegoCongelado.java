package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Nivel.ConstanteEntidades;

public class EstadoRanaDeFuegoCongelado extends EstadoRanaDeFuego{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3; 

    public EstadoRanaDeFuegoCongelado(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar() {
        contadorAcciones++;
        if(ranaDeFuego.getVelocidad().getFirst() == 0 && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            ranaDeFuego.descongelarse();
            actualizarEstado();
        }
        else if (ranaDeFuego.getVelocidad().getFirst() == ConstanteEntidades.VELOCIDAD_BOLA_NIEVE_X){
            // Aplico logica de movimiento si es que tiene velocidad seteada
            switch(ranaDeFuego.getDireccion()){
                case 'l' -> {ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() - ranaDeFuego.getVelocidad().getFirst());}
                case 'r' -> {ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() + ranaDeFuego.getVelocidad().getFirst());}
            }
        }
    }

    public void actualizarEstado() {
        if(ranaDeFuego.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoSemiCongelada(ranaDeFuego));
        }
    }

    public String getClaveState() {
        return "frozen";
    }
    
}