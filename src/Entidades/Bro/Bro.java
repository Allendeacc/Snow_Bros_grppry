package Entidades.Bro;

import Juego.Jugador;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel;

import Grafica.ConstantesTeclado;

public class Bro extends Entidad implements MovibleColisionante {

    protected Jugador jugador;

    public static final int DANIO_BASE = 1;
    public static final float VELOCIDAD_BASE = ;//to do xD

    protected int danio;
    protected char direccion;
    protected float velocidadActual;
    protected int[] checkpoint;

    public Bro (int x, int y, Skin s, Nivel n){
        super.position = new int[2];
        super.position [0] = x;
        super.position [1] = y;
        super.skin = s;
        super.nivel = n;
        danio = DANIO_BASE;
        direccion = ConstanteTeclado.DERECHA;
        velocidadActual = VELOCIDAD_BASE;

    }
}