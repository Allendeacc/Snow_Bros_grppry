package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class EstadoBroApareciendo extends EstadoBro{

    private static final int duracionEnFramesDeLaAnimacion = ConstantesVista.FPS*1; // ver bien que multiplicador poner para la correcta duracion de la animacion
    
    private int contadorDeFramesTranscurridos;

    public EstadoBroApareciendo(Bro bro) {
        super(bro);
        contadorDeFramesTranscurridos = 0;
        bro.resetearFramesDeInvulnerabilidad();
        bro.volverAlCheckpoint();
    }

    public void accionar() {
        bro.getSkin().setTexturas("spawning_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");

        // TODO: chequear que funcione
        contadorDeFramesTranscurridos++;
        //probando
        if(contadorDeFramesTranscurridos==1){
            bro.getNivel().cargarSonido("apareciendo", "src/Assets/audio/audioEstadosBro/broApareciendo.wav");
            bro.getNivel().reproducirSonido("apareciendo", false);
            
        }

        if (contadorDeFramesTranscurridos==duracionEnFramesDeLaAnimacion){
            bro.setEstado(new EstadoBroEstatico(bro));
            //bro.setInvulnerable(false);
            bro.getVelocidad().setSecond(0);
        }
        bro.getObserver().actualizar();
    }

    public void onEnter() {
        
    }

    public void onExit() {
        
    }
}
