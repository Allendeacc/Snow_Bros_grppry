package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Jefe extends EnemigoCongelable {
    public Jefe(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }
    
    //TODO

    public abstract void invocar();

    public abstract void moverse(float velocidad);

    public abstract void updateEstado();

    public abstract void recibirAtaque(int danio);

    public abstract void accionar();
}
