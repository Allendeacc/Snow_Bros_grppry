package Juego;

import Entidades.Entidad;
import Factories.Alternative1SkinFactory;
import Factories.BaseSkinFactory;
import Factories.SkinFactory;
import Grafica.ControladorGrafica;
import Hilos.HiloJugador;
import Juego.ModosDeJuego.*;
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

        modoDeJuegoActual.getNivelActual().setJugadorActual(jugadorActual);
        controladorGrafica.registrarJugador(jugadorActual);
        
        hiloJugador.setBro(jugadorActual.getBro());
        hiloJugador.start();
    }

    public void configurar(){
        //TODO: creo que no hace falta este metodo ya pero por si
    }

    public void reiniciar() {
        // TODO Auto-generated method stub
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
        controladorGrafica.mostrarPantallaGameOver();
        try {
            hiloJugador.wait(100);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public void addTecla(char tecla){
        jugadorActual.getBro().addATeclas(tecla);
    }

    public void removeTecla(char tecla){
        jugadorActual.getBro().removeATeclas(tecla);
    }
}