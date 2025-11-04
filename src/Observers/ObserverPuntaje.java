package Observers;

import Juego.ModosDeJuego.ModoDeJuego;
import Juego.ModosDeJuego.ModoSupervivencia;

public class ObserverPuntaje implements Observer{
    
    private ModoSupervivencia modoDeJuego;

    public ObserverPuntaje(ModoSupervivencia modoDeJuego){
        this.modoDeJuego = modoDeJuego;
    }

    public void actualizar(){
        modoDeJuego.actualizarModoDeJuego('p');
    }
}
