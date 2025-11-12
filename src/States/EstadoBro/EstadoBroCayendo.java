package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;

public class EstadoBroCayendo extends EstadoBro{

    public EstadoBroCayendo(Bro bro) {
        super(bro);
    }

    public void accionar() {
        refrescarImagen();
        moverse();
        actualizarEstado();
    }

    public void refrescarImagen() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("falling_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");
        } 
        else{
            bro.getSkin().setTexturas("falling_"+(bro.getDireccion()=='r'? "right" : "left")+".png");
        } 
    }

    public void moverse(){
        if(bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) {
            moverADerecha();
        }
        else if(bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)){
            moverAIzquierda();
        }
        
        bro.getPosition().setSecond(bro.getPosition().getSecond()+bro.getVelocidad().getSecond());
    }

    public void moverAIzquierda(){
        bro.getPosition().setFirst(bro.getPosition().getFirst() - bro.getVelocidad().getFirst());
        bro.setDireccion(ConstantesTeclado.IZQUIERDA);
    }

    public void moverADerecha(){
        bro.getPosition().setFirst(bro.getPosition().getFirst() + bro.getVelocidad().getFirst());
        bro.setDireccion(ConstantesTeclado.DERECHA);
    }

    public void actualizarEstado(){
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)) {
            bro.setEstado(new EstadoBroAtacando(bro));
        }

        if (bro.isTocandoPiso()){
            bro.setEstado(new EstadoBroEstatico(bro)); 
        }

        if (bro.getTocandoEscalera()){
            bro.setEstado(new EstadoBroEscalando(bro));
        }

        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }
}
