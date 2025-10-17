package Grafica;

import Entidades.Entidad;
import Observers.Observer;
import Juego.Jugador;
import Juego.ControladorJuego;

public interface ControladorGrafica {

    public void registrarControladorJuego(ControladorJuego controladorJuego);
    
    public void mostrarPantallaInicial();

    public void mostrarPantallaPuntaje();

    public void mostrarPantallaNivel();

    public void mostrarPantallaGameOver();

    public Observer registrarEntidad(Entidad entidad);

    public Observer registrarJugador(Jugador jugador);

}