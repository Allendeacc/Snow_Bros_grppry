package Juego;

public interface ControladorJuego {

    public void iniciar();
    public void reiniciar();
    public void cambiarModoDeJuego(int modo);
    public void cambiarDominio(String dominio);
    public void seleccionarNivel(int nivel);
    public void addTecla(char tecla);
    public void removeTecla(char tecla);
    public void setNombreJugador(String nombre);
    public int getNroModoDeJuegoActual();
    public Jugador getJugadorActual();
    public void reiniciarJugador();

    // Metodos debug -> pueden o no funcionar
    public void reiniciarDebug();
    public void siguientePisoDebug();
}
