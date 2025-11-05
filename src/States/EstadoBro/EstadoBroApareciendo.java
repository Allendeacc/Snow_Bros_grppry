package States.EstadoBro;

import java.util.Set;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class EstadoBroApareciendo extends EstadoBro{

    private static final int duracionEnFramesDeLaAnimacion = ConstantesVista.FPS*1; // ver bien que multiplicador poner para la correcta duracion de la animacion
    
    private int contadorDeFramesTranscurridos;

    public EstadoBroApareciendo(Bro bro) {
        super(bro);
        contadorDeFramesTranscurridos = 0;
        reproductorDeSonidoBro.detener();
        reproductorDeSonidoBro.cargarSonido("src/Assets/audio/audioEstadosBro/broApareciendo.wav");
    }

    public void accionar() {
        bro.getSkin().setTexturas("spawning_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");

        // TODO: chequear que funcione
        contadorDeFramesTranscurridos++;
        //probando
        if(contadorDeFramesTranscurridos==1){
            reproductorDeSonidoBro.reproducir();
        }
        bro.volverAlCheckpoint();
        if (contadorDeFramesTranscurridos==duracionEnFramesDeLaAnimacion){
            bro.setEstado(new EstadoBroEstatico(bro));
            bro.setInvulnerable(false);
        }
        bro.getObserver().actualizar();
    }

    public void onEnter() {
        
    }

    public void onExit() {
        
    }
}
