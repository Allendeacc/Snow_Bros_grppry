package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoMuriendo extends EstadoEnemigo{

    //esto es por si decidimos anadir la animacion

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
