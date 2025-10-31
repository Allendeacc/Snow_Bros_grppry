package Entidades.Enemigos;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Entidades.Plataformas.PlataformaQuebradiza;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;

import java.util.random.RandomGenerator;

import Entidades.Skin;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class RanaDeFuego extends EnemigoCongelable {

    public RanaDeFuego(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }
    
    //TODO

    public void accionar(){
        // TODO: cambiar esto
        moverse();
        observer.actualizar();
        int r = RandomGenerator.getDefault().nextInt();
        if (r % 3 == 1) setDireccion('r');
        else if(r % 3 == 2) setDireccion('l');
    }
    
    //a eliminar  copy paste troll amarillo
    public void setDireccion(char nuevaDireccion) {
        direccion = nuevaDireccion;
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    public void moverse() {
        // TODO
        if (direccion=='r'){
            xyposition.setFirst((int)(xyposition.getFirst()+velocidadActual.getFirst()));
        } 
        else {
            xyposition.setFirst((int)(xyposition.getFirst()-velocidadActual.getFirst()));
        }
        // para aplicar la gravedad
        xyposition.setSecond(xyposition.getSecond()-velocidadActual.getSecond());
        updateEstado();
        resetarVelocidad();
        observer.actualizar();
        nivel.chequearColisiones(this);
    }

    public void updateEstado() {
        //todo
    }

    //visits que no son necesarios implementar 
    public void visitPowerUp(PowerUp powerUp){}

    public void visitEnemigo(Enemigo enemigo){}

    public void visitProyectil(Proyectil proyectil){}

    public void visitTrampa(Trampa trampa){}

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        // TODO
    }

    public void visitBro(Bro bro) {
        bro.visitEnemigo(this);
    }

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        // TODO
        if (paredDestructible.getPosition().getFirst()>xyposition.getFirst()){
            xyposition.setFirst(xyposition.getFirst()-1);
        }
        else xyposition.setFirst(xyposition.getFirst()+1);    
    }

    public void visitEscalera(Escalera escalera) {
        // TODO
        int numeroAleatorio = (int) (Math.random() * 2) + 1;
        if(numeroAleatorio==1){
            //todo subirEscalera();
        }
    }

    public void visitPared(Pared pared) {
        // TODO
        if (pared.getPosition().getFirst()>xyposition.getFirst()){
            xyposition.setFirst(xyposition.getFirst()-1);
        }
        else xyposition.setFirst(xyposition.getFirst()+1);
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO
        plataformaMovil.visitEnemigo(this);
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        // TODO
        if (plataformaEstatica.getPosition().getSecond()<=xyposition.getSecond()-hitbox[1]+1) {
            velocidadActual.setSecond(0);
        } 
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO
        nivel.eliminarEntidad(plataformaQuebradiza);
        moverse();
    }

    @Override
    public void aplicarGravedad() {
        if(velocidadActual.getSecond()>0){
            velocidadActual.setSecond(velocidadActual.getSecond()-ConstantesJuego.GRAVEDAD);
        }
    }

    @Override
    public void resetarVelocidad() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'resetarVelocidad'");
    }
    
}
