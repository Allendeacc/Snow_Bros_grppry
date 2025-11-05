package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;
import Grafica.ConstantesVista;

public class EstadoCalabazaAtacando extends EstadoCalabaza{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2.4;

    public EstadoCalabazaAtacando(Calabaza calabaza){
        super(calabaza);
    }
    
    @Override
    public void accionar() {
        contadorAcciones++;
        if (contadorAcciones == 1) {
            calabaza.getNivel().reproducirSonido("src/Assets/audio/audioEstadosCalabaza/calabazaAtacando.wav");
   
        }
        else{
            if(contadorAcciones>= INTERVALO_CAMBIO_ESTADO){ 
                switch (calabaza.getDireccion()){
                case 'r' -> {
                    calabaza.getNivel().getCreadorDeEntidad().createEntity('f', calabaza.getPosition().getFirst()+ConstantesVista.TAMANIO_TILES/2,calabaza.getPosition().getSecond()+ConstantesVista.TAMANIO_TILES/2,calabaza.getDireccion());
                }
                case 'l' -> {
                    calabaza.getNivel().getCreadorDeEntidad().createEntity('f', calabaza.getPosition().getFirst()-ConstantesVista.TAMANIO_TILES/2,calabaza.getPosition().getSecond()+ConstantesVista.TAMANIO_TILES/2,calabaza.getDireccion());
                }
            }
                actualizarEstado();
            }
        }
    }
    
    @Override
    public void actualizarEstado(){
        if(!calabaza.getEstadoInterrumpido()){
            calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
        }
        else {
            calabaza.setEstado(new EstadoCalabazaAturdido(calabaza));
        }
    }
    
    @Override
    public String getClaveState() {
        return "attacking";
    }
}
