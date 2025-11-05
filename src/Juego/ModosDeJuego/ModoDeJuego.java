package Juego.ModosDeJuego;

import Entidades.Bro.Bro;
import Entidades.Entidad;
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

    public ModoDeJuego(Juego juego, int nroModo){
        this.juego=juego;
        cargNivel = new CargadorDeNivel();
        hiloJugador = new HiloJugador();
        this.nroModo = nroModo;
    }

    public Nivel getNivelActual(){
        return nivelActual;
    }

    public Nivel cargarNivel(int nroDeNivel){
        nivelActual = cargNivel.cargarNivel(nroDeNivel);
        nivelActual.setModoDeJuego(this);
        nivelActual.setJugadorActual(juego.getJugadorActual());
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

    public abstract void seGano();

    public abstract void sePerdio();

    public abstract void noQuedanEnemigosVivos();

    public void reproducirSonido(String ruta){
        juego.reproducirSonido(ruta);
    }

    public void detenerSonido(){
        juego.detenerSonido();
    }

}
