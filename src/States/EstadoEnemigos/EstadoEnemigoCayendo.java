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
        else if(enemigo.getEstadoInterrumpido()){
            enemigo.setEstado(new EstadoEnemigoMuriendo(enemigo));
        }
    }

    public String getClaveState() {
        return "falling";
    }
}
