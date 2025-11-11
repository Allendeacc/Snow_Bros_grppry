package Entidades.Obstaculos;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class ParedDestructible extends Obstaculo {
    private int vida; 

    public ParedDestructible(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x, y, skin, nivel, direccion);
        vida=2; 
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES+5,ConstantesVista.TAMANIO_TILES};

        skin.setTexturas("paredDestructible_"+getGrupoPisos()+".png");
    }

    public void restarVida(){ //TODO tiene que morir cdo impacta con un enemigo bola de nieve
        if(vida!=0){
            vida--;
        } else{
            eliminarse();
        }
    }

    public int getVida(){
        return vida;
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitParedDestructible(this);
    }

}
