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
        String nombreTextura;
        String grupoDePisos;
        switch (nivel.getNroPisoActual()) {
            case 3,4 -> {grupoDePisos = "2";}
            case 5,6 -> {grupoDePisos = "3";}
            case 7,8 -> {grupoDePisos = "4";}
            case 9 -> {grupoDePisos = "5";}
            case 10 -> {grupoDePisos = "6";}
            default -> {grupoDePisos = "1";}
        }
        nombreTextura = "paredDestructible_"+grupoDePisos+".png";
        skin.setTexturas(nombreTextura);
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
