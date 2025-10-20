package Juego;

public interface ControladorJuego {

    public void iniciar();
    public void reiniciar();
    public void cambiarModoDeJuego(int modo); //int????
    public void cambiarDireccionJugador(char d); //tiene que estar acá sí o sí esto??
    public void atacar(); //????????
    public void cambiarDominio(String dominio);
    public void seleccionarNivel(int nivel);

}
