package Entidades.Proyectiles;

import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;

public class Llamarada extends Proyectil {
    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2; //Simula 2 segundos 

    public Llamarada(int x, int y, Skin skin, Nivel nivel, char direccion) {
        super(x, y, skin, nivel, direccion);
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
