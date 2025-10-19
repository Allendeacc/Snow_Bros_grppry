package Entidades.Bro;

import Entidades.Entidad;
import Entidades.Skin;
import Grafica.ConstantesTeclado;
import Juego.Jugador;
import Juego.Nivel;

public class Bro extends Entidad implements Visitor.MovibleColisionante {

    protected Jugador jugador;

    private static final int DANIO_BASE = 1;
    private static final float VELOCIDAD_BASE = 5;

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

    }

    public void accionar(){
        //TODO
    }
}