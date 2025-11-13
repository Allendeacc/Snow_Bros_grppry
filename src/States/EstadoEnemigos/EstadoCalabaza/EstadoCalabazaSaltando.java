package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;
import Juego.ConstantesJuego;

public class EstadoCalabazaSaltando extends EstadoCalabaza{
    private boolean primeraVez;

    public EstadoCalabazaSaltando(Calabaza calabaza) {
        super(calabaza);
        primeraVez = true;
    }
    
    public void accionar() {
        calabaza.getSkin().setTexturas("jumping_"+(calabaza.getDireccion() == 'r' ? "right" : "left")+".png");

        if (!calabaza.getEstadoInterrumpido()){
            if (primeraVez){
                calabaza.getVelocidad().setSecond(ConstantesJuego.ALTURA_SALTO);
                primeraVez = false;
            }

            if (!calabaza.isTocandoPiso() && calabaza.getVelocidad().getSecond()>0){
                calabaza.getPosition().setSecond(calabaza.getPosition().getSecond()+calabaza.getVelocidad().getSecond());
            } 
            else {
                actualizarEstado();
            }
        } else {
            actualizarEstado();
        }
    }
    
    public void actualizarEstado(){
        if (calabaza.getEstadoInterrumpido()){
            calabaza.setEstado(new EstadoCalabazaMuriendo(calabaza));
        } else if (calabaza.isTocandoPiso()) {
            calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
        } else {
            calabaza.setEstado(new EstadoCalabazaCayendo(calabaza));
        }
    }
}
