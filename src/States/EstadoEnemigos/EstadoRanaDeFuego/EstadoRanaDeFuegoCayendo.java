package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;

public class EstadoRanaDeFuegoCayendo extends EstadoRanaDeFuego{

    public EstadoRanaDeFuegoCayendo(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar() {
        if (ranaDeFuego.getTocandoPiso()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        ranaDeFuego.getSkin().setTexturas("falling_"+(ranaDeFuego.getDireccion() == 'r' ? "right" : "left")+".png");
        if(!ranaDeFuego.getEstadoInterrumpido()){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatica(ranaDeFuego));
        }
        else {
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoSemiCongelada(ranaDeFuego));
        }
    }
}