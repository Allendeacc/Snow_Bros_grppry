package Entidades.PowerUps;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Fruta extends PowerUp {
    public Fruta(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        skin.setTexturas("fruta.png");
    }
    
    public void aplicarEfecto() {
        nivel.agregarPuntaje(puntajeObtenido);
        nivel.eliminarPowerUp(this);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPowerUp(this);
    }

    public void hintVisual(){
        skin.setTexturas("fruta_despawneando.gif");
    }
}
