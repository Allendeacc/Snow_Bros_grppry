package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Nivel.ConstanteEntidades;

public class EstadoDemonioCongelado extends EstadosDemonio{ 
    
    private static double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    
    public EstadoDemonioCongelado(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        contadorAcciones++;
        if(demonio.getVelocidad().getFirst() == 0 && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            demonio.descongelarse();
            actualizarEstado();
        }
        else if (demonio.getVelocidad().getFirst() == ConstanteEntidades.VELOCIDAD_BOLA_NIEVE_X){
            // Aplico logica de movimiento si es que tiene velocidad seteada
            switch(demonio.getDireccion()){
                case 'l' -> {demonio.getPosition().setFirst(demonio.getPosition().getFirst() - demonio.getVelocidad().getFirst());}
                case 'r' -> {demonio.getPosition().setFirst(demonio.getPosition().getFirst() + demonio.getVelocidad().getFirst());}
            }
        }
    }

    public void actualizarEstado() {
        if(demonio.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
        }
    }

    public String getClaveState() {
        return "frozen";
    }
}
