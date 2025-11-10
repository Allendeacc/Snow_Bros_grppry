package States.EstadoBro;

import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Obstaculos.Trampa;
import Entidades.Proyectiles.Proyectil;
import Grafica.ConstantesVista;

public class EstadoBroApareciendo extends EstadoBro{

    private static final int DURACION_EN_FRAMES_DE_LA_ANIMACION = ConstantesVista.FPS*1;
    
    private int contadorDeFramesTranscurridos;

    public EstadoBroApareciendo(Bro bro) {
        super(bro);
        contadorDeFramesTranscurridos = 0;
        onEnter();
    }

    public void accionar() {
        contadorDeFramesTranscurridos++;
        actualizarEstado();
    }

    public void onEnter() {
        // Texturaas
        bro.getSkin().setTexturas("spawning_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");
        // Sonido
        bro.getNivel().cargarSonido("apareciendo", "src/Assets/audio/audioEstadosBro/broApareciendo.wav");
        bro.getNivel().reproducirSonido("apareciendo", false);
        // Accion del estado
        bro.resetearFramesDeInvulnerabilidad();
        bro.volverAlCheckpoint();
    }

    public void actualizarEstado(){
        if (contadorDeFramesTranscurridos==DURACION_EN_FRAMES_DE_LA_ANIMACION){
            bro.setEstado(new EstadoBroEstatico(bro));
            bro.getVelocidad().setSecond(0);
        }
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
