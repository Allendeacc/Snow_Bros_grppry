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

        // Logica de spawneo de oleadas
        switch (numeroRandom) {
            case 0 -> {
                nivelActual.getCreadorDeEntidad().createEntity('d', ConstantesVista.TAMANIO_TILES * 4, ConstantesVista.TAMANIO_TILES * 10, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('a', ConstantesVista.TAMANIO_TILES * 8, ConstantesVista.TAMANIO_TILES * 9, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('r', ConstantesVista.TAMANIO_TILES * 12, ConstantesVista.TAMANIO_TILES * 10, 'l');
            }
    
            case 1 -> {
                nivelActual.getCreadorDeEntidad().createEntity('r', ConstantesVista.TAMANIO_TILES * 3, ConstantesVista.TAMANIO_TILES * 8, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('d', ConstantesVista.TAMANIO_TILES * 7, ConstantesVista.TAMANIO_TILES * 8, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('a', ConstantesVista.TAMANIO_TILES * 10, ConstantesVista.TAMANIO_TILES * 8, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('r', ConstantesVista.TAMANIO_TILES * 13, ConstantesVista.TAMANIO_TILES * 8, 'l');
            }
    
            case 2 -> {
                nivelActual.getCreadorDeEntidad().createEntity('a', ConstantesVista.TAMANIO_TILES * 5, ConstantesVista.TAMANIO_TILES * 4, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('d', ConstantesVista.TAMANIO_TILES * 8, ConstantesVista.TAMANIO_TILES * 5, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('r', ConstantesVista.TAMANIO_TILES * 11, ConstantesVista.TAMANIO_TILES * 4, 'l');
            }
    
            case 3 -> {
                nivelActual.getCreadorDeEntidad().createEntity('r', ConstantesVista.TAMANIO_TILES * 2, ConstantesVista.TAMANIO_TILES * 9, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('a', ConstantesVista.TAMANIO_TILES * 5, ConstantesVista.TAMANIO_TILES * 11, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('d', ConstantesVista.TAMANIO_TILES * 8, ConstantesVista.TAMANIO_TILES * 9, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('a', ConstantesVista.TAMANIO_TILES * 11, ConstantesVista.TAMANIO_TILES * 11, 'l');
                nivelActual.getCreadorDeEntidad().createEntity('r', ConstantesVista.TAMANIO_TILES * 14, ConstantesVista.TAMANIO_TILES * 9, 'l');
            }
        }
    }

    public void actualizarModoDeJuegoPuntaje(){
        if(!nivelActual.quedanPisos() || juego.getJugadorActual().getPuntaje() >= ConstantesJuego.PUNTAJE_A_CONSEGUIR_SUPERVIVENCIA){
            seGano();
        }
    }

    public void actualizarModoDeJuegoVida(){
        if(juego.getJugadorActual().getVidas() <= 0){
            sePerdio();
        }
    }

    public void actualizarModoDeJuegoPorPisos(){}

    public void actualizarModoDeJuegoPorTiempo(){}
    
    @Override
    public void ejecutarEvento(){
        int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
        
        if(numeroRandom == 0){ 
            nivelActual.getCreadorDeEntidad().createEntity('m', ConstantesVista.PANEL_ANCHO/2-ConstantesVista.TAMANIO_TILES, ConstantesVista.PANEL_ALTO/2, 'l');
        }
        else if (numeroRandom  == 1 ){
            nivelActual.getCreadorDeEntidad().createEntity('k', ConstantesVista.PANEL_ANCHO/2-ConstantesVista.TAMANIO_TILES*2, ConstantesVista.PANEL_ALTO/2, 'l');
        }

        nivelActual.resetearCuentaRegresivaEvento();
        nivelActual.setEventoPresente(false);
    }

    @Override
    public int getCuentaRegresivaEvento(){
        return ConstantesJuego.TIEMPO_HASTA_JEFE_MODO_SUPERVIVENCIA;
    }
}
