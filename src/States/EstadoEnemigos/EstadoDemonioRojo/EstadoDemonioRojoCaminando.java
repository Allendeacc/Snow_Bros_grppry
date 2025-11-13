package States.EstadoEnemigos.EstadoDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;

public class EstadoDemonioRojoCaminando extends EstadoDemonioRojo {

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;

    public EstadoDemonioRojoCaminando(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar(){
        demonio.getSkin().setTexturas("walking_"+(demonio.getDireccion() == 'r'? "right" : "left")+".gif");

        contadorAcciones++;

        if(contadorAcciones==1){
            demonio.elegirDireccion();
        }

        if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && demonio.isTocandoPiso() && !demonio.getEstadoInterrumpido()){
            switch(demonio.getDireccion()){
                case 'l' -> {demonio.getPosition().setFirst(demonio.getPosition().getFirst() - demonio.getVelocidad().getFirst());}
                case 'r' -> {demonio.getPosition().setFirst(demonio.getPosition().getFirst() + demonio.getVelocidad().getFirst());}
            }
        }
        else {
            actualizarEstado();
        }
        
        if(demonio.getVelocidad().getFirst() == 1){
            demonio.resetarVelocidad();
        }
    }

    public void actualizarEstado(){
        if(!demonio.getEstadoInterrumpido() && demonio.isTocandoPiso()){
            demonio.setEstado(new EstadoDemonioRojoEstatico(demonio));
        }
        else if(demonio.getEstadoInterrumpido()){
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
        }
        else if(!demonio.isTocandoPiso()){
            demonio.setEstado(new EstadoDemonioRojoCayendo(demonio));
        }
    }
}

