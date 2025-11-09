package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;
import Utilities.Pair;

public class EstadoBroSaltando extends EstadoBro{
    // TODO: implementar haciendo que se quede en este modo hasta que pasen tantos frames como requiere la animacion
    private boolean primero;
    public EstadoBroSaltando(Bro bro) {
        super(bro);
        primero=true;
    }

    public void accionar() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("jumping_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");
        } else bro.getSkin().setTexturas("jumping_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");

        bro.aplicarGravedad();

        if (bro.getVelocidad().getSecond()<0) {
            bro.setEstado(new EstadoBroCayendo(bro));
        }
        if (bro.getTocandoPiso()) { 
            bro.setEstado(new EstadoBroEstatico(bro));
        }
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) {
            bro.moverAIzquierda();
        }
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) {
            bro.moverADerecha();
        }
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)) {
            bro.setEstado(new EstadoBroAtacando(bro));
        }

        if(primero){
            bro.getNivel().cargarSonido("saltando", "src/Assets/audio/audioEstadosBro/broSaltando.wav");
            bro.getNivel().reproducirSonido("saltando", false);
            primero=false;
        }
        
        Pair<Integer,Integer> nuevaPosicion = bro.getPosition();
        nuevaPosicion.setSecond(nuevaPosicion.getSecond()+bro.getVelocidad().getSecond());
        bro.setPosition(nuevaPosicion);
        bro.getObserver().actualizar();
        
        if(bro.getVelocidad().getSecond() < 0){
            bro.setEstado(new EstadoBroCayendo(bro));
        }

        bro.setTocandoPiso(false);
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
