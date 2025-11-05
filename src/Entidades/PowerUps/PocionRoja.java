package Entidades.PowerUps;

import Efectos.EfectoMasDanio;
import Entidades.Skin;
import Juego.Nivel.ConstantesEntidades;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PocionRoja extends PowerUp {

    public PocionRoja(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        skin.setTexturas("pocion_roja.png");
    }
    
    @Override
    public void aplicarEfecto() {
        nivel.agregarEfecto(new EfectoMasDanio(nivel.getBro()),ConstantesEntidades.pocionRoja);
        nivel.agregarPuntaje(puntajeObtenido);
        nivel.eliminarPowerUp(this);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPowerUp(this);
    }
    
    public void hintVisual(){
        skin.setTexturas("pocion_roja_despawneando.gif");
    }
}
