package Hilos;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

import java.util.ArrayList;
import java.util.Collection;

import Entidades.Enemigos.Enemigo;

public class HiloMoviblesColisionantes extends Hilo{
    
    private Nivel nivel;
    private boolean enemigosDurmiendo;

    public HiloMoviblesColisionantes(Nivel nivel){
        super();
        this.nivel = nivel;
        durmiendo = false;
        enemigosDurmiendo = false;
    }

    @Override
    public void run(){
        double intervaloAccion = 1000000000/ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
        while(!destruir){
            if (!durmiendo){
                Collection<MovibleColisionante> movibles;
                synchronized (nivel.getMovibleColisionantes()){
                    movibles = new ArrayList<>(nivel.getMovibleColisionantes().values());
                }
                
                for (MovibleColisionante movibleColisionante : movibles){
                    if(!nivel.getEnemigos().containsKey(movibleColisionante.getID())){
                        movibleColisionante.accionar();
                    } else{
                        movibleColisionante.accionar();
                    }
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

    public synchronized void dormirEnemigos(){
        for (Enemigo enemigo : nivel.getEnemigos().values()){
            enemigo.dormirse();
        }
    }

    public synchronized void despertarEnemigos(){
        enemigosDurmiendo = false;
    }
}
