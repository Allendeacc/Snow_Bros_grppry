package Entidades.PowerUps;

import Entidades.Obstaculos.Pared;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PocionVerde extends PowerUp {
    
    public PocionVerde(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
    }
    
    @Override
    public void aplicarEfecto() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'aplicarEfecto'");
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPowerUp(this);
    }
}
