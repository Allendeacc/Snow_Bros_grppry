package States;

import Entidades.Enemigos.Enemigo;

public class EstadoAturdido implements EstadoEnemigo {
    private Enemigo enemigo;
    public EstadoAturdido(Enemigo enemigo){
        this.enemigo = enemigo;
    }

    public void accionar(){
        enemigo.moverse(enemigo.getVelocidad());
    }
}
