package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Utilities.Pair;

public class EstadoBroAtacando extends EstadoBro {
    private boolean primero;

    public EstadoBroAtacando(Bro bro) {
        super(bro);
        reproductorDeSonidoBro.cargarSonido("src/Assets/audio/audioEstadosBro/broAtacando.wav");
        primero=true;
    }

    public void accionar() {
        bro.getSkin().setTexturas("attacking_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");

        bro.aplicarGravedad();
        if(primero){
            // reproductorDeSonidoBro.detener();
            // reproductorDeSonidoBro.reproducir();
            bro.getNivel().reproducirSonido("src/Assets/audio/audioEstadosBro/broAtacando.wav");
            primero=false;
        }
        if (bro.getTeclasPresionadas().isEmpty()&&bro.getTocandoPiso()) bro.setEstado(new EstadoBroEstatico(bro));
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA) || 
            bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) bro.setEstado(new EstadoBroCaminando(bro));

        Pair<Integer,Integer> nuevaPosicion = bro.getPosition();
        nuevaPosicion.setSecond(nuevaPosicion.getSecond()+bro.getVelocidad().getSecond());
        bro.setPosition(nuevaPosicion);
        bro.getObserver().actualizar();
        
        if(bro.getVelocidad().getSecond() < 0){
            bro.setEstado(new EstadoBroCayendo(bro));
        }

        bro.setTocandoPiso(false);
        bro.getTeclasUnicas().clear();
        if (bro.getInvulnerable()){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }

    public void onEnter() {
        // TODO: temas animacion y sonido
    }

    public void onExit() {
        // TODO: temas animacion y sonido
    }
}
