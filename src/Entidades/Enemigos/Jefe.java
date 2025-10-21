package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EnemigoCongelable;

public abstract class Jefe extends EnemigoCongelable {
    public Jefe(int x, int y, Skin skin, Nivel nivel, int[] hitbox) {
        super(x, y, skin, nivel, hitbox);
    }
    
    //TODO

    public abstract void invocar();

    public abstract void moverse(float velocidad);

    public abstract void updateEstado();

    public abstract void recibirAtaque(int danio);

    public abstract void accionar();
}
