package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoRanaDeFuegoCongelado extends EstadoRanaDeFuego{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    private int contadorRebotes;
    private char direccionPrevia;

    public EstadoRanaDeFuegoCongelado(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
        contadorRebotes = 0;
        direccionPrevia = ranaDeFuego.getDireccion();
        ranaDeFuego.getNivel().agregarPuntaje(150);
        ranaDeFuego.setVelocidad(0, 0);
    }

    public void accionar() {
        if(contadorRebotes>ConstantesJuego.REBOTES_MAXIMOS_BOLA_ENEMIGO){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
        } else if(direccionPrevia != ranaDeFuego.getDireccion()){
            contadorRebotes++;
        }

        if (ranaDeFuego.getVelocidad().getFirst()==0) ranaDeFuego.getSkin().setTexturas("congelado3.png");
        else ranaDeFuego.getSkin().setTexturas("rolling_"+(ranaDeFuego.getDireccion()=='r'?"right":"left")+".gif");

        contadorAcciones++;
        if(ranaDeFuego.getVelocidad().getFirst() == 0 && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            ranaDeFuego.descongelarse();
            ranaDeFuego.resetarVelocidad();
            actualizarEstado();
        }
        else if (ranaDeFuego.getVelocidad().getFirst() == ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){
            // Aplico logica de movimiento si es que tiene velocidad seteada
            switch(ranaDeFuego.getDireccion()){
                case 'l' -> {ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() - ranaDeFuego.getVelocidad().getFirst());}
                case 'r' -> {ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() + ranaDeFuego.getVelocidad().getFirst());}
            }
        }

        direccionPrevia = ranaDeFuego.getDireccion();
    }
    
    public void actualizarEstado() {
        if(ranaDeFuego.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoSemiCongelada(ranaDeFuego));
        }
    }
}