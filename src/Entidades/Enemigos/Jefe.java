package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Jefe extends EnemigoCongelable implements Atacante{

    public Jefe(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }

    public abstract void moverse();

    public abstract void updateEstado();

    public abstract void accionar();
}
