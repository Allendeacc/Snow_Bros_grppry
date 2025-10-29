package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoMuriendo extends EstadoEnemigo{

    public EstadoEnemigoMuriendo(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar() {
        enemigo.eliminarse();
    }

    public String getClaveState() {
        return "dying";
    }
}
