package States.EstadoEnemigos.EstadoCalabaza;

import java.util.random.RandomGenerator;

import Entidades.Enemigos.Calabaza;
import Grafica.ConstantesVista;

public class EstadoCalabazaEstatico extends EstadoCalabaza{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*0.6;

    public EstadoCalabazaEstatico(Calabaza calabaza){
        super(calabaza);
    }
    
    @Override
    public void accionar() {
        contadorAcciones++;
        if (contadorAcciones >= INTERVALO_CAMBIO_ESTADO) {
            actualizarEstado();
        }
    }
    
    @Override
    public void actualizarEstado(){
        if(!calabaza.getEstadoInterrumpido()){
            int r = RandomGenerator.getDefault().nextInt(4);
            switch (r){
                case 0 -> {calabaza.setEstado(new EstadoCalabazaCaminando(calabaza));}
                case 1,2,3 -> {calabaza.setEstado(new EstadoCalabazaAtacando(calabaza));}
            }
        }
        else {
            calabaza.setEstado(new EstadoCalabazaAturdido(calabaza));
        }
    }
    
    @Override
    public String getClaveState() {
        return "static";
    }
}
