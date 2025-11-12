package Juego.ModosDeJuego;

import Entidades.Entidad;
import Grafica.ConstantesVista;
import Juego.*;
import Juego.Nivel.Nivel;
import Observers.ObserverEfectos;
import Observers.ObserverEntidad;
import Observers.ObserverTiempo;
import Parser.CargadorDeNivel;

public abstract class ModoDeJuego{
    protected Nivel nivelActual;
    protected CargadorDeNivel cargNivel;
    protected Juego juego;
    protected int nroModo;
    protected String rutaNiveles;

    public ModoDeJuego(Juego juego, int nroModo){
        this.juego=juego;
        cargNivel = new CargadorDeNivel();
        this.nroModo = nroModo;
        rutaNiveles = "";
    }

    public Nivel getNivelActual(){
        return nivelActual;
    }

    public Nivel cargarNivel(int nroDeNivel){
        nivelActual = cargNivel.cargarNivel(nroDeNivel, rutaNiveles);
        nivelActual.setModoDeJuego(this);
        nivelActual.setJugadorActual(juego.getJugadorActual());
        juego.getJugadorActual().setObserverVida();
        
        return nivelActual;
    }

    public void reiniciarNivel(){
        cargarNivel(nivelActual.getNumeroDeNivel());
    }

    public CargadorDeNivel getCargadorDeNivel(){
        return cargNivel;
    }

    public ObserverEntidad registrarEntidad(Entidad entidad){
        return juego.registrarEntidad(entidad);
    }

    public ObserverTiempo registrarReloj(Nivel nivel){
        return juego.registrarReloj(nivel);
    }

    public int getNroModo(){
        return nroModo;
    }

    public abstract void actualizarModoDeJuegoPuntaje();

    public abstract void actualizarModoDeJuegoVida();

    public abstract void actualizarModoDeJuegoPorPisos();

    public abstract void actualizarModoDeJuegoPorTiempo();

    public void seGano(){
        nivelActual.destruirHilos();
        juego.limpiarPantallaNivel();
        juego.mostrarSeGano();
    }

    public void sePerdio(){
        nivelActual.destruirHilos();
        juego.limpiarPantallaNivel();
        juego.mostrarSePerdio();  
    }

    public void reiniciarDebug(){
        nivelActual.destruirHilos();
    }

    public abstract void noQuedanEnemigosVivos();

    public void reproducirSonido(String nombreSonido, boolean enBucle){
        juego.reproducirSonido(nombreSonido, enBucle);
    }

    public void eliminarSonido(String nombreSonido){
        juego.eliminarSonido(nombreSonido);
    }
    
    public void cargarSonido(String nombreSonido, String ruta){
        juego.cargarSonido(nombreSonido, ruta);
    }

    public void ejecutarEvento(){
        nivelActual.getCreadorDeEntidad().createEntity('c', ConstantesVista.PANEL_ANCHO/2-ConstantesVista.TAMANIO_TILES, ConstantesVista.PANEL_ALTO, 'l');
    }

    public int getCuentaRegresivaEvento(){
        return ConstantesJuego.TIEMPO_HASTA_CALABAZA;
    }

    public ObserverEfectos getObserverEfectoAzul(){
        return juego.getObserverEfectoAzul();
    }

    public ObserverEfectos getObserverEfectoVerde(){
        return juego.getObserverEfectoVerde();
    }

    public ObserverEfectos getObserverEfectoRojo(){
        return juego.getObserverEfectoRojo();
    }
}
