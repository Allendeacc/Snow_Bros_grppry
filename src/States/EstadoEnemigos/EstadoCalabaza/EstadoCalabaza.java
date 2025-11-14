package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.*;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import States.EstadoBolaDeNieve.EstadoBolaDeNieveMuriendo;
import States.EstadoEnemigos.EstadoEnemigo;

public abstract class EstadoCalabaza extends EstadoEnemigo{
    protected Calabaza calabaza;
    protected int contadorAcciones;

    public EstadoCalabaza(Calabaza calabaza){
        this.calabaza = calabaza;
        contadorAcciones = 0;
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        if(!bolaDeNieve.isEstadoInterrumpido()){
            calabaza.setEstadoInterrumpido(true);
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
            calabaza.setEstado(new EstadoCalabazaAturdido(calabaza));  
        }     
    }

    @Override
    public void visitBro(Bro bro){
        if(calabaza.isPuedeGolpear()){
            bro.restarVida();
        }
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){}

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        boolean vieneCayendoYCruzaPlataforma = calabaza.getVelocidad().getSecond() < 0 && calabaza.getPosition().getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3;

        if (vieneCayendoYCruzaPlataforma) {
            calabaza.getPosition().setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + calabaza.getHitBox()[1]/2);
            calabaza.getVelocidad().setSecond(0);
            calabaza.setTocandoPiso(true);
        }
        else if (calabaza.getVelocidad().getSecond() < 0 && calabaza.getPosition().getSecond() <= yPlataforma+plataformaEstatica.getHitBox()[1]*2/3 && calabaza.getPosition().getSecond() >yPlataforma+plataformaEstatica.getHitBox()[1]*1/6){
            switch (calabaza.getDireccion()) {
                case 'l' -> {calabaza.setDireccion('r');}
                case 'r' -> {calabaza.setDireccion('l');}
            }
        }  
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        int xPlataform = plataformaMovil.getPosition().getFirst();
        int yPlataforma = plataformaMovil.getPosition().getSecond();

        boolean vieneCayendoYCruzaPlataforma = calabaza.getVelocidad().getSecond() < 0 && calabaza.getPosition().getSecond() > yPlataforma || ((calabaza.getPosition().getFirst() > xPlataform - plataformaMovil.getHitBox()[0]/2) 
            && (calabaza.getPosition().getFirst() < xPlataform + plataformaMovil.getHitBox()[0]/2) && (calabaza.getPosition().getSecond()+calabaza.getHitBox()[1]/2> yPlataforma+plataformaMovil.getHitBox()[1]*3/4));

        if (vieneCayendoYCruzaPlataforma){
            calabaza.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + calabaza.getHitBox()[1]/2);
            calabaza.getPosition().setSecond(calabaza.getPosition().getSecond() + plataformaMovil.getVelocidad().getSecond());
            calabaza.getVelocidad().setSecond(0);
            calabaza.setTocandoPiso(true);
        }

        calabaza.getPosition().setFirst(calabaza.getPosition().getFirst() + plataformaMovil.getVelocidad().getFirst());

        boolean estaAbajoYEsAplastado = calabaza.getPosition().getSecond() <= (yPlataforma + plataformaMovil.getHitBox()[1]/2);

        if (estaAbajoYEsAplastado){
            calabaza.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + calabaza.getHitBox()[1]/2);
        }
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        int yPlataforma = plataformaQuebradiza.getPosition().getSecond();
        
        boolean vieneCayendoYCruzaPlataforma = calabaza.getVelocidad().getSecond() < 0 && calabaza.getPosition().getSecond() > yPlataforma+plataformaQuebradiza.getHitBox()[1]*2/3;
        
        if (vieneCayendoYCruzaPlataforma) {
            calabaza.getPosition().setSecond(yPlataforma + plataformaQuebradiza.getHitBox()[1]/2 + calabaza.getHitBox()[1]/2);
            calabaza.getVelocidad().setSecond(0);
            calabaza.setTocandoPiso(true);
        }
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        boolean vieneCayendoYCruzaPlataforma = calabaza.getVelocidad().getSecond() < 0 && calabaza.getPosition().getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]*2/3;

        if (vieneCayendoYCruzaPlataforma) {
            calabaza.getPosition().setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + calabaza.getHitBox()[1]/2);
            calabaza.getVelocidad().setSecond(0);
            calabaza.setTocandoPiso(true);
        }
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        int xcalabaza = calabaza.getPosition().getFirst();
        int ycalabaza = calabaza.getPosition().getSecond();
        int xPared = paredDestructible.getPosition().getFirst();
        int yPared = paredDestructible.getPosition().getSecond();
        
        int anchocalabazaMitad = calabaza.getHitBox()[0] / 2;
        int altocalabazaMitad = calabaza.getHitBox()[1] / 2;
        int anchoParedMitad = paredDestructible.getHitBox()[0] / 2;
        int altoParedMitad = paredDestructible.getHitBox()[1] / 2;

        if (xcalabaza <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
            calabaza.getPosition().setFirst(xPared - anchoParedMitad - anchocalabazaMitad - calabaza.getVelocidad().getFirst());
            calabaza.setDireccion('l');
        } else if (xPared + anchoParedMitad <= xcalabaza){ //Esta a derecha de la pared
            calabaza.getPosition().setFirst(xPared + anchoParedMitad + anchocalabazaMitad + calabaza.getVelocidad().getFirst());
            calabaza.setDireccion('r');
        } else if (ycalabaza + altocalabazaMitad <= yPared){ //Esta por debajo de la pared
            calabaza.getPosition().setSecond(yPared-altoParedMitad-altocalabazaMitad);
            calabaza.getVelocidad().setSecond(0);
        } else if (ycalabaza - altocalabazaMitad >= yPared ){ //Esta por arriba
            calabaza.getPosition().setSecond(yPared+altoParedMitad+altocalabazaMitad);
            calabaza.getVelocidad().setSecond(0);
            calabaza.setTocandoPiso(true);
        }
    }

    @Override
    public void visitPared(Pared pared){
        int xcalabaza = calabaza.getPosition().getFirst();
        int ycalabaza = calabaza.getPosition().getSecond();
        int xPared = pared.getPosition().getFirst();
        int yPared = pared.getPosition().getSecond();
        
        int anchocalabazaMitad = calabaza.getHitBox()[0] / 2;
        int altocalabazaMitad = calabaza.getHitBox()[1] / 2;
        int anchoParedMitad = pared.getHitBox()[0] / 2;
        int altoParedMitad = pared.getHitBox()[1] / 2;

        if (xcalabaza <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
            calabaza.getPosition().setFirst(xPared - anchoParedMitad - anchocalabazaMitad - calabaza.getVelocidad().getFirst());
            calabaza.setDireccion('l');
        } else if (xPared + anchoParedMitad <= xcalabaza){ //Esta a derecha de la pared
            calabaza.getPosition().setFirst(xPared + anchoParedMitad + anchocalabazaMitad + calabaza.getVelocidad().getFirst());
            calabaza.setDireccion('r');
        } else if (ycalabaza + altocalabazaMitad <= yPared){ //Esta por debajo de la pared
            calabaza.getPosition().setSecond(yPared-altoParedMitad-altocalabazaMitad);
            calabaza.getVelocidad().setSecond(0);
        } else if (ycalabaza - altocalabazaMitad >= yPared ){ //Esta por arriba
            calabaza.getPosition().setSecond(yPared+altoParedMitad+altocalabazaMitad);
            calabaza.getVelocidad().setSecond(0);
            calabaza.setTocandoPiso(true);
        }
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){}

    @Override
    public void visitTrampa(Trampa trampa){
        int yTrampa = trampa.getPosition().getSecond();
        
        boolean vieneCayendoYCruzaPlataforma = calabaza.getVelocidad().getSecond() < 0 && calabaza.getPosition().getSecond() > yTrampa+trampa.getHitBox()[1]*2/3;

        if (vieneCayendoYCruzaPlataforma) {
            calabaza.getPosition().setSecond(yTrampa + trampa.getHitBox()[1]/2 + calabaza.getHitBox()[1]/2);
            calabaza.getVelocidad().setSecond(0);
            calabaza.setTocandoPiso(true);
        }
    }

    @Override
    public void visitEscalera(Escalera escalera){}

    @Override
    public void visitProyectil(Proyectil proyectil){}

    public void dormirse(){
        calabaza.setEstado(new EstadoCalabazaQuieto(calabaza));
    }
}
