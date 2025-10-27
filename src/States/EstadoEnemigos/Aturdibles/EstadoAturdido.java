package States.EstadoEnemigos.Aturdibles;

import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoNoCongelable;
import States.EstadoEnemigos.EstadoEnemigo;

public class EstadoAturdido extends EstadoEnemigo {
    
    private EnemigoNoCongelable enemigo;
    
    public EstadoAturdido(Enemigo enemigo){
        super(enemigo);
        claveState = "stunned";
    }

    public void accionar(){
        enemigo.setAturdido();
    }
}
