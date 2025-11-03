package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoCayendo extends EstadoEnemigo{
    private boolean primero;

    public EstadoEnemigoCayendo(Enemigo enemigo){
        super(enemigo);
        primero = true;
    }

    public void accionar() {
        if (primero && !enemigo.getTocandoPiso()) {
            primero = false;
        }
        else{
            if(enemigo.getVelocidad().getSecond()==0){
                enemigo.setEstado(new EstadoEnemigoEstatico(enemigo));
            }
        }
    }

    public String getClaveState() {
        return "falling";
    }
}
