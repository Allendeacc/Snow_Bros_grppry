package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Utilities.Pair;

public class EstadoBroAtacando extends EstadoBro {
    private boolean primero;
    private int contadorAcciones;

    private static final int DURACION_ANIMACION_EN_SEGUNDOS = 1*ConstantesVista.FPS/6;

    public EstadoBroAtacando(Bro bro) {
        super(bro);
        primero = true;
        contadorAcciones = 0;
    }

    public void accionar() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("attacking_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");
        }
        else bro.getSkin().setTexturas("attacking_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");

        bro.aplicarGravedad();
        if(primero){
            bro.getNivel().cargarSonido("atacando", "src/Assets/audio/audioEstadosBro/broAtacando.wav");
            bro.getNivel().reproducirSonido("atacando", false);
            primero=false;
        }

        contadorAcciones++;
        if (contadorAcciones>=DURACION_ANIMACION_EN_SEGUNDOS){
            if (bro.getTeclasPresionadas().isEmpty()&&bro.getTocandoPiso()) bro.setEstado(new EstadoBroEstatico(bro));
            if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA) || 
                bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) bro.setEstado(new EstadoBroCaminando(bro));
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
        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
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
