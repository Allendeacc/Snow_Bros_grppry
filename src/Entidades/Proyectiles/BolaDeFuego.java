package Entidades.Proyectiles;

import Entidades.Skin;
import Entidades.Obstaculos.Pared;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class BolaDeFuego extends Proyectil  {
    

    public BolaDeFuego(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
    }

    public void moverse(float velocidad){
        this.velocidad= velocidad;
        if(direccion== 'l'){
            xyposition.setFirst(xyposition.getFirst()-(int)velocidad);
        }
        else{
            xyposition.setFirst(xyposition.getFirst()+(int)velocidad);
        }
        
       observer.actualizar();
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitProyectil(this);
    }

    @Override
    public void visitPared(Pared pared) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPared'");
    }
}
