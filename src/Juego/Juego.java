package Juego;

import Entidades.Entidad;
import Factories.Alternative1SkinFactory;
import Factories.BaseSkinFactory;
import Factories.SkinFactory;
import Grafica.ControladorGrafica;
import Juego.ModosDeJuego.*;
import Juego.Nivel.Nivel;
import Observers.ObserverEfectos;
import Observers.ObserverEntidad;
import Observers.ObserverTiempo;
import Sonido.ReproductorDeSonido;

public class Juego implements ControladorJuego{
    private ControladorGrafica controladorGrafica;
    private ReproductorDeSonido reproductorDeSonido;
    private ModoDeJuego modoDeJuegoActual;
    private Jugador jugadorActual;
    private SkinFactory dominioTexturas;

    public Juego(ControladorGrafica controladorGrafica){
        this.controladorGrafica = controladorGrafica;

        dominioTexturas = new BaseSkinFactory();
        modoDeJuegoActual = new ModoClasico(this);
        modoDeJuegoActual.getCargadorDeNivel().setSkinFactory(dominioTexturas);

        jugadorActual = new Jugador(this);

        reproductorDeSonido = new ReproductorDeSonido();
    }

    public void iniciar() {
        modoDeJuegoActual.getNivelActual().iniciarNivel();

        modoDeJuegoActual.getNivelActual().setJugadorActual(jugadorActual);
        controladorGrafica.registrarJugador(jugadorActual);
    }

    public void configurar(){
        //TODO: creo que no hace falta este metodo ya pero por si
    }

    public void reiniciar() {
        reiniciarJugador();
        modoDeJuegoActual.reiniciarNivel();
    }

    public void cambiarModoDeJuego(int modo) {
        switch (modo) {
            case 0 ->  {modoDeJuegoActual = new ModoClasico(this); }
            case 1 ->  {modoDeJuegoActual = new ModoSupervivencia(this); }
            case 2 ->  {modoDeJuegoActual = new ModoContrarreloj(this); }
        }
    }

    public void cambiarPosicionBro(char d) {
        jugadorActual.getBro().setDireccion(d);
    }
    
    public void cambiarDominio(String dominio) {
        switch (dominio) {
            case "Clasico" -> {dominioTexturas = new BaseSkinFactory();}
            case "Alternativo" -> { dominioTexturas = new Alternative1SkinFactory();}
        }
    }

    public void seleccionarNivel(int nivel) {
        modoDeJuegoActual.getCargadorDeNivel().setSkinFactory(dominioTexturas); // por si cambie el dominio en algun momento
        modoDeJuegoActual.cargarNivel(nivel);
    }

    public ObserverEntidad registrarEntidad(Entidad entidad){
        return controladorGrafica.registrarEntidad(entidad);
    }

    public ObserverTiempo registrarReloj(Nivel nivel){
        return controladorGrafica.registrarReloj(nivel);
    }

    public ObserverTiempo registrarRelojInvertido(Nivel nivel){
        return controladorGrafica.registrarRelojInvertido(nivel);
    }

    public Jugador getJugadorActual(){
        return jugadorActual;
    }

    public ModoDeJuego getModoDeJuegoActual(){
        return modoDeJuegoActual;
    }

    public void mostrarSeGano(){
        controladorGrafica.mostrarPantallaGameOver(true);
    }

    public void mostrarSePerdio(){
        controladorGrafica.mostrarPantallaGameOver(false);
    }

    public void addTecla(char tecla){
        jugadorActual.getBro().addATeclas(tecla);
    }

    public void removeTecla(char tecla){
        jugadorActual.getBro().removeATeclas(tecla);
    }

    public void limpiarPantallaNivel(){
        // limpia la pantalla del nivel antes de mostrar el game over
        // para evitar que queden entidades visibles en el fondo si
        // se vuelve al menu principal y se inicia un nivel

        // no funciona bien :/ (chequear Grafica.java)
        controladorGrafica.limpiarPantallaNivel();
    }

    public void setNombreJugador(String nombre){
        jugadorActual.setNombre(nombre);
    }

    public int getNroModoDeJuegoActual(){
        return modoDeJuegoActual.getNroModo();
    }

    public void reproducirSonido(String nombreSonido, boolean enBucle){
        controladorGrafica.reproducirSonido(nombreSonido, enBucle);
    }

    public void eliminarSonido(String nombreSonido){
        controladorGrafica.eliminarSonido(nombreSonido);
    }
    
    public void cargarSonido(String nombreSonido, String ruta){
        controladorGrafica.cargarSonido(nombreSonido, ruta);
    }

    public void siguientePiso(){
        controladorGrafica.siguientePiso();
    }

    public void reiniciarDebug(){
        modoDeJuegoActual.reiniciarDebug();
    }
    public void siguientePisoDebug(){
        modoDeJuegoActual.noQuedanEnemigosVivos();
    }

    public ObserverEfectos getObserverEfectoAzul(){
        return controladorGrafica.getObserverEfectoAzul();
    }

    public ObserverEfectos getObserverEfectoRojo(){
        return controladorGrafica.getObserverEfectoRojo();
    }

    public ObserverEfectos getObserverEfectoVerde(){
        return controladorGrafica.getObserverEfectoVerde();
    }

    public void reiniciarJugador(){
        System.out.println("llegue");
        jugadorActual.reiniciar();
    }
}