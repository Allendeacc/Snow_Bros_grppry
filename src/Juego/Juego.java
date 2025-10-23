package Juego;

import Entidades.Entidad;
import Factories.Alternative1SkinFactory;
import Factories.BaseSkinFactory;
import Factories.SkinFactory;
import Grafica.ControladorGrafica;
import Hilos.HiloJugador;
import Juego.ModosDeJuego.*;
import Observers.Observer;
import Observers.ObserverEntidad;
import Sonido.ReproductorDeSonido;

public class Juego implements ControladorJuego{
    private ControladorGrafica controladorGrafica;
    private ReproductorDeSonido reproductorDeSonido;
    private ModoDeJuego modoDeJuegoActual;
    private Jugador jugadorActual;
    private HiloJugador hiloJugador;
    private SkinFactory dominioTexturas;

    public Juego(ControladorGrafica controladorGrafica){
        this.controladorGrafica = controladorGrafica;

        dominioTexturas = new BaseSkinFactory();
        modoDeJuegoActual = new ModoClasico(this);
        modoDeJuegoActual.getCargadorDeNivel().setSkinFactory(dominioTexturas);

        hiloJugador = new HiloJugador();
        jugadorActual = new Jugador();

        reproductorDeSonido = new ReproductorDeSonido();
    }

    public void iniciar() {
        modoDeJuegoActual.getNivelActual().iniciarNivel();

        hiloJugador.setBro(jugadorActual.getBro());
        hiloJugador.start();
    }

    public void configurar(){
        
    }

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

    public void cambiarPosicionBro(char d) {
        jugadorActual.getBro().setDireccion(d);
        jugadorActual.getBro().moverse(jugadorActual.getBro().getVelocidad()); //mover al hiljugador segun sea necesario
    }

    public void atacar() {
        jugadorActual.getBro().invocar();
    }
    
    public void cambiarDominio(String dominio) {
        switch (dominio) {
            case "Clasico":{ dominioTexturas = new BaseSkinFactory(); break;}
            case "Alternativo":{ dominioTexturas = new Alternative1SkinFactory(); break;}
        }
    }

    public void seleccionarNivel(int nivel) {
        modoDeJuegoActual.getCargadorDeNivel().setSkinFactory(dominioTexturas); //por si cambie el dominio en algun momento
        modoDeJuegoActual.cargarNivel(nivel);
    }

    public ObserverEntidad registrarEntidad(Entidad entidad){
        return controladorGrafica.registrarEntidad(entidad);
    }

    public Jugador getJugadorActual(){
        return jugadorActual;
    }

    public void mostrarSeGano(){
        // llama a la grafica para q muestre la pantalla de cuando se gana
    }

    public void mostrarSePerdio(){
        // llama a la grafica para q muestre la pantalla de game over
    }
}