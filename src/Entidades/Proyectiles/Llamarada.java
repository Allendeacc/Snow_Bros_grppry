package Entidades.Proyectiles;

public class Llamarada extends Proyectil {
    
    public LLamarada(int x, int y, Skin skin, Nivel nivel){
        int[] position= {x,y};
        setPosition(position);
        this.skin= skin;
        hitbox= //TODO;
        this.nivel= nivel;
    }

    public void moverse(float velocidad){
        this.velocidad= velocidad;
    }
}
