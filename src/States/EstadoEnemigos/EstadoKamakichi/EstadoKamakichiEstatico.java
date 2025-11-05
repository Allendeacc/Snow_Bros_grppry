package States.EstadoEnemigos.EstadoKamakichi;

import java.util.random.RandomGenerator;

import Entidades.Enemigos.Kamakichi;
import Grafica.ConstantesVista;

public class EstadoKamakichiEstatico extends EstadoKamakichi{
    
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoKamakichiEstatico(Kamakichi kamakichi){
        super(kamakichi);
    }

    public void accionar() {
        contadorAcciones++;
        if (contadorAcciones>=INTERVALO_CAMBIO_ESTADO || kamakichi.getEstadoInterrumpido()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        if(!kamakichi.getEstadoInterrumpido()){
            int r = RandomGenerator.getDefault().nextInt(2);
            switch (r){
                case 0 -> {kamakichi.setEstado(new EstadoKamakichiCaminando(kamakichi));}
                case 1 -> {kamakichi.setEstado(new EstadoKamakichiAtacando(kamakichi));}
            }
        } else {
            kamakichi.setEstado(new EstadoKamakichiMuriendo(kamakichi));
        }
    }
        
    public String getClaveState() {
        return "static";
    }
}
