package States;

import Entidades.Enemigos.Enemigo;

public class EstadoAtaque implements EstadoEnemigo {

    private Enemigo enemigo;
    public EstadoAtaque(Enemigo enemigo){
        this.enemigo = enemigo;
    }

    public void accionar(){
        enemigo.moverse(enemigo.getVelocidad());
    }
    
}
