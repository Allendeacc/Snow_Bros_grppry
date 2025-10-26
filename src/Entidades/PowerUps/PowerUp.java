package Entidades.PowerUps;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class PowerUp extends Entidad{  
    protected final int puntajeObtenido = 300;
    protected final int tiempoEnPantalla = 10;
    protected int tiempoRestanteEnPantalla;   

    public PowerUp(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        tiempoRestanteEnPantalla = tiempoEnPantalla;        
    }

    public int getPuntaje(){
        return puntajeObtenido;
    }

    public void restarTiempo(){
        if (tiempoRestanteEnPantalla > 0) {
            tiempoRestanteEnPantalla--;
        }
    }

    public abstract void aplicarEfecto();
}
