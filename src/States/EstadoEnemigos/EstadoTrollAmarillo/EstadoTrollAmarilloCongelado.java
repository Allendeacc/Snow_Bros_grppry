package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoTrollAmarilloCongelado extends EstadoTrollAmarillo {

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;

    public EstadoTrollAmarilloCongelado(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        trollAmarillo.getNivel().agregarPuntaje(150);
    }

    public void accionar() {
        trollAmarillo.getSkin().setTexturas("congelado3.png");
        contadorAcciones++;
        if(trollAmarillo.getVelocidad().getFirst() == 0 && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            trollAmarillo.descongelarse();
            actualizarEstado();
        }
        else if (trollAmarillo.getVelocidad().getFirst() == ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){
            // Aplico logica de movimiento si es que tiene velocidad seteada
            switch(trollAmarillo.getDireccion()){
                case 'l' -> {trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst() - trollAmarillo.getVelocidad().getFirst());}
                case 'r' -> {trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst() + trollAmarillo.getVelocidad().getFirst());}
            }
        }
    }
    public void actualizarEstado() {
        if(trollAmarillo.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            trollAmarillo.setEstado(new EstadoTrollAmarilloSemiCongelado(trollAmarillo));
        }
    }
}
