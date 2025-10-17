package Grafica;

public interface ControladorVistas {
    public void accionarInicioJuego();

    public void accionarPantallaPrincipal();

    public void accionarPantallaPuntaje();

    public void accionarPantallaElegirNivel();

    public void cambiarDominio(String dominio);

    public void cambiarModoJuego(int modo);
}
