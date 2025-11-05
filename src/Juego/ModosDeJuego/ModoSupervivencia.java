package Juego.ModosDeJuego;

import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Juego;
import Observers.ObserverPuntaje;
import java.util.random.RandomGenerator;

public class ModoSupervivencia extends ModoDeJuego{

    public ModoSupervivencia(Juego juego) {
        super(juego, 1);
        juego.getJugadorActual().setObserverPuntaje(new ObserverPuntaje(this));
        rutaNiveles = "supervivencia/";
    }
    
    @Override
    public void noQuedanEnemigosVivos() {
        int numeroRandom = RandomGenerator.getDefault().nextInt(4); 
        
        switch (numeroRandom) {
            case 0 -> {
                nivelActual.getCreadorDeEntidad().createEntity('a', ConstantesVista.TAMANIO_TILES*4, ConstantesVista.TAMANIO_TILES*4, direccion)
            }
            case 1 -> {
            
            }
            case 2 -> {
            
            }
            case 3 -> {
            
            }
        }
    }
    
    @Override
    public void actualizarModoDeJuego(char tipoNotificacion){
        if(tipoNotificacion!='v' && tipoNotificacion!='p') return;
        
        if(juego.getJugadorActual().getVidas()<=0){
            sePerdio();
        } else if(!nivelActual.quedanPisos() || juego.getJugadorActual().getPuntaje()>=ConstantesJuego.PUNTAJE_A_CONSEGUIR_SUPERVIVENCIA){
            seGano();
        }
    }
    
    @Override
    public void ejecutarEvento(){
        int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
        if(numeroRandom == 0){ 
            nivelActual.getCreadorDeEntidad().createEntity('m', ConstantesVista.PANEL_ANCHO/2-ConstantesVista.TAMANIO_TILES, ConstantesVista.PANEL_ALTO/2, 'l');
        }
        else if (numeroRandom  == 1 ){
            nivelActual.getCreadorDeEntidad().createEntity('k', ConstantesVista.PANEL_ANCHO/2-ConstantesVista.TAMANIO_TILES*2, ConstantesVista.PANEL_ALTO/2, 'l');
        }
    }

    @Override
    public int getCuentaRegresivaEvento(){
        return ConstantesJuego.TIEMPO_HASTA_JEFE_MODO_SUPERVIVENCIA;
    }
}
