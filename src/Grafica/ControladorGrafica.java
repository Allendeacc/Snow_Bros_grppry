package Grafica;

import Entidades.Entidad;
import Observers.Observer;
import Juego.Jugador;
import Juego.ControladorJuego;

public interface ControladorGrafica {

    public void registrarControladorJuego(ControladorJuego controladorJuego);
    
    public void mostrarPantallaPrincipal();  // tiene sentido que juego acceda a esto?

    public void mostrarPantallaPuntaje(); // tiene sentido que juego acceda a esto?

    public void mostrarPantallaNivel();  // tiene sentido que juego acceda a esto?

    public void mostrarPantallaGameOver();

    public Observer registrarEntidad(Entidad entidad);

    public Observer registrarJugador(Jugador jugador);

}