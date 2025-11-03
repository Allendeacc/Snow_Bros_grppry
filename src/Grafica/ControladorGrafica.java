package Grafica;

import Entidades.Entidad;
import Juego.ControladorJuego;
import Juego.Jugador;
import Observers.Observer;
import Observers.ObserverEntidad;

public interface ControladorGrafica {

    public void registrarControladorJuego(ControladorJuego controladorJuego);
    
    public void mostrarPantallaPrincipal();

    public void mostrarPantallaPuntaje();

    public void mostrarPantallaNivel();

    public void mostrarPantallaGameOver(boolean gano);

    public ObserverEntidad registrarEntidad(Entidad entidad);

    public Observer registrarJugador(Jugador jugador);

    public void limpiarPantallaNivel();

}