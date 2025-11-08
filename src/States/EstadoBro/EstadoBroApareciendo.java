package States.EstadoBro;

import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Obstaculos.Trampa;
import Entidades.Proyectiles.Proyectil;
import Grafica.ConstantesVista;

public class EstadoBroApareciendo extends EstadoBro{

    private static final int duracionEnFramesDeLaAnimacion = ConstantesVista.FPS*1;
    
    private int contadorDeFramesTranscurridos;

    public EstadoBroApareciendo(Bro bro) {
        super(bro);
        contadorDeFramesTranscurridos = 0;
        bro.resetearFramesDeInvulnerabilidad();
        bro.volverAlCheckpoint();
    }

    public void accionar() {
        bro.getSkin().setTexturas("spawning_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");

        contadorDeFramesTranscurridos++;
        if(contadorDeFramesTranscurridos==1){
            bro.getNivel().cargarSonido("apareciendo", "src/Assets/audio/audioEstadosBro/broApareciendo.wav");
            bro.getNivel().reproducirSonido("apareciendo", false);
            
        }

        if (contadorDeFramesTranscurridos==duracionEnFramesDeLaAnimacion){
            bro.setEstado(new EstadoBroEstatico(bro));
            bro.getVelocidad().setSecond(0);
        }
        bro.getObserver().actualizar();
    }

    public void onEnter() {
        
    }

    public void onExit() {
        
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){}

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}

    @Override
    public void visitTrampa(Trampa trampa){}

    @Override
    public void visitProyectil(Proyectil proyectil){}
}
