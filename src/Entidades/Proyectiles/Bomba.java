package Entidades.Proyectiles;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Utilities.Pair;

public class Bomba extends Proyectil{

    public Bomba(int x, int y, Skin skin, Nivel nivel,char direccion){
        super(x,y,skin,nivel,direccion);
    }

     public void moverse(float velocidad){
        this.velocidad= velocidad;
        //TODO
        if(direccion== 'l'){
            xyposition.setFirst(xyposition.getFirst()-(int)velocidad);
            xyposition.setSecond(xyposition.getSecond()+(int)velocidad);
        }
        else{
            xyposition.setFirst(xyposition.getFirst()+(int)velocidad);
            xyposition.setSecond(xyposition.getSecond()+(int)velocidad);

        }
        
       observer.actualizar();
    }

    public void accionar(){
        //TODO
    }

    @Override
    public void aplicarGravedad() {
        //TODO
    }

    @Override
    public void setVelocidad(int vx, int vy) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setVelocidad'");
    }

    @Override
    public Pair<Integer, Integer> getVelocidad() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getVelocidad'");
    }
}
