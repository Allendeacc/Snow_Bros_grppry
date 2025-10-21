package Juego;

import Entidades.Entidad;
import Entidades.Bro.Bro;
import Factories.Alternative1SkinFactory;
import Factories.BaseSkinFactory;
import Factories.SkinFactory;
import Grafica.ConstantesTeclado;
import Grafica.ConstantesVista;
import Grafica.ControladorGrafica;
import Hilos.HiloJugador;
import Juego.ModosDeJuego.*;
import Observers.Observer;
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

    @Override
    public void iniciar() {
        modoDeJuegoActual.getNivelActual().iniciarNivel();

        jugadorActual.setBro(new Bro(400,300, dominioTexturas.crearSkinBro(), modoDeJuegoActual.getNivelActual()));
        registrarEntidad(jugadorActual.getBro());
        //TODO HARDCODEO MAL MAL MAL!!!!!!''''1!!!

        hiloJugador.setBro(jugadorActual.getBro());
        hiloJugador.start();
    }

    public void configurar(){
        
    }

    @Override
    public void reiniciar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'reiniciar'");
    }

    @Override
    public void cambiarModoDeJuego(int modo) {
        switch (modo) {
            case 0: {modoDeJuegoActual = new ModoClasico(this); break;}
            case 1: {modoDeJuegoActual = new ModoContrarreloj(this); break;}
            case 2: {modoDeJuegoActual = new ModoSupervivencia(this); break;}
        }
    }

    @Override
    public void cambiarPosicionBro(char d) {
        jugadorActual.getBro().setDireccion(d);
        //jugadorActual.getBro().moverse(100); TODO HARDCODE ME ENCANTA EL HARDCODE 
    }

    @Override
    public void atacar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atacar'");
    }

    @Override
    public void cambiarDominio(String dominio) {
        switch (dominio) {
            case "Clasico":{ dominioTexturas = new BaseSkinFactory(); break;}
            case "Alternativo":{ dominioTexturas = new Alternative1SkinFactory(); break;}
        }
    }

    @Override
    public void seleccionarNivel(int nivel) {
        modoDeJuegoActual.getCargadorDeNivel().setSkinFactory(dominioTexturas); //por si cambie el dominio en algun momento
        modoDeJuegoActual.cargarNivel(nivel);
    }

    public Observer registrarEntidad(Entidad entidad){
        return controladorGrafica.registrarEntidad(entidad);
    }

}