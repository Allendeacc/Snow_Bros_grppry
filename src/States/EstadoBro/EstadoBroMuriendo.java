package States.EstadoBro;

import java.util.Set;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class EstadoBroMuriendo extends EstadoBro{

    private static final int duracionEnFramesDeLaAnimacion = ConstantesVista.FPS*1; // ver bien que multiplicador poner para la correcta duracion de la animacion
    
    private int contadorDeFramesTranscurridos;

    public EstadoBroMuriendo(Bro bro) {
        super(bro);
        contadorDeFramesTranscurridos = 0;
        reproductorDeSonidoBro.cargarSonido("src/Assets/audio/audioEstadosBro/broMuriendo.wav");
    }

    public void accionar() {
        bro.getSkin().setTexturas("dying_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");
        //TODO: chequear si funciona 
        contadorDeFramesTranscurridos++;
        if(contadorDeFramesTranscurridos==1){
            reproductorDeSonidoBro.detener();
            System.out.println("hola");//no llega nunca ta raro creo q cambia de estado muy rapido
            reproductorDeSonidoBro.reproducir();
        }
        if (contadorDeFramesTranscurridos==duracionEnFramesDeLaAnimacion){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
        bro.getObserver().actualizar();
    }

    public void onEnter() {

    }


    public void onExit() {
        
    }
}
