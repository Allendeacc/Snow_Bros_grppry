package Hilos;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Observers.ObserverTiempo;

public class HiloTiempo extends Hilo{
    private long inicio;     // tiempo en nanosegundos al arrancar
    private double segundos; // tiempo transcurrido en segundos
    private Nivel nivel;
    private ObserverTiempo observerTiempo;

    public HiloTiempo(Nivel nivel){
        super();
        this.nivel = nivel;
    }

    @Override
    public void run() {
        inicio = System.nanoTime();  // marcar inicio
        double intervaloAccion = 1_000_000_000.0 / ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;

        int ultimoSegundoNotificado = -1;

        while (!destruir) {
            segundos = (System.nanoTime() - inicio) / 1_000_000_000.0;
            int segundoEntero = (int) segundos;
            if(observerTiempo!=null && segundoEntero != ultimoSegundoNotificado){
                observerTiempo.actualizar();
                ultimoSegundoNotificado = segundoEntero;
                nivel.restarCuentaRegresivaCalabaza();
            }

            try {
                long tiempoRestante = obtenerTiempoRestante(proximoIntervaloAccion);
                if (tiempoRestante > 0) {
                    sleep(tiempoRestante);
                }
                proximoIntervaloAccion += intervaloAccion;
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public double getSegundos() {
        return segundos;
    }

    public void setObserverTiempo(ObserverTiempo observerTiempo){
        this.observerTiempo = observerTiempo;
    }
}
