package Entidades.BolaDeNieve;

import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Entidad;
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
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoBolaDeNieve.*;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class BolaDeNieve extends Entidad implements MovibleColisionante{
    protected int danio;
    protected Pair<Integer, Integer> velocidadActual;
    protected int actualizacionesDelMovimiento;
    protected EstadoBolaDeNieve estadoActual;
    protected boolean estadoInterrumpido;

    public BolaDeNieve(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x, y, skin, nivel);
        velocidadActual = new Pair<>(8, 0);
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES/ConstantesVista.ESCALADO_TILES/2,ConstantesVista.TAMANIO_TILES/ConstantesVista.ESCALADO_TILES/2};
        this.direccion = direccion;
        actualizacionesDelMovimiento = 0;
        estadoInterrumpido = false;
        
        estadoActual = new EstadoBolaDeNieveDesplazandose(this);
    }

    public int getDanio(){
        return danio;
    }

    public void setDanio(int danio){
        this.danio=danio;
    }

    public Pair<Integer, Integer> getVelocidad(){
        return velocidadActual;
    }

    public void setVelocidad(int velocidadX, int velocidadY){
        velocidadActual.setFirst(velocidadX);
        velocidadActual.setSecond(velocidadY);
    }

    public void visitPowerUp(PowerUp powerUp){}

    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        if(!estadoInterrumpido) enemigo.visitBolaDeNieve(this);
        estadoActual = new EstadoBolaDeNieveMuriendo(this);
    }

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){
        if(!estadoInterrumpido) enemigo.visitBolaDeNieve(this);
        estadoActual = new EstadoBolaDeNieveMuriendo(this);
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){}

    public void visitBro(Bro bro){}

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        estadoActual = new EstadoBolaDeNieveMuriendo(this);
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        estadoActual = new EstadoBolaDeNieveMuriendo(this);
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        estadoActual = new EstadoBolaDeNieveMuriendo(this);
        plataformaQuebradiza.eliminarse();
    }
    
    public void visitProyectil(Proyectil proyectil){
    }

    public void moverse(){
        aplicarGravedad();
        nivel.chequearColisiones(this);
        int nuevaX;
        if (direccion == 'r'){
            nuevaX = (int) (xyposition.getFirst() + velocidadActual.getFirst());
        } else {
            nuevaX = (int) (xyposition.getFirst() - velocidadActual.getFirst());
        }
        
        xyposition.setFirst(nuevaX);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitBolaDeNieve(this);
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        estadoActual = new EstadoBolaDeNieveMuriendo(this);
    }

    public void visitParedDestructible(ParedDestructible paredDestructible){
        paredDestructible.restarVida();
        estadoActual = new EstadoBolaDeNieveMuriendo(this);
    }

    public void visitTrampa(Trampa trampa){
        estadoActual = new EstadoBolaDeNieveMuriendo(this);
    }

    public void visitEscalera(Escalera escalera){}

    public void visitPared(Pared pared) {
        estadoActual = new EstadoBolaDeNieveMuriendo(this);
    }

    public void accionar(){
        estadoActual.accionar();
        observer.actualizar();
    }

    public void eliminarse(){
        nivel.eliminarEntidad(this);
        nivel.eliminarMovibleColisionante(this);
        skin.setTexturas("snowball_dying.png");
        if (observer != null)
        observer.eliminarse();
    }

    public void aplicarGravedad() {
        // FUNCA 
        actualizacionesDelMovimiento++;
        if(actualizacionesDelMovimiento>ConstantesVista.FPS ){
            velocidadActual.setSecond(velocidadActual.getSecond()-ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond()+velocidadActual.getSecond());
        }
        if (actualizacionesDelMovimiento % 15 == 0 && velocidadActual.getFirst() > 0){
            velocidadActual.setFirst(velocidadActual.getFirst() - 1);
        }
        nivel.chequearColisiones(this); 
        observer.actualizar();
    }

    public boolean getEstadoInterrumpido() {
        return estadoInterrumpido;
    }

    public void setEstadoInterrumpido(boolean estadoInterrumpido){
        this.estadoInterrumpido=estadoInterrumpido;
    }
}