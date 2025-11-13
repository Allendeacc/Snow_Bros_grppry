package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Entidades.Obstaculos.Escalera;

public class EstadoRanaDeFuegoCayendo extends EstadoRanaDeFuego{

    public EstadoRanaDeFuegoCayendo(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar() {
        ranaDeFuego.getSkin().setTexturas("falling_"+(ranaDeFuego.getDireccion() == 'r' ? "right" : "left")+".png");
        
        if (ranaDeFuego.isTocandoPiso()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        ranaDeFuego.getSkin().setTexturas("static_"+(ranaDeFuego.getDireccion() == 'r'? "right" : "left")+".png");

        if(!ranaDeFuego.getEstadoInterrumpido() && ranaDeFuego.isTocandoPiso()){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatico(ranaDeFuego));
        }
        else {
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoSemiCongelada(ranaDeFuego));
        }
    }
    
    @Override
    public void visitEscalera(Escalera escalera) {}
}