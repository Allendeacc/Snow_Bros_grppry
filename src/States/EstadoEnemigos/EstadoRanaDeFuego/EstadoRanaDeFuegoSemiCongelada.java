package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Bro.Bro;
import Entidades.Enemigos.RanaDeFuego;
import Entidades.Obstaculos.Escalera;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoRanaDeFuegoSemiCongelada extends EstadoRanaDeFuego{

    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*1.5;

    public EstadoRanaDeFuegoSemiCongelada(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar() {
        ranaDeFuego.getSkin().setTexturas("congelado"+(ranaDeFuego.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX/2 ? "1" : "2")+"_"+(ranaDeFuego.getDireccion()=='r' ? "right" : "left")+".png");
        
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
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatico(ranaDeFuego));
            ranaDeFuego.resetarVelocidad();
        }
    }  
    public void visitEscalera(Escalera escalera){}

    public void visitBro(Bro bro){}

    public void dormirse(){}
}