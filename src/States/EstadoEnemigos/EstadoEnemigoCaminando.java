package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Visitor.MovibleColisionante;

public class EstadoEnemigoCaminando extends EstadoEnemigo{
    private MovibleColisionante entidad;

    public EstadoEnemigoCaminando(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar(){
        enemigo.aplicarGravedad();
        entidad.accionar();
    }

    @Override
    public String getClaveState() {
        return "walking";
    }
}
