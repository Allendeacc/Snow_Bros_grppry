package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoCayendo extends EstadoEnemigo{

    public EstadoEnemigoCayendo(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar() {
        if (enemigo.getTocandoPiso() && !enemigo.getEstadoInterrumpido()){// Es decir si toco piso y no lo atacaron
            enemigo.setEstado(new EstadoEnemigoEstatico(enemigo));
        }
        // else if(enemigo.getEstadoInterrumpido()){
        //     if(enemigo.getVelocidad().getSecond()==0){
        //         enemigo.setEstado(new EstadoEnemigoEstatico(enemigo));
        //     }
        // } // No necesita saber nada mas, porque en caso de seguir cayendo simplemente sigue y si no entra en el if
        // Pregunta seria el enemigo cuando cae no se va a mover o si?? (NO PLS)
    }

    public String getClaveState() {
        return "falling";
    }
}
