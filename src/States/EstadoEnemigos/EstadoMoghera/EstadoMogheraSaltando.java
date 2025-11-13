package States.EstadoEnemigos.EstadoMoghera;

import Entidades.Enemigos.Moghera;

import Juego.ConstantesJuego;

public class EstadoMogheraSaltando extends EstadoMoghera{

    private boolean primeraVez;

    public EstadoMogheraSaltando(Moghera moghera) {
        super(moghera);
        primeraVez = true;
    }
    
    public void accionar() {
        moghera.getSkin().setTexturas("jumping_"+(moghera.getDireccion() == 'r' ? "right" : "left")+".png");

        if (!moghera.getEstadoInterrumpido()){
            if (primeraVez){
                moghera.getVelocidad().setSecond(ConstantesJuego.ALTURA_SALTO*2);
                primeraVez = false;
            }

            if (!moghera.isTocandoPiso() && moghera.getVelocidad().getSecond()>0){
                moghera.getPosition().setSecond(moghera.getPosition().getSecond()+moghera.getVelocidad().getSecond());
            } else {
                actualizarEstado();
            }
        } else {
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        if (moghera.getEstadoInterrumpido()){
            moghera.setEstado(new EstadoMogheraMuriendo(moghera));
        } else if (moghera.isTocandoPiso()) {
            moghera.setEstado(new EstadoMogheraEstatico(moghera));
        } else {
            moghera.setEstado(new EstadoMogheraCayendo(moghera));
        }
    }
}
