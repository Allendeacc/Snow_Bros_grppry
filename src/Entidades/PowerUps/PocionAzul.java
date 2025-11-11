package Entidades.PowerUps;

import Efectos.EfectoVelocidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PocionAzul extends PowerUp{

    public PocionAzul(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        skin.setTexturas("pocion_azul.png");
    }
    
    @Override
    public void aplicarEfecto() {
        nivel.agregarEfectoVelocidad(new EfectoVelocidad(nivel.getBro()));
        nivel.agregarPuntaje(puntajeObtenido);
        nivel.eliminarPowerUp(this);
    }
    
    @Override
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPowerUp(this);
    }
    
    @Override
    public void hintVisual(){
        skin.setTexturas("pocion_azul_despawneando.gif");
    }
}
