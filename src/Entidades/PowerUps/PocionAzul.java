package Entidades.PowerUps;

import Efectos.EfectoVelocidad;
import Entidades.Skin;
import Juego.Nivel.ConstantesEntidades;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PocionAzul extends PowerUp{

    public PocionAzul(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        skin.setTexturas("pocion_azul.png");
    }
    
    @Override
    public void aplicarEfecto() {
        nivel.agregarEfecto(new EfectoVelocidad(nivel.getBro()), ConstantesEntidades.pocionAzul);
        nivel.agregarPuntaje(puntajeObtenido);
        nivel.eliminarPowerUp(this);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPowerUp(this);
    }
    
    public void hintVisual(){
        skin.setTexturas("pocion_azul_despawneando.gif");
    }
}
