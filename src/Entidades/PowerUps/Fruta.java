package Entidades.PowerUps;

public class Fruta extends PowerUp {
    public Fruta(int x, int y, Skin skin, Nivel nivel){
        int[] position= {x,y};
        setPosition(position);
        this.skin= skin;
        hitbox= //TODO;
        this.nivel= nivel;
    }
    
    public void aplicarEfecto() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'aplicarEfecto'");
    }
}
