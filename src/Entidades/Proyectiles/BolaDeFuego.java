package Entidades.Proyectiles;

import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;

public class BolaDeFuego extends Proyectil  {
    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS; //Simula 1 segundos 

    public BolaDeFuego(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x,y,skin,nivel,direccion);
        contadorAcciones=0;
        skin.setTexturas("static_"+(direccion=='r'?"right":"left")+".png");
    }

    public void accionar(){
        contadorAcciones++;
        if(contadorAcciones<= INTERVALO_CAMBIO_ESTADO){
            moverse();
        }
        else{
            eliminarse();
        }
    }

    public void aplicarGravedad() {}

    public void eliminarse(){
        nivel.eliminarEntidad(this);
        nivel.eliminarMovibleColisionante(this);
        observer.eliminarse();
    }
}

