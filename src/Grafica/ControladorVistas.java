package Grafica;

public interface ControladorVistas {
    public void accionarInicioJuego();

    public void accionarPantallaPrincipal();

    public void accionarPantallaPuntaje();

    public void accionarPantallaElegirNivel();

    public void seleccionarNivel(int nivel);

    public void cambiarDominio(String dominio);

    public void cambiarModoJuego(int modo);

    public void reintentarNivel();

    public void setNombreJugador(String nombre);

    public void actualizarRanking();

    public void reiniciarJugador();
}
