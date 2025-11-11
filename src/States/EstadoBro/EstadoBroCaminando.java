package States.EstadoBro;

import Entidades.Bro.Bro;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Plataformas.PlataformaEstatica;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;

public class EstadoBroCaminando extends EstadoBro{

    public EstadoBroCaminando(Bro bro) {
        super(bro);
        onEnter();
    }

    public void accionar() {
        refrescarImagen();
        moverse();
        actualizarEstado();
    }

    public void refrescarImagen() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("walking_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");
        } 
        else{
            bro.getSkin().setTexturas("walking_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");
        }
    }
    
    public void actualizarEstado(){
        if(bro.getVelocidad().getSecond() < 0){
            bro.setEstado(new EstadoBroCayendo(bro));
        }

        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }

        if(bro.getColisionandoEnemigo()){//extranio todo
            bro.setEstado(new EstadoBroEmpujando(bro));
        }
        
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)){
            bro.setEstado(new EstadoBroAtacando(bro));
        }

        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ARRIBA)){
            bro.setEstado(new EstadoBroSaltando(bro));
        }

        if (bro.getTeclasPresionadas().isEmpty() && bro.getTocandoPiso()) {
            bro.setEstado(new EstadoBroEstatico(bro));
        }
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        // Si viene cayendo y su base cruza la plataforma
        if (bro.getVelocidad().getSecond() < 0 && bro.getPosition().getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]/2) {
            bro.getPosition().setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + bro.getHitBox()[1]/2);
            bro.getVelocidad().setSecond(0);
            bro.setTocandoPiso(true);
        }
        if(!bro.seResbala()){
            if(bro.getVelocidad().getFirst() > 5){
                bro.setVelocidadAntigua(bro.getVelocidad());
                bro.getVelocidad().setFirst(2);
            }
            else if (bro.getVelocidad().getFirst() == 5){
                bro.setVelocidadAntigua(bro.getVelocidad());
                bro.getVelocidad().setFirst(1);
            }
            bro.setSeResbala(true);
        }
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        int velocidadAntiguaX = bro.getVelocidadAntigua().getFirst();
        int velocidadActualY = bro.getVelocidad().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActualY < 0 && bro.getPosition().getSecond() > yPlataforma + plataformaEstatica.getHitBox()[1]/2) {
            bro.getPosition().setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + bro.getHitBox()[1]/2);
            bro.getVelocidad().setSecond(0);
            bro.setTocandoPiso(true);
        }
        // Si el bro estaba visitando un sueloResbaladizo le restauro su velocidad con poti :D
        if(bro.seResbala()){
            bro.setSeResbala(false);
            bro.setVelocidad(velocidadAntiguaX,0);
        }
    }
    
    public void moverAIzquierda(){
        bro.getPosition().setFirst(bro.getPosition().getFirst() - bro.getVelocidad().getFirst());
        bro.setDireccion(ConstantesTeclado.IZQUIERDA);
    }

    public void moverADerecha(){
        bro.getPosition().setFirst(bro.getPosition().getFirst() + bro.getVelocidad().getFirst());
        bro.setDireccion(ConstantesTeclado.DERECHA);
    }

    public void moverse(){
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)){
            moverAIzquierda();
        } 

        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)){
            moverADerecha();
        }
    }
}
