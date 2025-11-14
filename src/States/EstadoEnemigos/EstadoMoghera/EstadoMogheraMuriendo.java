package States.EstadoEnemigos.EstadoMoghera;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Enemigos.Moghera;
import Grafica.ConstantesVista;

public class EstadoMogheraMuriendo extends EstadoMoghera{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoMogheraMuriendo(Moghera moghera) {
        super(moghera);
        moghera.setPuedeGolpear(false);
        moghera.setNivelDeCongelamiento(0);
    }

    public void accionar() {
        moghera.getSkin().setTexturas("dying_"+(moghera.getDireccion() == 'r' ? "right" : "left")+".gif");

        contadorAcciones++;

        if(contadorAcciones==1){
            moghera.getNivel().cargarSonido("mogheraMuriendo", "src/Assets/audio/audioEstadosMoghera/mogheraMuriendo.wav");
            moghera.getNivel().reproducirSonido("mogheraMuriendo", false);
        }
        
        if (contadorAcciones>=INTERVALO_CAMBIO_ESTADO){
            moghera.eliminarse();
        }
    }

    public void actualizarEstado(){}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){}

    public void visitBro(Bro bro){}

    public void visitEnemigoCongelable(EnemigoCongelable enemigo){}

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}

    public void dormirse(){}
}
