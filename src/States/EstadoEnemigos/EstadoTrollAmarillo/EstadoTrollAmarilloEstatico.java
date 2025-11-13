package States.EstadoEnemigos.EstadoTrollAmarillo;

import java.util.random.RandomGenerator;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;

public class EstadoTrollAmarilloEstatico extends EstadoTrollAmarillo{

    private static double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*0.4;

    public EstadoTrollAmarilloEstatico(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }
    
    @Override
    public void accionar() {
        trollAmarillo.getSkin().setTexturas("static_"+(trollAmarillo.getDireccion() == 'r' ? "right" : "left")+".png");

        contadorAcciones++;
        
        if (contadorAcciones >= INTERVALO_CAMBIO_ESTADO) {
            actualizarEstado();
        }
    }

    @Override
    public void actualizarEstado() {
        if(!trollAmarillo.getEstadoInterrumpido()){
            int r = RandomGenerator.getDefault().nextInt(4);
            if (trollAmarillo.getNivel().puedeSaltar(trollAmarillo) && trollAmarillo.getNivel().puedeBajar(trollAmarillo)){
                switch (r){
                    case 0,1 -> {trollAmarillo.setEstado(new EstadoTrollAmarilloCaminando(trollAmarillo));}
                    case 2 -> {trollAmarillo.setEstado(new EstadoTrollAmarilloSaltando(trollAmarillo));}
                    case 3 -> {trollAmarillo.setEstado(new EstadoTrollAmarilloCayendo(trollAmarillo)); trollAmarillo.setBajando(true);}
                }
            } else if (trollAmarillo.getNivel().puedeSaltar(trollAmarillo)){
                switch (r % 3){
                    case 0,1 -> {trollAmarillo.setEstado(new EstadoTrollAmarilloCaminando(trollAmarillo));}
                    case 2 -> {trollAmarillo.setEstado(new EstadoTrollAmarilloSaltando(trollAmarillo));}
                }
            } else if (trollAmarillo.getNivel().puedeBajar(trollAmarillo)){
                switch (r % 3){
                    case 0,1 -> {trollAmarillo.setEstado(new EstadoTrollAmarilloCaminando(trollAmarillo));}
                    case 2 -> {trollAmarillo.setEstado(new EstadoTrollAmarilloCayendo(trollAmarillo)); trollAmarillo.setBajando(true);}
                }
            } else{
                trollAmarillo.setEstado(new EstadoTrollAmarilloCaminando(trollAmarillo));
            }    
        }
        else {
            trollAmarillo.setEstado(new EstadoTrollAmarilloSemiCongelado(trollAmarillo));
        }
    }
}