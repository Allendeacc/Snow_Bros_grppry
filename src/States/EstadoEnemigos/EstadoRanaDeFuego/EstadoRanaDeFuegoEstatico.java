package States.EstadoEnemigos.EstadoRanaDeFuego;

import java.util.random.RandomGenerator;

import Entidades.Enemigos.RanaDeFuego;
import Grafica.ConstantesVista;

public class EstadoRanaDeFuegoEstatico extends EstadoRanaDeFuego{

    private static double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*0.6;

    public EstadoRanaDeFuegoEstatico(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar() {
        contadorAcciones++;
        
        if (contadorAcciones >= INTERVALO_CAMBIO_ESTADO) {
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        ranaDeFuego.getSkin().setTexturas("static_"+(ranaDeFuego.getDireccion() == 'r' ? "right" : "left")+".png");
        if(!ranaDeFuego.getEstadoInterrumpido()){
            int r = RandomGenerator.getDefault().nextInt(2);
            switch (r){
                case 0 -> {ranaDeFuego.setEstado(new EstadoRanaDeFuegoCaminando(ranaDeFuego));}
                case 1 -> {ranaDeFuego.setEstado(new EstadoRanaDeFuegoAtacando(ranaDeFuego));}
            }
        }
        else {
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoSemiCongelada(ranaDeFuego));
        }
    }
}