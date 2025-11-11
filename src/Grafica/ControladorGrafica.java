package Grafica;

import Entidades.Entidad;
import Juego.ControladorJuego;
import Juego.Jugador;
import Juego.Nivel.Nivel;
import Observers.Observer;
import Observers.ObserverEfectos;
import Observers.ObserverEntidad;
import Observers.ObserverTiempo;

public interface ControladorGrafica {

    public void registrarControladorJuego(ControladorJuego controladorJuego);
    
    public void mostrarPantallaPrincipal();

    public void mostrarPantallaPuntaje();

    public void mostrarPantallaNivel();

    public void mostrarPantallaGameOver(boolean gano);

    public void limpiarPantallaNivel();

    public void reproducirSonido(String nombreSonido, boolean enBucle);

    public void eliminarSonido(String nombreSonido);
    
    public void cargarSonido(String nombreSonido, String ruta);

    public void siguientePiso();

    public ObserverEfectos getObserverEfectoAzul();

    public ObserverEfectos getObserverEfectoVerde();

    public ObserverEfectos getObserverEfectoRojo();

    public ObserverEntidad registrarEntidad(Entidad entidad);

    public Observer registrarJugador(Jugador jugador);

    public ObserverTiempo registrarReloj(Nivel nivel);

    public ObserverTiempo registrarRelojInvertido(Nivel nivel);
}