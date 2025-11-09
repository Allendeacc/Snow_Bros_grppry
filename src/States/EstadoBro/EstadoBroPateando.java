package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Utilities.Pair;

public class EstadoBroPateando extends EstadoBro{

    private int contadorAcciones;
    private static final int DURACION_ANIMACION_EN_SEGUNDOS = 1*ConstantesVista.FPS/20;

    public EstadoBroPateando(Bro bro){
        super(bro);
        contadorAcciones = 0;
        bro.setListoParaPatear(true);
    }

    @Override
    public void accionar() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("kicking_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");//FALTA
        }
        else bro.getSkin().setTexturas("kicking_"+(bro.getDireccion()=='r'? "right" : "left")+".png");

        bro.aplicarGravedad();

        contadorAcciones++;
        if (contadorAcciones>=DURACION_ANIMACION_EN_SEGUNDOS){
            if (bro.getTeclasPresionadas().isEmpty()&&bro.getTocandoPiso() && !bro.estaListoParaPatear()) bro.setEstado(new EstadoBroEstatico(bro));
            if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA) || 
                bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA) && !bro.estaListoParaPatear()) bro.setEstado(new EstadoBroCaminando(bro));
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
        bro.setListoParaPatear(false);
    }

    @Override
    public void onEnter() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'onEnter'");
    }

    @Override
    public void onExit() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'onExit'");
    }
    
}
