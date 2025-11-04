package Hilos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class HiloJugador extends Hilo{
    private Bro bro;

    public HiloJugador(){
        super();
        bro = null;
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
                long tiempoRestante = obtenerTiempoRestante(proximoIntervaloAccion);
                if(tiempoRestante>0){
                    sleep(tiempoRestante);
                }
                proximoIntervaloAccion += intervaloAccion;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        bro.eliminarse();
    }
}
