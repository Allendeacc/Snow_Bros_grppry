package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Entidades.Obstaculos.Escalera;

public class EstadoRanaDeFuegoEscalando extends EstadoRanaDeFuego {
    
    public EstadoRanaDeFuegoEscalando(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar(){
        if(ranaDeFuego.getTocandoEscalera() && !ranaDeFuego.getEstadoInterrumpido()){
            subirEscalera();
        }
        else {
            actualizarEstado();
        }
    }

    private void subirEscalera(){
        ranaDeFuego.getVelocidad().setSecond(2);
        ranaDeFuego.getPosition().setSecond(ranaDeFuego.getPosition().getSecond()+ ranaDeFuego.getVelocidad().getSecond());

    }


    public void actualizarEstado(){
        if(ranaDeFuego.getTocandoPiso()){
            ranaDeFuego.setTocandoEscalera(false);
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatico(ranaDeFuego));
        }
    }

    @Override
    public void visitEscalera(Escalera escalera) {
        ranaDeFuego.setTocandoEscalera(true);
    }
}
