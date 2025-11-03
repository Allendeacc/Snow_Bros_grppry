package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.Saltante;

public class EstadoEnemigoSaltando extends EstadoEnemigo{
    private boolean primero;

    public EstadoEnemigoSaltando(Enemigo enemigo){
        super(enemigo);
        primero = true;
    }

    public void accionar() {
       if (primero && enemigo.getTocandoPiso()) {
            ((Saltante)enemigo).saltar(); //Los enemigos que implementan la interface saltante pueden saltar ...
            primero = false;
        }
        else{
            enemigo.getPosition().setSecond(enemigo.getPosition().getSecond()+enemigo.getVelocidad().getSecond());
            if(enemigo.getVelocidad().getSecond()<0){//ver q quede hacer
                enemigo.setEstado(new EstadoEnemigoCayendo(enemigo));
            }
            else {
                if(enemigo.getTocandoPiso() && enemigo.getVelocidad().getSecond()==0){
                    enemigo.setEstado(new EstadoEnemigoEstatico(enemigo));
                }
            }
        }
    }

    public String getClaveState() {
        return "jumping";
    }

}
