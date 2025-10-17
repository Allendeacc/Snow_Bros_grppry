package Entidades.Proyectiles;

public class BolaDeFuego extends Proyectil  {

    public BolaDeFuego(int x, int y){
        int[] position= {x,y};
        setPosition(position);
    }

    public void moverse(float velocidad){
        this.velocidad= velocidad;
    }
}
