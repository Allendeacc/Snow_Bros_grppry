package Entidades.PowerUps;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class VidaExtra extends PowerUp{

    public VidaExtra(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        skin.setTexturas("vida_extra.png");
    }

    @Override
    public void aplicarEfecto() {
        nivel.getBro().agregarVida();
        nivel.agregarPuntaje(puntajeObtenido);
        nivel.eliminarPowerUp(this);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPowerUp(this);
    }

    public void hintVisual(){
        skin.setTexturas("vida_extra_despawneando.gif");
    }
}
