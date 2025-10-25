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
import Entidades.Skin;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoCaminando;
import Visitor.MovibleColisionante;
import java.util.random.RandomGenerator;

public class TrollAmarillo extends EnemigoCongelable {

    public TrollAmarillo(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        hitbox = new int[]{44,48};
    }

    public void accionar(){
        // TODO: cambiar esto
        moverse();
        observer.actualizar();
        int r = RandomGenerator.getDefault().nextInt(4); // 0-3
        switch (r) {
            case 0: setDireccion('r'); break;
            case 1: setDireccion('l'); break;
            //case 2: setDireccion('u'); break;
            //case 3: setDireccion('d'); break;
        }
    }

    public void setDireccion(char nuevaDireccion) {
        direccion = nuevaDireccion;
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    public void moverse() {
        nivel.chequearColisiones(this);

        switch (direccion){
            case 'r':{moverADere(); break;}
            case 'l':{moverAIzq(); break;}
            //case 'u':{saltar(); break;}
            //case 'd':{bajar(); break;}
        }
        
        xyposition.setSecond(xyposition.getSecond() - velocidadActual.getSecond());
        velocidadActual.setSecond(1);
    }

    private void moverAIzq(){
        xyposition.setFirst(xyposition.getFirst()-velocidadActual.getFirst());
        xyposition.setSecond(xyposition.getSecond()-velocidadActual.getSecond());
        setEstado(new EstadoCaminando(this));
    }

    private void moverADere(){
        xyposition.setFirst(xyposition.getFirst()+velocidadActual.getFirst());
        xyposition.setSecond(xyposition.getSecond()-velocidadActual.getSecond());
        setEstado(new EstadoCaminando(this));
    }

    public void updateEstado() {
        // TODO
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        if (plataformaEstatica.getPosition().getSecond()<=xyposition.getSecond()-hitbox[1]+1) 
            velocidadActual.setSecond(0);
    }

    public void visitPared(Pared pared) {
        if (pared.getPosition().getFirst()>xyposition.getFirst()) 
            xyposition.setFirst(xyposition.getFirst()-1);
        else 
            xyposition.setFirst(xyposition.getFirst()+1);
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO
    }

    public void visitPowerUp(PowerUp powerUp) {
        // TODO
    }

    public void visitEnemigo(Enemigo enemigo) {}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        // TODO
    }

    public void visitBro(Bro bro) {
        // TODO
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        // TODO
    }

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        // TODO
    }

    public void visitTrampa(Trampa trampa) {
        // TODO
    }

    public void visitEscalera(Escalera escalera) {
        // TODO
    }

    public void visitProyectil(Proyectil proyectil) {
        // TODO
    }

    @Override
    public void aplicarGravedad() {
        if(velocidadActual.getSecond()>0){
            velocidadActual.setSecond(velocidadActual.getSecond()-ConstantesJuego.GRAVEDAD);
        }
    }
    
}
