package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import Utilities.Pair;

public abstract class Jefe extends EnemigoCongelable implements Atacante{
    protected Pair<Integer,Integer> escaladoJefe;

    public Jefe(int x, int y, Skin skin, Nivel nivel, Pair<Integer,Integer> escaladoJefe) {
        super(x, y, skin, nivel);
        this.escaladoJefe = escaladoJefe;
    }

    public abstract void moverse();

    public abstract void updateEstado();

    public abstract void accionar();
}
