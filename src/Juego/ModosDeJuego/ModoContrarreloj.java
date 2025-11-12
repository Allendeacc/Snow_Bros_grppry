package Juego.ModosDeJuego;

import Grafica.ConstantesVista;
import Hilos.Hilo;
import Juego.ConstantesJuego;
import Juego.Juego;
import Juego.Nivel.Nivel;
import Observers.ObserverTiempo;

public class ModoContrarreloj extends ModoDeJuego{

    private final static int DELAY_CAMBIO_DE_PISO = ConstantesVista.FPS*3;

    public ModoContrarreloj(Juego juego) {
        super(juego, 2);
    }
    
    public Nivel cargarNivel(int nroDeNivel){
        nivelActual = cargNivel.cargarNivel(nroDeNivel, rutaNiveles);
        nivelActual.setModoDeJuego(this);
        nivelActual.setJugadorActual(juego.getJugadorActual());
        juego.getJugadorActual().setObserverVida();
        juego.getJugadorActual().setObserverPuntaje(null);
        
        return nivelActual;
    }

    public void noQuedanEnemigosVivos() {

        new Hilo() {
            private int framesTranscurridos = 0;
            public void run(){
                double intervaloAccion = 1000000000/ConstantesVista.FPS;
                double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
                while(framesTranscurridos!=DELAY_CAMBIO_DE_PISO){ 
                    framesTranscurridos++;     
                    try {
                        long tiempoRestante = obtenerTiempoRestante(proximoIntervaloAccion);
                        if(tiempoRestante>0){
                            sleep(tiempoRestante);
                        }
                        proximoIntervaloAccion += intervaloAccion;
                    } catch (InterruptedException ex) {
                    }
                }
                juego.siguientePiso();
                nivelActual.siguientePiso();
            }
        }.start();

    }

    public ObserverTiempo registrarReloj(Nivel nivel){
        return juego.registrarRelojInvertido(nivel);
    }

    public void actualizarModoDeJuegoPuntaje() {}

    public void actualizarModoDeJuegoVida(){
        if(juego.getJugadorActual().getVidas() <= 0){
            sePerdio();
        }
    }

    public void actualizarModoDeJuegoPorPisos() {
        if(!nivelActual.quedanPisos()){
            seGano();
        }
    }

    public void actualizarModoDeJuegoPorTiempo() {
        if(nivelActual.getTiempoTranscurrido() > ConstantesJuego.TIEMPO_CONTRARRELOJ || juego.getJugadorActual().getVidas()<=0){
            sePerdio();
        }
    }
}
