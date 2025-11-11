package Juego;

public interface ControladorJuego {

    public void iniciar();
    public void reiniciar();
    public void cambiarModoDeJuego(int modo); //int????
    public void cambiarPosicionBro(char d); //tiene que estar acá sí o sí esto??
    public void cambiarDominio(String dominio);
    public void seleccionarNivel(int nivel);
    public void addTecla(char tecla);
    public void removeTecla(char tecla);
    public void setNombreJugador(String nombre);
    public int getNroModoDeJuegoActual();
    public Jugador getJugadorActual();
    public void reiniciarJugador();

    // TODO : quizas sacar
    public void reiniciarDebug();
    public void siguientePisoDebug();
}
