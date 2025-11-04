package Juego.ModosDeJuego;

import Juego.ConstantesJuego;
import Juego.Juego;

public class ModoContrarreloj extends ModoDeJuego{

    private double cronometro;

    public ModoContrarreloj(Juego juego) {
        super(juego, 2);
        cronometro = ConstantesJuego.TIEMPO_CONTRARRELOJ;
    }

    public void seGano() {
        //TODO: implementar
    }

    public void sePerdio() {
        //TODO: implementar
    }

    public void noQuedanEnemigosVivos() {}

}
