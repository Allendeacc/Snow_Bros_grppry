package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoNoCongelable;

public class EstadoEnemigoCayendo extends EstadoEnemigo{
    private boolean primero;

    public EstadoEnemigoCayendo(Enemigo enemigo){
        super(enemigo);
        primero= true;
    }

    public void accionar() {
        if (primero && !enemigo.getTocandoPiso()) {//implementar getTOcandoPiso en enemigos
            enemigo.cayendo();//implementar metodo en enemigos
            primero= false;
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
