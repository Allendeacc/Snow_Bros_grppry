package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Utilities.Pair;

public class EstadoBroSaltando extends EstadoBro{
    // TODO: implementar haciendo que se quede en este modo hasta que pasen tantos frames como requiere la animacion
    private boolean primero;
    public EstadoBroSaltando(Bro bro) {
        super(bro);
        //reproductorDeSonidoBro.cargarSonido("src/Assets/audio/audioEstadosBro/broSaltando.wav");
        primero=true;
    }

    public void accionar() {
        bro.getSkin().setTexturas("jumping_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");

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
            bro.invocar();
        }

        if(primero){
            //reproductorDeSonidoBro.reproducir();
            bro.getNivel().reproducirSonido("src/Assets/audio/audioEstadosBro/broSaltando.wav");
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
        if (bro.getInvulnerable()){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }

    public void onEnter() {

    }

    public void onExit() {

    }
}
