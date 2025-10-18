package Juego;

import Grafica.ControladorGrafica;
import Hilos.hiloJugador; //todavia falta poner esa clase en Hilos

public class Juego implements ControladorJuego{
    private ControladorGrafica controladorGrafica;
    //private ReproductorDeSonido reproductorDeSonido; TODO
    private ModoDeJuego modoDeJuegoActual;
    private Jugador jugadorActual;
    private HiloJugador hiloJugador;
    private SkinFactory dominioTexturas;

    public Juego(ControladorGrafica controladorGrafica){

    }



    @Override
    public void iniciar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'iniciar'");
    }

    @Override
    public void reiniciar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'reiniciar'");
    }

    @Override
    public void cambiarModoDeJuego(int modo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cambiarModoDeJuego'");
    }

    @Override
    public void cambiarDireccionJugador(char d) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cambiarDireccionJugador'");
    }

    @Override
    public void atacar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atacar'");
    }

    @Override
    public void cambiarDominio() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cambiarDominio'");
    }

}