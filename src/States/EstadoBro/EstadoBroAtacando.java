package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoBroAtacando extends EstadoBro {
    private int contadorAcciones;

    private static final int DURACION_ANIMACION_EN_SEGUNDOS = 1*ConstantesVista.FPS/6;

    public EstadoBroAtacando(Bro bro) {
        super(bro);
        contadorAcciones = 0;
    }

    public void accionar() {
        contadorAcciones++;

        onEnter();

        if(bro.getVelocidad().getSecond() < 0){
            bro.setEstado(new EstadoBroCayendo(bro));
        }

        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }

        onExit();
    }

    public void invocar(){
        switch (bro.getDireccion()){
            case 'r' -> {
                bro.getNivel().getCreadorDeEntidad().createEntity('s', bro.getPosition().getFirst()-bro.getHitBox()[0]/2,bro.getPosition().getSecond()+ConstantesVista.TAMANIO_TILES/2,bro.getDireccion());
            }
            case 'l' -> {
                bro.getNivel().getCreadorDeEntidad().createEntity('s', bro.getPosition().getFirst()-bro.getHitBox()[0]/2,bro.getPosition().getSecond()+ConstantesVista.TAMANIO_TILES/2,bro.getDireccion());
            }
        }
    }

    public void onEnter() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("attacking_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");
        }
        else {
            bro.getSkin().setTexturas("attacking_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");
        }

        if(contadorAcciones==1){
            bro.getNivel().cargarSonido("atacando", "src/Assets/audio/audioEstadosBro/broAtacando.wav");
            bro.getNivel().reproducirSonido("atacando", false);
            invocar();
        }
    }

    public void onExit() {
        if (contadorAcciones>=DURACION_ANIMACION_EN_SEGUNDOS){
            if (bro.getTeclasPresionadas().isEmpty()&&bro.getTocandoPiso()){
                bro.setEstado(new EstadoBroEstatico(bro));
            }

            if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA) || bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) {
                bro.setEstado(new EstadoBroCaminando(bro));
            }
        }
    }
}
