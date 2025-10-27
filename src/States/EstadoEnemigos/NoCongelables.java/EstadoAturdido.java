package States.EstadoEnemigos.NoCongelable;

import Entidades.Enemigos.EnemigoNoCongelable;

public class EstadoAturdido extends EstadoEnemigo {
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
