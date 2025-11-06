package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoDemonioCongelado extends EstadoDemonio{ 
    
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    private int contadorRebotes;
    private char direccionPrevia;

    public EstadoDemonioCongelado(DemonioRojo demonio){
        super(demonio);
        contadorRebotes = 0;
        direccionPrevia = demonio.getDireccion();
        demonio.getNivel().agregarPuntaje(150);
        demonio.setVelocidad(0, 0);
    }

    public void accionar() {
        if(contadorRebotes>ConstantesJuego.REBOTES_MAXIMOS_BOLA_ENEMIGO){
            demonio.setEstado(new EstadoDemonioMuriendo(demonio));
        } else if(direccionPrevia != demonio.getDireccion()){
            contadorRebotes++;
        }

        if (demonio.getVelocidad().getFirst()==0) demonio.getSkin().setTexturas("congelado3.png");
        else demonio.getSkin().setTexturas("rolling_"+(demonio.getDireccion()=='r'?"right":"left")+".gif");

        contadorAcciones++;
        if(demonio.getVelocidad().getFirst() == 0 && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            demonio.descongelarse();
            demonio.resetarVelocidad();
            actualizarEstado();
        }
        else if (demonio.getVelocidad().getFirst() == ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){
            // Aplico logica de movimiento si es que tiene velocidad seteada
            switch(demonio.getDireccion()){
                case 'l' -> {demonio.getPosition().setFirst(demonio.getPosition().getFirst() - demonio.getVelocidad().getFirst());}
                case 'r' -> {demonio.getPosition().setFirst(demonio.getPosition().getFirst() + demonio.getVelocidad().getFirst());}
            }
        }

        direccionPrevia = demonio.getDireccion();
    }
    
    public void actualizarEstado() {
        if(demonio.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
        }
    }
}
