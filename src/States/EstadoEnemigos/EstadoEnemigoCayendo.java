package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoCayendo extends EstadoEnemigo{

    public EstadoEnemigoCayendo(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar() {
        enemigo.aplicarGravedad();
        enemigo.accionar(); 
    }

    public String getClaveState() {
        return "falling";
    }
}
