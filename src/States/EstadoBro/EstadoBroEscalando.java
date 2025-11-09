package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;

public class EstadoBroEscalando extends EstadoBro{

    public EstadoBroEscalando(Bro bro) {
        super(bro);
    }

    public void accionar() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("falling_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");
        } bro.getSkin().setTexturas("falling_"+(bro.getDireccion()=='r'? "right" : "left")+".png");

        bro.setVelocidad(bro.getVelocidad().getFirst(), 0);
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) bro.moverAIzquierda();
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) bro.moverADerecha();
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.ARRIBA)) subirEscalera();
        else if (bro.getTeclasPresionadas().contains(ConstantesTeclado.ABAJO)) bajarEscalera();
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)) bro.setEstado(new EstadoBroAtacando(bro));

        bro.aplicarGravedad();
        //lo muevo despues de plantear la "intencion" de moverse
        bro.getPosition().setSecond(bro.getPosition().getSecond()+bro.getVelocidad().getSecond());
        if (bro.getTocandoPiso()) bro.setEstado(new EstadoBroEstatico(bro)); // Esta linea le corta las alas ;(

        bro.getObserver().actualizar();

        if(!bro.getTocandoEscalera()){
            bro.getVelocidad().setSecond(0);
            bro.setEstado(new EstadoBroEstatico(bro));
        }

        bro.getTeclasUnicas().clear();
        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }

    private void subirEscalera(){
        bro.getVelocidad().setSecond(2);
    }

    private void bajarEscalera(){
        if(!bro.getTocandoPiso()){
            bro.getVelocidad().setSecond(-2);
        }
    }

    public void onEnter() {
        
    }

    public void onExit() {
        
    }
}
