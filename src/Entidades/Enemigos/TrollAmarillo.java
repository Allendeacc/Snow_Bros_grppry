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
import Grafica.ConstantesTeclado;
import Grafica.ConstantesVista;

import java.util.random.RandomGenerator;
import Entidades.Skin;
import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoCaminando;
import States.EstadoCayendo;
import States.EstadoCongelado;
import States.EstadoEstatico;
import States.EstadoSaltando;
import Visitor.MovibleColisionante;

public class TrollAmarillo extends EnemigoCongelable {

    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_DIR = ConstantesVista.FPS*2;
    
    private int movimientosPendientes = 0; //para saber cuando se va a poner en estado estatico

    public TrollAmarillo(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        this.contadorAcciones = 0;
    }

    public void accionar() {
        aplicarGravedad();
        moverse();
        observer.actualizar();

        contadorAcciones++;
        movimientosPendientes = contadorAcciones;

        // Lógica para cambiar de dirección cada INTERVALO_CAMBIO_DIR ticks
        if (contadorAcciones >= INTERVALO_CAMBIO_DIR) {
            contadorAcciones = 0;

            int r = RandomGenerator.getDefault().nextInt(2); // 0,1,2

            switch(r) {
                case 0: setDireccion('r'); break;
                case 1: setDireccion('l'); break;
                //case 2: setDireccion('u'); break;
                //case 3: setDireccion('d'); break;
            }
        }
    }

    public void setDireccion(char nuevaDireccion) {
        direccion = nuevaDireccion;
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    public void moverse() {
        System.out.println("estado actual: "+estadoActual.getClaveState());
        tocandoPiso = false;
        nivel.chequearColisiones(this);
        // Movimiento horizontal y vertical según la dirección
        if (tocandoPiso) {
            switch(direccion) {
                case 'r': moverADere(); break;
                case 'l': moverAIzq(); break;
                // case 'u': saltar(); break;
                // case 'd': 
            }
        }
        xyposition.setSecond(xyposition.getSecond()+velocidadActual.getSecond());
        observer.actualizar();
        aplicarGravedad();
        
        resetarVelocidad();
    }

    private void moverAIzq(){
        xyposition.setFirst(xyposition.getFirst()-velocidadActual.getFirst());
        if(tocandoPiso){
            
        }
        direccion = ConstantesTeclado.IZQUIERDA;
    }

    private void moverADere(){
        xyposition.setFirst(xyposition.getFirst()+velocidadActual.getFirst());

        if(tocandoPiso){
        }
        direccion = ConstantesTeclado.DERECHA;
    }

    public void saltar(){
        if(tocandoPiso){
            velocidadActual.setSecond(ConstantesJuego.ALTURA_SALTO);
            tocandoPiso = false;
        }
    }

    private void bajar(){
        //TODO
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO
        plataformaMovil.visitEnemigo(this);
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        int alturaTroll = hitbox[1];

        // Si viene cayendo y toca la parte superior de la plataforma
        if (velocidadActual.getSecond() <= 0 && xyposition.getSecond() <= yPlataforma + alturaTroll && xyposition.getSecond() >= yPlataforma) {
            // Alinear con la plataforma
            xyposition.setSecond(yPlataforma + alturaTroll);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        aplicarGravedad();
    }


    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO
        nivel.eliminarEntidad(plataformaQuebradiza);
        moverse();
    }

    public void visitPowerUp(PowerUp powerUp) {}

    public void visitEnemigo(Enemigo enemigo) {}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        setNivelDeCongelamiento(getNivelDeCongelamiento() + 1);
        observer.actualizar();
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
            //TODO subirEscalera();
        }
    }

    public void visitPared(Pared pared) {
        if (pared.getPosition().getFirst()>xyposition.getFirst()){
            xyposition.setFirst(xyposition.getFirst()-1);
        }
        else {
            xyposition.setFirst(xyposition.getFirst()+1);
        }
    }

    public void visitProyectil(Proyectil proyectil) {}

    @Override
    public void aplicarGravedad() {
        if(!tocandoPiso){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        }
    }
}