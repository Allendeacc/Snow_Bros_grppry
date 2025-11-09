package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;
import Utilities.Pair;

public class EstadoBroCayendo extends EstadoBro{

    public EstadoBroCayendo(Bro bro) {
        super(bro);
    }

    public void accionar() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("falling_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");
        } else bro.getSkin().setTexturas("falling_"+(bro.getDireccion()=='r'? "right" : "left")+".png");
        

        bro.aplicarGravedad();

        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) bro.moverAIzquierda();
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) bro.moverADerecha();
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)) bro.setEstado(new EstadoBroAtacando(bro));
        if (bro.getTocandoPiso()) bro.setEstado(new EstadoBroEstatico(bro)); // Esta linea le corta las alas ;(

        Pair<Integer,Integer> nuevaPosicion = bro.getPosition();
        nuevaPosicion.setSecond(nuevaPosicion.getSecond()+bro.getVelocidad().getSecond());
        bro.setPosition(nuevaPosicion);
        bro.getObserver().actualizar();

        // bro.setTocandoPiso(false);
        bro.getTeclasUnicas().clear();
        if (bro.getTocandoEscalera()){
            bro.setEstado(new EstadoBroEscalando(bro));
        }
        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }

    public void onEnter() {
        
    }

    public void onExit() {
        
    }
}
