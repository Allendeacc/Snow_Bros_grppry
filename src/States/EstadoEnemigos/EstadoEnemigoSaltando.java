package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoNoCongelable;
import States.EstadoEstatico;

public class EstadoEnemigoSaltando extends EstadoEnemigo{
    private boolean primero;

    public EstadoEnemigoSaltando(Enemigo enemigo){
        super(enemigo);
        primero= true;
    }

    public void accionar() {
       if (primero && !enemigo.getTocandoPiso()) {//implementar getTOcandoPiso en enemigos
            enemigo.saltar();//implementar metodo en enemigos
            primero= false;
        }
        else{
            if(enemigo.getVelocidad().getSecond()<0){
                enemigo.setEstado(new EstadoEnemigoCayendo(enemigo));
            }
            else{
                if(enemigo.getVelocidad().getSecond()==0){
                    enemigo.setEstado(new EstadoEnemigoEstatico(enemigo));
                }
            }
        }
    }

    public String getClaveState() {
        return "jumping";
    }

}
