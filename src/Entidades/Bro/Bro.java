package Entidades.Bro;

import Colisiones.MovibleColisionante;
import Entidades.Entidad;
import Entidades.Skin;
import Grafica.ConstantesTeclado;
import Juego.Jugador;
import Juego.Nivel;

public class Bro extends Entidad implements MovibleColisionante {

    protected Jugador jugador;

    public static final int DANIO_BASE = 1;
    public static final float VELOCIDAD_BASE = 5;

    protected int danio;
    protected char direccion;
    protected float velocidadActual;
    protected int[] checkpoint;

    public Bro (int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        danio = DANIO_BASE;
        direccion = ConstantesTeclado.DERECHA;
        velocidadActual = VELOCIDAD_BASE;

    }

    public void setDireccion(char direccion) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}