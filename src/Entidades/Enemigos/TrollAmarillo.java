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
    
    //TODO

    public void accionar(){
        // TODO: cambiar esto
        moverse(1);
        observer.actualizar();
        int r = RandomGenerator.getDefault().nextInt();
        if (r % 3 == 1) setDireccion('r');
        else if(r % 3 == 2) setDireccion('l');
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    public void moverse(float velocidad) {
        if (direccionActual=='r') xyposition.setFirst((int)(xyposition.getFirst()+velocidad));
        else xyposition.setFirst((int)(xyposition.getFirst()-velocidad));
        nivel.chequearColisiones(this);
    }

    public void updateEstado() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateEstado'");
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPlataformaMovil'");
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        if (plataformaEstatica.getPosition().getSecond()<xyposition.getSecond()) xyposition.setSecond(xyposition.getSecond()+1);
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPlataformaQuebradiza'");
    }

    public void visitPowerUp(PowerUp powerUp) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPowerUp'");
    }

    public void visitEnemigo(Enemigo enemigo) {}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitBolaDeNieve'");
    }

    public void visitBro(Bro bro) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitBro'");
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitSueloResbaladizo'");
    }

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitParedDestructible'");
    }

    public void visitTrampa(Trampa trampa) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitTrampa'");
    }

    public void visitEscalera(Escalera escalera) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitEscalera'");
    }

    public void visitPared(Pared pared) {
        if (pared.getPosition().getFirst()>xyposition.getFirst()) xyposition.setFirst(xyposition.getFirst()-1);
        else xyposition.setFirst(xyposition.getFirst()+1);
    }

    public void visitProyectil(Proyectil proyectil) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitProyectil'");
    }
    
}
