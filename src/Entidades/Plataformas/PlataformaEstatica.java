package Entidades.Plataformas;

public class PlataformaEstatica extends Plataforma{
    
    public PlataformaEstatica(int x, int y, Skin skin, Nivel nivel){
        int[] position= {x,y};
        setPosition(position);
        this.skin= skin;
        hitbox= //TODO;
        this.nivel= nivel;
    }

     
}
