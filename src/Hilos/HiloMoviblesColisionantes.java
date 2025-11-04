package Hilos;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

import java.util.ArrayList;
import java.util.Collection;

import Entidades.Entidad;

public class HiloMoviblesColisionantes extends Thread{
    
    private Nivel nivel;
    private boolean durmiendo;
    private boolean destruir;

    public HiloMoviblesColisionantes(Nivel nivel){
        super();
        this.nivel = nivel;
        durmiendo = false;
    }

    @Override
    public void run(){
        while(!destruir){
            Collection<MovibleColisionante> movibles = new ArrayList<>(nivel.getMovibleColisionantes().values());
            for (MovibleColisionante movibleColisionante : movibles){
                if(!nivel.getEnemigos().containsKey(((Entidad)movibleColisionante).getID()) && movibleColisionante!=nivel.getBro() && !durmiendo){
                    movibleColisionante.accionar();
                    movibleColisionante.aplicarGravedad();
                }
            }
            double intervaloAccion = 1000000000/ConstantesVista.FPS;
            double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
            try {
                sleep(obtenerTiempoRestante(proximoIntervaloAccion));
                proximoIntervaloAccion += intervaloAccion;
            } catch (InterruptedException ex) {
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
    
    public void pausar(){
        durmiendo = true;
    }

    public void reanudar(){ 
        durmiendo = false;
    }

    public void destruir(){
        destruir = true;
    }
}
