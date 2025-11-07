package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;
import Utilities.Pair;

public class EstadoBroCaminando extends EstadoBro{

    public EstadoBroCaminando(Bro bro) {
        super(bro);
    }

    public void accionar() {
        bro.getSkin().setTexturas("walking_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");
        bro.getObserver().actualizar();

        bro.aplicarGravedad();

        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) bro.moverAIzquierda();
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) bro.moverADerecha();
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)) bro.invocar();
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ARRIBA)) bro.saltar();
        if (bro.getTeclasPresionadas().isEmpty()&&bro.getTocandoPiso()) {
            bro.setEstado(new EstadoBroEstatico(bro));
        }

        Pair<Integer,Integer> nuevaPosicion = bro.getPosition();
        nuevaPosicion.setSecond(nuevaPosicion.getSecond()+bro.getVelocidad().getSecond());
        bro.setPosition(nuevaPosicion);
        bro.getObserver().actualizar();
        
        if(bro.getVelocidad().getSecond() < 0){
            bro.setEstado(new EstadoBroCayendo(bro));
        }

        //bro.setTocandoPiso(false);
        bro.getTeclasUnicas().clear();
        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }

        if(bro.getVelocidad().getFirst() == 1){
            bro.resetarVelocidad();
        }
    }

    public void onEnter() {
        
    }

    public void onExit() {
        
    }
}
