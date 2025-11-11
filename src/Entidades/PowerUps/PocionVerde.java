package Entidades.PowerUps;

import Efectos.EfectoDetenerEnemigos;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PocionVerde extends PowerUp {
    
    public PocionVerde(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        skin.setTexturas("pocion_verde.png");
    }
    
    @Override
    public void aplicarEfecto() {
        nivel.agregarEfectoDetenerEnemigos(new EfectoDetenerEnemigos(nivel));
        nivel.agregarPuntaje(puntajeObtenido);
        nivel.eliminarPowerUp(this);
    }

    @Override
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPowerUp(this);
    }
    
    @Override
    public void hintVisual(){
        skin.setTexturas("pocion_verde_despawneando.gif");
    }
}
