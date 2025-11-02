package Juego.ModosDeJuego;

import Juego.ConstantesJuego;
import Juego.Juego;

public class ModoSupervivencia extends ModoDeJuego{

    private int puntajeMaximo;

    public ModoSupervivencia(Juego juego) {
        super(juego, 1);
        puntajeMaximo = ConstantesJuego.PUNTAJE_A_CONSEGUIR_SUPERVIVENCIA;
    }

    public void seGano() {
        //TODO: implementar
    }

    public void sePerdio() {
        //TODO: implementar
    }

    public void noQuedanEnemigosVivos() {}

}
