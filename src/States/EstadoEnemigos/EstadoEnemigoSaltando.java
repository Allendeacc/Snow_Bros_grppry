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
            if(enemigo.getVelocidad().getSecond()<5 && enemigo.getVelocidad().getSecond()>0){//ver q quede hacer
                System.out.println("cayendo");
                enemigo.setEstado(new EstadoEnemigoCayendo(enemigo));
            }
            else {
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
