package Hilos;

import Grafica.ConstantesVista;

public class HiloTiempo extends Hilo{
    private long inicio;     // tiempo en nanosegundos al arrancar
    private double segundos; // tiempo transcurrido en segundos

    public HiloTiempo(){
        super();
    }

    @Override
    public void run() {
        inicio = System.nanoTime();  // marcar inicio
        double intervaloAccion = 1_000_000_000.0 / ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;

        while (!destruir) {
            segundos = (System.nanoTime() - inicio) / 1_000_000_000.0;
            System.out.println("Tiempo transcurrido: " + segundos);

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
}
