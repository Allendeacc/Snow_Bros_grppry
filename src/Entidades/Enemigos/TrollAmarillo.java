package Entidades.Enemigos;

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
import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class TrollAmarillo extends EnemigoCongelable {

    public TrollAmarillo(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }

    public void accionar(){
        // TODO: cambiar esto
        moverse();
        observer.actualizar();
        int r = RandomGenerator.getDefault().nextInt();
        if (r % 3 == 1) setDireccion('r');
        else if(r % 3 == 2) setDireccion('l');
    }

    public void setDireccion(char nuevaDireccion) {
        direccion = nuevaDireccion;
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    public void moverse() {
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
        // TODO
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO
        plataformaMovil.visitEnemigo(this);
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        if (plataformaEstatica.getPosition().getSecond()<=xyposition.getSecond()-hitbox[1]+1) {
            velocidadActual.setSecond(0);
        }    
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO
        nivel.eliminarEntidad(plataformaQuebradiza);
        moverse();
    }

    public void visitPowerUp(PowerUp powerUp) {}

    public void visitEnemigo(Enemigo enemigo) {}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        updateEstado(); //todo 
    }

    public void visitBro(Bro bro) {
        // TODO
        bro.visitEnemigo(this);
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        if (paredDestructible.getPosition().getFirst()>xyposition.getFirst()){
            xyposition.setFirst(xyposition.getFirst()-1);
        }
        else xyposition.setFirst(xyposition.getFirst()+1);
    }

    public void visitTrampa(Trampa trampa) {}

    public void visitEscalera(Escalera escalera) {
        // TODO
        int numeroAleatorio = (int) (Math.random() * 2) + 1;
        if(numeroAleatorio==1){
            //todo subirEscalera();
        }
    } 

    public void visitPared(Pared pared) {
        if (pared.getPosition().getFirst()>xyposition.getFirst()) xyposition.setFirst(xyposition.getFirst()-1);
        else xyposition.setFirst(xyposition.getFirst()+1);
    }

    public void visitProyectil(Proyectil proyectil) {}
    
}
