package Entidades.PowerUps;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class PowerUp extends Entidad{  
    protected static int puntajeObtenido = 300;
    protected static int tiempoEnPantalla = 10; // segundos TO DO

    public PowerUp(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
    }

    public int getPuntaje(){
        return puntajeObtenido;
    }

    public abstract void aplicarEfecto();
}
