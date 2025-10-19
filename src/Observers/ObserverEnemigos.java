package Observers;

import Juego.Nivel;
import Juego.ModosDeJuego.ModoDeJuego;
public class ObserverEnemigos implements Observer{ // Observer Logico

    protected Nivel nivelObservado;
    protected ModoDeJuego modoDeJuego;

    public ObserverEnemigos(Nivel nivelObservado){
        this.nivelObservado = nivelObservado;
    }

    public void actualizar(){
        modoDeJuego.seGano(); // chequear
    }
}
