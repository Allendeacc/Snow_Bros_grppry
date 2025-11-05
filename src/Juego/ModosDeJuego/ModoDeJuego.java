package Juego.ModosDeJuego;

import Entidades.Bro.Bro;
import Entidades.Entidad;
import Grafica.ConstantesVista;
import Hilos.HiloJugador;
import Juego.*;
import Juego.Nivel.Nivel;
import Observers.ObserverEntidad;
import Observers.ObserverTiempo;
import Parser.CargadorDeNivel;

public abstract class ModoDeJuego{
    protected Nivel nivelActual;
    protected CargadorDeNivel cargNivel;
    protected Juego juego;
    protected HiloJugador hiloJugador;
    protected int nroModo;
    protected String rutaNiveles;

    public ModoDeJuego(Juego juego, int nroModo){
        this.juego=juego;
        cargNivel = new CargadorDeNivel();
        hiloJugador = new HiloJugador();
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

    public void destruirHiloJugador(){
        hiloJugador.destruir();
    }

    public void iniciarHiloJugador(Bro bro){
        hiloJugador = new HiloJugador();
        hiloJugador.setBro(bro);
        hiloJugador.start();
    }

    public abstract void actualizarModoDeJuego(char tipoNotificacion);

    public void seGano(){
        hiloJugador.destruir();
        nivelActual.destruirHilos();
        juego.limpiarPantallaNivel();
        juego.mostrarSeGano();
    }

    public void sePerdio(){
        hiloJugador.destruir();
        nivelActual.destruirHilos();
        juego.limpiarPantallaNivel();
        juego.mostrarSePerdio();  
    }

    public abstract void noQuedanEnemigosVivos();

    public void reproducirSonido(String ruta){
        juego.reproducirSonido(ruta);
    }

    public void detenerSonido(){
        juego.detenerSonido();
    }

    public void ejecutarEvento(){
        nivelActual.getCreadorDeEntidad().createEntity('c', ConstantesVista.PANEL_ANCHO/2-ConstantesVista.TAMANIO_TILES, ConstantesVista.PANEL_ALTO, 'l');
    }

    public int getCuentaRegresivaEvento(){
        return ConstantesJuego.TIEMPO_HASTA_CALABAZA;
    }

}
