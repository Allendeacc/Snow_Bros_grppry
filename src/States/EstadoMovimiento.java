package States;

import Entidades.Enemigos.Enemigo;

public class EstadoMovimiento implements EstadoEnemigo{
    private Enemigo enemigo;

    public EstadoMovimiento(Enemigo enemigo){
        this.enemigo = enemigo;
    }

    public void accionar(){
        enemigo.moverse(enemigo.getVelocidad());
    }
}
