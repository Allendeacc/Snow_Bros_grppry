package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoEstatico extends EstadoEnemigo {
    private boolean primero; 

    public EstadoEnemigoEstatico(Enemigo enemigo){
        super(enemigo);
        primero= true;
    }

    public void accionar() {
        if (primero && !enemigo.getTocandoPiso()) {//implementar getTOcandoPiso en enemigos
            enemigo.saltar();//implementar metodo en enemigos
        }
        else{
            if(enemigo.getVelocidad().getSecond()==0){
                enemigo.setEstado(new EstadoEnemigoEstatico(enemigo));
            }
        }
    }

    public String getClaveState() {
        return "static";
    }
}
