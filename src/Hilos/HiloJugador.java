package Hilos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class HiloJugador extends Thread{

    private Bro bro;

    public HiloJugador(){
        bro = null;
    }

    public void setBro(Bro bro){
        this.bro = bro; 
    }

    public void run(){
        double intervaloAccion = 1000000000/ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
        while(true){
            try {
                bro.accionar();
                //bro.getObserver().actualizar();
                sleep(obtenerTiempoRestante(proximoIntervaloAccion));
                proximoIntervaloAccion += intervaloAccion;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private long obtenerTiempoRestante(double proximoIntervaloAccion){
        double tiempoRestante = proximoIntervaloAccion - System.nanoTime();
        tiempoRestante/=1000000;

        if(tiempoRestante < 0){
            tiempoRestante = 0;
        }

        return (long) tiempoRestante;
    }
}
