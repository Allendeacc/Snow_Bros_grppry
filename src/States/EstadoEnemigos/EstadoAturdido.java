package States.EstadoEnemigos;

import Entidades.Enemigos.EnemigoNoCongelable;
import States.EstadoEntidad;

public class EstadoAturdido implements EstadoEntidad {
    private EnemigoNoCongelable enemigo;
    
    public EstadoAturdido(EnemigoNoCongelable enemigo){
        this.enemigo = enemigo;
    }

    public void accionar(){
        //TODO supongo que necesitamos un método desaturdirse o algo asi
    }

    @Override
    public String getClaveState() {
        return "stunned";
    }
}
