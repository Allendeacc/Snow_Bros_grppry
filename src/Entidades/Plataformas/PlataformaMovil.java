package Entidades.Plataformas;

import Entidades.*;
import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Juego.Nivel.Nivel;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class PlataformaMovil extends Plataforma implements MovibleColisionante {
    protected String estado;
    protected Pair<Integer, Integer> velocidad;

    public PlataformaMovil(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        velocidad = new Pair<>(1,1);
        skin.setTexturas("static.png");
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPlataformaMovil(this);
    }

    public void visitPared(Pared pared) {}

    public void visitBro(Bro bro) {
        if(bro.getPosition().getSecond()<this.getPosition().getSecond()){//bro esta por debajo de la plataforma
            bro.getPosition().setSecond(bro.getPosition().getSecond()+1);
        }
        else {bro.getPosition().setSecond(this.getPosition().getSecond());}
    }

    public void visitPowerUp(PowerUp powerUp) {}

    public void visitEnemigo(Enemigo enemigo) {
        if(enemigo.getPosition().getSecond()<this.getPosition().getSecond()){
            enemigo.getPosition().setSecond(enemigo.getPosition().getSecond()+1);
        }
        else {
            enemigo.getPosition().setSecond(this.getPosition().getSecond());
        }
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        bolaDeNieve.visitPlataformaMovil(this);
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}//asumo que no spawnea sobre una plataformaMovible xd

    public void visitParedDestructible(ParedDestructible paredDestructible) {}

    public void visitTrampa(Trampa trampa) {}

    public void visitEscalera(Escalera escalera) {}

    public void visitProyectil(Proyectil proyectil) {
        proyectil.visitPlataformaMovil(this);
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {}

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {}

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {}

    public void moverse(){
        int numero= (int)(Math.random()*2);
        switch (numero){
            case '0':{moverseVerticalmente(); break;}
            case '1':{moverseHorizontalmente(); break;}
       }
    }
    
    protected void moverADere(){}//TODO
    protected void moverAIzq(){}//TODO

    @Override
    public void setVelocidad(int vx, int vy) {
        velocidad.setFirst(vx);
        velocidad.setSecond(vy);
    }

    @Override
    public Pair<Integer, Integer> getVelocidad() {
        return velocidad;
    }

    public void accionar(){
        this.moverse();
        observer.actualizar();
    }

    @Override
    public void aplicarGravedad() {
        //no aplica
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitEnemigoCongelable'");
    }

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitEnemigoNoCongelable'");
    }
}
