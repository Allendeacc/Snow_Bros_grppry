package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;
import Utilities.Pair;

public class EstadoBroEmpujando extends EstadoBro{

    public EstadoBroEmpujando(Bro bro){
        super(bro);
    }

    @Override
    public void accionar() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("pushing_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");//FALTA
        } else bro.getSkin().setTexturas("pushing_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");
        bro.getObserver().actualizar();

        bro.aplicarGravedad();

        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) bro.moverAIzquierda();
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) bro.moverADerecha();
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)) bro.patear();
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ARRIBA)) bro.saltar();
        if (bro.getTocandoPiso() && !bro.getColisionandoEnemigo()) {
            bro.setEstado(new EstadoBroEstatico(bro));
        }

        Pair<Integer,Integer> nuevaPosicion = bro.getPosition();
        nuevaPosicion.setSecond(nuevaPosicion.getSecond()+bro.getVelocidad().getSecond());
        bro.setPosition(nuevaPosicion);
        bro.getObserver().actualizar();
        
        if(bro.getVelocidad().getSecond() < 0 && !bro.getColisionandoEnemigo()){
            bro.setEstado(new EstadoBroCayendo(bro));
        }

        //bro.setTocandoPiso(false);
        bro.getTeclasUnicas().clear();
        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO && !bro.getColisionandoEnemigo()){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }

        if(bro.getVelocidad().getFirst() == 1){
            bro.resetarVelocidad();
        }

        bro.setColisionandoEnemigo(false);
    }

    @Override
    public void onEnter() {

    }

    @Override
    public void onExit() {

    }
}
