package Entidades.PowerUps;

import Entidades.Entidad;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Hilos.HiloEfectosPowerUps;
import Juego.Nivel.Nivel;

public abstract class PowerUp extends Entidad {  

    protected HiloEfectosPowerUps hiloEfectosPowerUps;
    protected final int puntajeObtenido = 300;
    protected final int tiempoEnPantalla = ConstantesVista.FPS * 10;
    protected int tiempoRestanteEnPantalla;   

    public PowerUp(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        tiempoRestanteEnPantalla = tiempoEnPantalla;        
    }

    public int getPuntaje(){
        return puntajeObtenido;
    }

    public void decrementarTiempo(){
        tiempoRestanteEnPantalla--;
        if (tiempoRestanteEnPantalla == 0){
            hiloEfectosPowerUps.eliminarPowerUp(this);
        }
    }

    public void agregarHiloEfectosPowerUps(HiloEfectosPowerUps hiloEfectosPowerUps){
        this.hiloEfectosPowerUps = hiloEfectosPowerUps;
    }

    public abstract void aplicarEfecto();
    
}
