package States;

import Entidades.Enemigos.Enemigo;

public class EstadoSemiCongelado {
    private Enemigo enemigo;
    public EstadoSemiCongelado(Enemigo enemigo){
        this.enemigo = enemigo;
    }

    public void accionar(){
        enemigo.moverse(enemigo.getVelocidad());
    }
}
