package Hilos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class HiloJugador extends Thread{

    private Bro bro;
    private boolean destruir;

    public HiloJugador(){
        bro = null;
        destruir = false;
    }

    public void setBro(Bro bro){
        this.bro = bro; 
    }

    public void run(){
        double intervaloAccion = 1000000000/ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
        while(!destruir){
            try {
                bro.accionar();
                sleep(obtenerTiempoRestante(proximoIntervaloAccion));
                proximoIntervaloAccion += intervaloAccion;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        bro.eliminarse();
    }

    private long obtenerTiempoRestante(double proximoIntervaloAccion){
        double tiempoRestante = proximoIntervaloAccion - System.nanoTime();
        tiempoRestante/=1000000;

        if(tiempoRestante < 0){
            tiempoRestante = 0;
        }

        return (long) tiempoRestante;
    }

    public void destruir(){
        destruir = true;
    }
}
