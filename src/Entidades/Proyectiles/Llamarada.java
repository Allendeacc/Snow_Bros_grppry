package Entidades.Proyectiles;

public class Llamarada extends Proyectil {
    
    public LLamarada(int x, int y){
        int[] position= {x,y};
        setPosition(position);
    }

    public void moverse(float velocidad){
        this.velocidad= velocidad;
    }
}
