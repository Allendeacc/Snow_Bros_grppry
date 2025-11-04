package States.EstadoEnemigos.EstadoMoghera;

import Entidades.Enemigos.Moghera;

public class EstadoMogheraCayendo extends EstadoMoghera{

    public EstadoMogheraCayendo(Moghera moghera) {
        super(moghera);
    }

    public void accionar() {
        if (moghera.getTocandoPiso() || moghera.getEstadoInterrumpido()){
            actualizarEstado();
        }
    }

    public void actualizarEstado() {
        if (!moghera.getEstadoInterrumpido()){
            moghera.setEstado(new EstadoMogheraEstatico(moghera));
        } else moghera.setEstado(new EstadoMogheraMuriendo(moghera));
    }
    
    public String getClaveState() {
        return "falling";
    }
}
