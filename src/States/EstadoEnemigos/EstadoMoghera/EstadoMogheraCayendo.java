package States.EstadoEnemigos.EstadoMoghera;

import Entidades.Enemigos.Moghera;

public class EstadoMogheraCayendo extends EstadoMoghera{

    public EstadoMogheraCayendo(Moghera moghera) {
        super(moghera);
        contadorAcciones = 0;
    }

    public void accionar() {
        moghera.getSkin().setTexturas("jumping_"+(moghera.getDireccion() == 'r' ? "right" : "left")+".png");

        if (contadorAcciones<15 && moghera.isBajando()){
            contadorAcciones++;
        } else if (moghera.isBajando()){
            moghera.setBajando(false);
        }
        
        if (moghera.isTocandoPiso() || moghera.getEstadoInterrumpido()){
            actualizarEstado();
        }
    }

    public void actualizarEstado() {
        if (!moghera.getEstadoInterrumpido()){
            moghera.setEstado(new EstadoMogheraEstatico(moghera));
        } else{
            moghera.setEstado(new EstadoMogheraMuriendo(moghera));
        } 
    }
}
