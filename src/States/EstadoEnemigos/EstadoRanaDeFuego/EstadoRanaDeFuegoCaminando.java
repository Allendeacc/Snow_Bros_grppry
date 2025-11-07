package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Grafica.ConstantesVista;

public class EstadoRanaDeFuegoCaminando extends EstadoRanaDeFuego{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2;

    public EstadoRanaDeFuegoCaminando(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }
    
    public void accionar(){
        ranaDeFuego.getSkin().setTexturas("walking_"+(ranaDeFuego.getDireccion() == 'r' ? "right" : "left")+".gif");
        contadorAcciones++;
        if(contadorAcciones==1){
            ranaDeFuego.elegirDireccion();
        }
        if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && ranaDeFuego.getTocandoPiso() && !ranaDeFuego.getEstadoInterrumpido()){
            switch(ranaDeFuego.getDireccion()){
                case 'l' -> {ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() - ranaDeFuego.getVelocidad().getFirst());}
                case 'r' -> {ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() + ranaDeFuego.getVelocidad().getFirst());}
            }
        }
        else {
            actualizarEstado();
        }
        if(ranaDeFuego.getVelocidad().getFirst() == 1){
            ranaDeFuego.resetarVelocidad();
        }
    }

    public void actualizarEstado(){
        if(!ranaDeFuego.getEstadoInterrumpido() && ranaDeFuego.getTocandoPiso()){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatico(ranaDeFuego));
        }
        else if(ranaDeFuego.getEstadoInterrumpido()){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoSemiCongelada(ranaDeFuego));
        }
        else if(!ranaDeFuego.getTocandoPiso()){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoCayendo(ranaDeFuego));
        }
    }
}