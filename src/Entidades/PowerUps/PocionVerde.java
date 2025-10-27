package Entidades.PowerUps;

import Efectos.EfectoDetenerEnemigos;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PocionVerde extends PowerUp {
    
    public PocionVerde(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
    }
    
    @Override
    public void aplicarEfecto() {
        nivel.agregarEfecto(new EfectoDetenerEnemigos(nivel));
        nivel.agregarPuntaje(puntajeObtenido);
        nivel.eliminarPowerUp(this);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPowerUp(this);
    }

}
