package Entidades.Proyectiles;

import Entidades.Skin;
import Entidades.Obstaculos.Pared;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Bomba extends Proyectil{

    public Bomba(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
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

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitProyectil(this);
    }

    public void visitPared(Pared pared) {
        nivel.eliminarEntidad(this);
    }
}
