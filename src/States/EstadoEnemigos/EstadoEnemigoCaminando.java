package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Visitor.MovibleColisionante;

public class EstadoEnemigoCaminando extends EstadoEnemigo{

    public EstadoEnemigoCaminando(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar(){
        enemigo.accionar();
    }

    @Override
    public String getClaveState() {
        return "walking";
    }
}
