package Hilos;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

import java.util.ArrayList;
import java.util.Collection;

import Entidades.Entidad;

public class HiloMoviblesColisionantes extends Hilo{
    
    private Nivel nivel;

    public HiloMoviblesColisionantes(Nivel nivel){
        super();
        this.nivel = nivel;
        durmiendo = false;
    }

    @Override
    public void run(){
        double intervaloAccion = 1000000000/ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
        while(!destruir){
            Collection<MovibleColisionante> movibles = new ArrayList<>(nivel.getMovibleColisionantes().values());
            for (MovibleColisionante movibleColisionante : movibles){
                if(!nivel.getEnemigos().containsKey(((Entidad)movibleColisionante).getID()) && movibleColisionante!=nivel.getBro() && !durmiendo){
                    movibleColisionante.accionar();
                    movibleColisionante.aplicarGravedad();
                }
            }
            try {
                long tiempoRestante = obtenerTiempoRestante(proximoIntervaloAccion);
                if(tiempoRestante>0){
                    sleep(tiempoRestante);
                }
                proximoIntervaloAccion += intervaloAccion;
            } catch (InterruptedException ex) {
            }
        }
    }
}
