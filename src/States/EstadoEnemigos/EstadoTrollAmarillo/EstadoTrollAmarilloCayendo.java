package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Enemigos.TrollAmarillo;
import Juego.ConstantesJuego;
import States.EstadoBolaDeNieve.EstadoBolaDeNieveMuriendo;

public class EstadoTrollAmarilloCayendo extends EstadoTrollAmarillo{

    public EstadoTrollAmarilloCayendo(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        contadorAcciones = 0;
    }

    public void accionar() {
        trollAmarillo.getSkin().setTexturas("falling_"+(trollAmarillo.getDireccion() == 'r' ? "right" : "left")+".png");
        if (trollAmarillo.isBajando() == true && contadorAcciones<10){
            contadorAcciones++;
        } else{
            trollAmarillo.setBajando(false);
        }
        if (trollAmarillo.isTocandoPiso() && !trollAmarillo.isBajando()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        trollAmarillo.getSkin().setTexturas("static_"+(trollAmarillo.getDireccion() == 'r'? "right" : "left")+".png");
        if(!trollAmarillo.getEstadoInterrumpido()){
            trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
        }
        else {
            trollAmarillo.setEstado(new EstadoTrollAmarilloCongelado(trollAmarillo));
        }
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        if (trollAmarillo.isPuedeGolpear() && trollAmarillo.getNivelDeCongelamiento()!=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && !bolaDeNieve.isEstadoInterrumpido()){
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
            if (trollAmarillo.getNivelDeCongelamiento()<=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX) {      
                if(trollAmarillo.getNivelDeCongelamiento()==0){
                    trollAmarillo.setEstado(new EstadoTrollAmarilloSemiCongelado(trollAmarillo));
                    trollAmarillo.setEstadoInterrumpido(true);
                }
                int nuevoNivel = trollAmarillo.getNivelDeCongelamiento() + bolaDeNieve.getDanio();
                trollAmarillo.setNivelDeCongelamiento(
                    nuevoNivel < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX 
                        ? nuevoNivel 
                        : ConstantesJuego.NIVEL_CONGELAMIENTO_MAX
                );
                if (trollAmarillo.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                    trollAmarillo.setEstado(new EstadoTrollAmarilloCongelado(trollAmarillo));
                    trollAmarillo.setEstadoInterrumpido(true);
                }
            }
            trollAmarillo.getObserver().actualizar();
            trollAmarillo.setBajando(false);
        }
    }
}
