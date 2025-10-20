package States;

import Entidades.Enemigos.Enemigo;

public class EstadoCongelado implements EstadoEnemigo{
    private Enemigo enemigo;

    public EstadoCongelado(Enemigo enemigo){
        this.enemigo = enemigo;
    }

    public void accionar(){
        enemigo.moverse(enemigo.getVelocidad());
    }
}
