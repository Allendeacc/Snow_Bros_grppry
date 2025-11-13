package States.EstadoEnemigos.EstadoMoghera;

import Entidades.Enemigos.Moghera;
import Grafica.ConstantesVista;

public class EstadoMogheraCaminando extends EstadoMoghera{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2;

    public EstadoMogheraCaminando(Moghera moghera) {
        super(moghera);
    }

    public void accionar() {
        moghera.getSkin().setTexturas("walking_"+(moghera.getDireccion() == 'r' ? "right" : "left")+".gif");

        contadorAcciones++;

        if(contadorAcciones==1){
            moghera.elegirDireccion();
        }

        if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && moghera.isTocandoPiso() && !moghera.getEstadoInterrumpido()){
            switch(moghera.getDireccion()){
                case 'l' -> {moghera.getPosition().setFirst(moghera.getPosition().getFirst() - moghera.getVelocidad().getFirst());}
                case 'r' -> {moghera.getPosition().setFirst(moghera.getPosition().getFirst() + moghera.getVelocidad().getFirst());}
            }
        }
        else {
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        if(!moghera.getEstadoInterrumpido() && moghera.isTocandoPiso()){
            moghera.setEstado(new EstadoMogheraEstatico(moghera));
        }
        else if(moghera.getEstadoInterrumpido()){
            moghera.setEstado(new EstadoMogheraMuriendo(moghera));
        }
        else if(!moghera.isTocandoPiso()){
            moghera.setEstado(new EstadoMogheraCayendo(moghera));
        }
    }
}
