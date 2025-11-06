package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoTrollAmarilloCongelado extends EstadoTrollAmarillo {

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    private int contadorRebotes;
    private char direccionPrevia;

    public EstadoTrollAmarilloCongelado(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        contadorRebotes = 0;
        direccionPrevia = trollAmarillo.getDireccion();
        trollAmarillo.getNivel().agregarPuntaje(150);
        trollAmarillo.setVelocidad(0, 0);
    }

    public void accionar() {
        if(contadorRebotes>ConstantesJuego.REBOTES_MAXIMOS_BOLA_ENEMIGO){
            trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
        } else if(direccionPrevia != trollAmarillo.getDireccion()){
            contadorRebotes++;
        }
        if (trollAmarillo.getVelocidad().getFirst()==0) trollAmarillo.getSkin().setTexturas("congelado3.png");
        else trollAmarillo.getSkin().setTexturas("rolling_"+(trollAmarillo.getDireccion()=='r'?"right":"left")+".gif");

        contadorAcciones++;
        if(trollAmarillo.getVelocidad().getFirst() == 0 && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            trollAmarillo.descongelarse();
            trollAmarillo.resetarVelocidad();
            actualizarEstado();
        }
        else if (trollAmarillo.getVelocidad().getFirst() == ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){
            // Aplico logica de movimiento si es que tiene velocidad seteada
            switch(trollAmarillo.getDireccion()){
                case 'l' -> {trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst() - trollAmarillo.getVelocidad().getFirst());}
                case 'r' -> {trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst() + trollAmarillo.getVelocidad().getFirst());}
            }
        }

        direccionPrevia = trollAmarillo.getDireccion();
    }
    
    public void actualizarEstado() {
        if(trollAmarillo.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            trollAmarillo.setEstado(new EstadoTrollAmarilloSemiCongelado(trollAmarillo));
        }
    }
}
