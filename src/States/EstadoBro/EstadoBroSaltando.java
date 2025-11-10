package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;

public class EstadoBroSaltando extends EstadoBro{

    public EstadoBroSaltando(Bro bro) {
        super(bro);
        onEnter();
    }

    public void accionar() {
        refrescarImagen();
        moverse();
        actualizarEstado();
    }


    public void onEnter() {
        // Sonido
        bro.getNivel().cargarSonido("saltando", "src/Assets/audio/audioEstadosBro/broSaltando.wav");
        bro.getNivel().reproducirSonido("saltando", false);
        // Accion del estado
        saltar();
    }

    private void refrescarImagen(){
         if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("jumping_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");
        } 
        else{ 
            bro.getSkin().setTexturas("jumping_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");
        }
    }
    
    public void saltar(){
        if(bro.getTocandoPiso()){
            bro.getVelocidad().setSecond(ConstantesJuego.ALTURA_SALTO);
            bro.setTocandoPiso(false);
        }
    }

    public void actualizarEstado(){
        if (bro.getTocandoPiso()) {
            bro.setEstado(new EstadoBroEstatico(bro));
        }

        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)) {
            bro.setEstado(new EstadoBroAtacando(bro));
        }
        
        if(bro.getVelocidad().getSecond() < 0){
            bro.setEstado(new EstadoBroCayendo(bro));
        }

        if (bro.getTocandoEscalera()){
            bro.setEstado(new EstadoBroEscalando(bro));
        }
        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }

    public void moverse(){
        if(bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) {
            moverADerecha();
        }
        else if(bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)){
            moverAIzquierda();
        }
        bro.getPosition().setSecond(bro.getPosition().getSecond() + bro.getVelocidad().getSecond());
    }

    public void moverAIzquierda(){
        bro.getPosition().setFirst(bro.getPosition().getFirst() - bro.getVelocidad().getFirst());
        bro.setDireccion(ConstantesTeclado.IZQUIERDA);
    }

    public void moverADerecha(){
        bro.getPosition().setFirst(bro.getPosition().getFirst() + bro.getVelocidad().getFirst());
        bro.setDireccion(ConstantesTeclado.DERECHA);
    }
}
