package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;
import Juego.ConstantesJuego;

public class EstadoCalabazaSaltando extends EstadoCalabaza{
    private boolean primeraVez;

    public EstadoCalabazaSaltando(Calabaza calabaza) {
        super(calabaza);
        primeraVez = true;
    }

    @Override
    public String getClaveState() {
        return "jumping";
    }
    
    @Override
    public void accionar() {
        if (!calabaza.getEstadoInterrumpido()){
            if (primeraVez){
                calabaza.getVelocidad().setSecond(ConstantesJuego.ALTURA_SALTO);
                primeraVez = false;
            }
            if (!calabaza.getTocandoPiso() && calabaza.getVelocidad().getSecond()>0){
                calabaza.getPosition().setSecond(calabaza.getPosition().getSecond()+calabaza.getVelocidad().getSecond());
            } else actualizarEstado();
        } else {
            actualizarEstado();
        }
    }
    
    @Override
    public void actualizarEstado(){
        if (calabaza.getEstadoInterrumpido()){
            calabaza.setEstado(new EstadoCalabazaMuriendo(calabaza));
        } else if (calabaza.getTocandoPiso()) {
            calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
        } else calabaza.setEstado(new EstadoCalabazaCayendo(calabaza));
    }
}
