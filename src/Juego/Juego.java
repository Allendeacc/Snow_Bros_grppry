package Juego;

import Factories.SkinFactory;
import Grafica.ControladorGrafica;
import Hilos.HiloJugador;
import Juego.ModosDeJuego.*;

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

    public void configurar(){
        
    }

    @Override
    public void reiniciar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'reiniciar'");
    }

    public void cambiarModoDeJuego(int modo) {
        switch (modo) {
            case 0: {modoDeJuegoActual = new ModoClasico(this); break;}
            case 1: {modoDeJuegoActual = new ModoContrarreloj(this); break;}
            case 2: {modoDeJuegoActual = new ModoSupervivencia(this); break;}
        }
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



    @Override
    public void cambiarDominio(String dominio) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cambiarDominio'");
    }



    @Override
    public void seleccionarNivel(int nivel) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'seleccionarNivel'");
    }

}