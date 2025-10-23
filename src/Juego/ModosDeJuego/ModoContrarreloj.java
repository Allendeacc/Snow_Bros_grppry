package Juego.ModosDeJuego;

import Juego.ConstantesJuego;
import Juego.Juego;

public class ModoContrarreloj extends ModoDeJuego{

    private int cronometro;

    public ModoContrarreloj(Juego juego) {
        super(juego);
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
