package States.EstadoEnemigos.EstadoMoghera;

import java.util.random.RandomGenerator;

import Entidades.Enemigos.Moghera;
import Grafica.ConstantesVista;

public class EstadoMogheraEstatico extends EstadoMoghera{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoMogheraEstatico(Moghera moghera) {
        super(moghera);
    }

    public void accionar() {
        moghera.getSkin().setTexturas("static_"+(moghera.getDireccion() == 'r' ? "right" : "left")+".png");
        contadorAcciones++;
        if (contadorAcciones>=INTERVALO_CAMBIO_ESTADO || moghera.getEstadoInterrumpido()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        if(!moghera.getEstadoInterrumpido()){
            int r = RandomGenerator.getDefault().nextInt(5);
            if (moghera.getNivel().puedeSaltar(moghera) && moghera.getNivel().puedeBajar(moghera)){
                switch (r){
                    case 0 -> {moghera.setEstado(new EstadoMogheraCaminando(moghera));}
                    case 1,2 -> {moghera.setEstado(new EstadoMogheraAtacando(moghera));}
                    case 3 -> {moghera.setEstado(new EstadoMogheraSaltando(moghera));}
                    case 4 -> {moghera.setEstado(new EstadoMogheraCayendo(moghera)); moghera.setBajando(true);}
                }
            } else if (moghera.getNivel().puedeSaltar(moghera)){
                switch (r%4){
                    case 0 -> {moghera.setEstado(new EstadoMogheraCaminando(moghera));}
                    case 1,2 -> {moghera.setEstado(new EstadoMogheraAtacando(moghera));}
                    case 3 -> {moghera.setEstado(new EstadoMogheraSaltando(moghera));}
                }
            } else if (moghera.getNivel().puedeBajar(moghera)){
                switch (r%4){
                    case 0 -> {moghera.setEstado(new EstadoMogheraCaminando(moghera));}
                    case 1,2 -> {moghera.setEstado(new EstadoMogheraAtacando(moghera));}
                    case 3 -> {moghera.setEstado(new EstadoMogheraCayendo(moghera)); moghera.setBajando(true);}
                }
            } else {
                switch (r%3){
                    case 0 -> {moghera.setEstado(new EstadoMogheraCaminando(moghera));}
                    case 1,2 -> {moghera.setEstado(new EstadoMogheraAtacando(moghera));}
                }
            }
        } else moghera.setEstado(new EstadoMogheraMuriendo(moghera));
    }
}
