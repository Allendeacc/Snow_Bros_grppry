package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.Enemigos.Kamakichi;
import Grafica.ConstantesVista;

public class EstadoKamakichiCaminando extends EstadoKamakichi{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoKamakichiCaminando(Kamakichi kamakichi){
        super(kamakichi);
    }
    
    public void accionar() {
        kamakichi.getSkin().setTexturas("static.gif");

        contadorAcciones++;

        if(contadorAcciones==1){
            kamakichi.elegirDireccion();
        }
        
        if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && !kamakichi.getEstadoInterrumpido()){
            switch (kamakichi.getIntencionVertical()) {
                case 'u' -> {moverArriba();}
                case 'd' -> {moverAbajo();}
            }
        }
        else {
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        if(!kamakichi.getEstadoInterrumpido()){
            kamakichi.setEstado(new EstadoKamakichiEstatico(kamakichi));
        }
        else if(kamakichi.getEstadoInterrumpido()){
            kamakichi.setEstado(new EstadoKamakichiMuriendo(kamakichi));
        }
    }

    private void moverArriba(){
        if(kamakichi.getPosition().getSecond() + kamakichi.getHitBox()[1]/2 < ConstantesVista.PANEL_ALTO){
            kamakichi.getNivel().chequearColisiones(kamakichi);
            kamakichi.getPosition().setSecond(kamakichi.getPosition().getSecond() + kamakichi.getVelocidad().getSecond());
        } else {
            kamakichi.setIntencionVertical('u');
        }
    }

    private void moverAbajo(){
        if(kamakichi.getPosition().getSecond() - kamakichi.getHitBox()[1]/2 > 0){
            kamakichi.getNivel().chequearColisiones(kamakichi);
            kamakichi.getPosition().setSecond(kamakichi.getPosition().getSecond() - kamakichi.getVelocidad().getSecond());
        } else {
            kamakichi.setIntencionVertical('d');
        }
    }
}
