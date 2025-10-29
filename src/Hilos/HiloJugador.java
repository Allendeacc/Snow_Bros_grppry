package Hilos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;
import java.util.HashSet;
import java.util.Set;

public class HiloJugador extends Thread{
    private Bro bro;
    // private Set<Character> teclasPresionadas; MIGRADO A BRO
    // private Set<Character> teclasUnicas;

    public HiloJugador(){
        bro = null;
    }

    public void setBro(Bro bro){
        this.bro = bro;
        // teclasPresionadas = new HashSet<>();
        // teclasUnicas = new HashSet<>();
    }

    public void run(){
        double intervaloAccion = 1000000000/ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
        while(true){
            try {
                //bro.aplicarGravedad();
                //bro.moverse(teclasPresionadas,teclasUnicas);
                bro.accionar();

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
/* MIGRADO A BRO

    public void addATeclas(Character c){
        if(!teclasPresionadas.contains(c)){
            teclasUnicas.add(c);
        }
        teclasPresionadas.add(c);
    }

    public void removeATeclas(Character c){
        teclasPresionadas.remove(c);
        teclasUnicas.remove(c);
    }
        */
}
