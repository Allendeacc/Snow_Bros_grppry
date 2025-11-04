package Juego.Nivel;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.*;
import Entidades.Entidad;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.*;
import Entidades.Proyectiles.*;
import Factories.SkinFactory;
import Grafica.ConstantesVista;
import Observers.ObserverEntidad;
import Utilities.Pair;

public class CreadorEntidades {

    private Nivel nivel; //si no conoce el nivel, no le puede decir al constructor de la entidad que nivel conoce
    private SkinFactory skinFactory;
    private int siguienteID = 0;

    public CreadorEntidades(SkinFactory skinFactory){
        this.skinFactory = skinFactory;
    }

    public void setNivel(Nivel nivel){
        this.nivel = nivel;
    }

    public Entidad createEntity(char entidad, int x, int y, char direccion) {
        Entidad entidadCreada = null;
        if (entidad != ConstanteEntidades.moghera || entidad != ConstanteEntidades.kamakichi) {x = centrarX(x); y = centrarY(y);}

        switch (entidad) {
            case ConstanteEntidades.bro:{
                Bro bro = new Bro(x,y,skinFactory.crearSkinBro(),nivel); 
                entidadCreada = bro;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante(bro, siguienteID);
                nivel.setBro(bro);

                entidadCreada.getObserver().getParent().setComponentZOrder(entidadCreada.getObserver(), 0);
                break;
            }

            case ConstanteEntidades.bolaDeNieve:{
                BolaDeNieve bolaDeNieve = new BolaDeNieve(x,y,skinFactory.crearSkinBolaDeNieve(),nivel,direccion);
                entidadCreada = bolaDeNieve;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante(bolaDeNieve, siguienteID);
                break;
            }

            case ConstanteEntidades.demonioRojo:{
                DemonioRojo demonioRojo = new DemonioRojo(x,y,skinFactory.crearSkinDemonioRojo(),nivel);
                entidadCreada = demonioRojo;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo(demonioRojo, siguienteID);
                nivel.agregarEnemigoMatable(demonioRojo, siguienteID);
                nivel.agregarMovibleColisionante(demonioRojo, siguienteID); 
                break;
            }

            case ConstanteEntidades.trollAmarillo:{
                TrollAmarillo trollAmarillo = new TrollAmarillo(x,y,skinFactory.crearSkinTrollAmarillo(),nivel);
                entidadCreada = trollAmarillo;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo(trollAmarillo, siguienteID); 
                nivel.agregarEnemigoMatable(trollAmarillo, siguienteID);
                nivel.agregarMovibleColisionante(trollAmarillo, siguienteID); 
                break;
            } 
            
            case ConstanteEntidades.kamakichi:{
                Kamakichi kamakichi = new Kamakichi(centrarXJefe(x),centrarYJefe(y),skinFactory.crearSkinKamakichi(),nivel);
                entidadCreada = kamakichi;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo(kamakichi, siguienteID); 
                nivel.agregarEnemigoMatable(kamakichi, siguienteID);
                nivel.agregarMovibleColisionante(kamakichi, siguienteID); 

                ObserverEntidad obs = entidadCreada.getObserver();
                obs.setEscalado(new Pair<>(ConstantesVista.TAMANIO_TILES*6, ConstantesVista.TAMANIO_TILES*6)); //cambiar escalado a gusto
                obs.actualizar();
                break;
            }

            case ConstanteEntidades.moghera:{
                Moghera moghera = new Moghera(centrarXJefe(x),centrarYJefe(y),skinFactory.crearSkinMoghera(),nivel);
                entidadCreada = moghera;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo(moghera, siguienteID); 
                nivel.agregarEnemigoMatable(moghera, siguienteID);
                nivel.agregarMovibleColisionante(moghera,siguienteID); 

                entidadCreada.getObserver().setEscalado(new Pair<>(ConstantesVista.TAMANIO_TILES*4, ConstantesVista.TAMANIO_TILES*4)); //cambiar escalado a gusto
                break;
            }

            case ConstanteEntidades.ranaDeFuego:{
                RanaDeFuego ranaDeFuego = new RanaDeFuego(x,y,skinFactory.crearSkinRanaDeFuego(),nivel);
                entidadCreada = ranaDeFuego;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo(ranaDeFuego, siguienteID); 
                nivel.agregarEnemigoMatable(ranaDeFuego, siguienteID);
                nivel.agregarMovibleColisionante(ranaDeFuego, siguienteID);  
                break;
            }

            case ConstanteEntidades.fantasma:{
                Fantasma fantasma = new Fantasma(x,y,skinFactory.crearSkinFantasma(),nivel, direccion);
                entidadCreada = fantasma;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo(fantasma, siguienteID); 
                nivel.agregarMovibleColisionante(fantasma, siguienteID); 
                break;
            }

            case ConstanteEntidades.calabaza:{
                Calabaza calabaza = new Calabaza(x,y,skinFactory.crearSkinCalabaza(),nivel);
                entidadCreada = calabaza;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo(calabaza, siguienteID); 
                nivel.agregarMovibleColisionante(calabaza, siguienteID); 
                break;
            }
            
            case ConstanteEntidades.trampa:{
                Trampa trampa = new Trampa(x,y,skinFactory.crearSkinTrampa(),nivel,direccion); 
                entidadCreada = trampa;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.pared:{
                Pared pared = new Pared(x,y,skinFactory.crearSkinPared(),nivel, direccion);
                entidadCreada = pared;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.paredDestructible:{
                ParedDestructible paredDestructible = new ParedDestructible(x,y,skinFactory.crearSkinParedDestructible(),nivel, direccion); 
                entidadCreada = paredDestructible;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.escalera:{
                Escalera escalera = new Escalera(x,y,skinFactory.crearSkinEscalera(),nivel, direccion); 
                entidadCreada = escalera;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.sueloResbaladizo:{
                SueloResbaladizo sueloResbaladizo = new SueloResbaladizo(x,y,skinFactory.crearSkinSueloResbaladizo(),nivel, direccion); 
                entidadCreada = sueloResbaladizo;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.pocionAzul:{
                PocionAzul pocionAzul = new PocionAzul(x,y,skinFactory.crearSkinPocionAzul(),nivel); 
                entidadCreada = pocionAzul;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarPowerUp(pocionAzul);
                break;
            }

            case ConstanteEntidades.pocionRoja:{
                PocionRoja pocionRoja = new PocionRoja(x,y,skinFactory.crearSkinPocionRoja(),nivel); 
                entidadCreada = pocionRoja;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarPowerUp(pocionRoja);
                break;
            }

            case ConstanteEntidades.pocionVerde:{
                PocionVerde pocionVerde = new PocionVerde(x,y,skinFactory.crearSkinPocionVerde(),nivel); 
                entidadCreada = pocionVerde;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarPowerUp(pocionVerde);
                break;
            }

            case ConstanteEntidades.fruta:{
                Fruta fruta = new Fruta(x,y,skinFactory.crearSkinFruta(),nivel); 
                entidadCreada = fruta;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarPowerUp(fruta);
                break;
            }

            case ConstanteEntidades.vidaExtra:{
                VidaExtra vidaExtra = new VidaExtra(x,y,skinFactory.crearSkinVidaExtra(),nivel); 
                entidadCreada = vidaExtra;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarPowerUp(vidaExtra);
                break;
            }

            case ConstanteEntidades.plataformaQuebradiza:{
                PlataformaQuebradiza plataformaQuebradiza = new PlataformaQuebradiza(x,y,skinFactory.crearSkinPlataformaQuebradiza(),nivel);
                entidadCreada = plataformaQuebradiza;
                nivel.agregarEntidad(entidadCreada, siguienteID); 
                break;
            }

            case ConstanteEntidades.plataformaEstatica:{
                PlataformaEstatica plataformaEstatica = new PlataformaEstatica(x,y,skinFactory.crearSkinPlataformaEstatica(),nivel);
                entidadCreada = plataformaEstatica;
                nivel.agregarEntidad(entidadCreada, siguienteID); 
                break;
            }

            case ConstanteEntidades.plataformaMovil:{
                PlataformaMovil plataformaMovil = new PlataformaMovil(x,y,skinFactory.crearSkinPlataformaMovible(),nivel);
                entidadCreada = plataformaMovil;
                nivel.agregarEntidad(entidadCreada, siguienteID); 
                nivel.agregarMovibleColisionante(plataformaMovil, siguienteID); 
                break;
            }

            case ConstanteEntidades.bolaDeFuego:{
                BolaDeFuego bolaDeFuego = new BolaDeFuego(x,y,skinFactory.crearSkinBolaDeFuego(),nivel,direccion);
                entidadCreada = bolaDeFuego;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante(bolaDeFuego, siguienteID);  
                break;
            }

            case ConstanteEntidades.llamarada:{
                Llamarada llamarada = new Llamarada(x,y,skinFactory.crearSkinLlamarada(),nivel,direccion); 
                entidadCreada = llamarada;
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante(llamarada, siguienteID); 
                break;
            }

            case ConstanteEntidades.bomba:{
                Bomba bomba = new Bomba(x,y,skinFactory.crearSkinBomba(),nivel,direccion);
                entidadCreada = bomba;
                nivel.agregarEntidad(entidadCreada, siguienteID); 
                nivel.agregarMovibleColisionante(bomba, siguienteID); 
                break;
            }
        }
        
        entidadCreada.setID(siguienteID);
        siguienteID++;

        return entidadCreada;
    }

    public void resetearSiguienteID(){
        siguienteID = 0;
    }

    public int centrarX(int x){
        return x + ConstantesVista.TAMANIO_TILES/2;
    }

    public int centrarY(int y){
        return y - ConstantesVista.TAMANIO_TILES/2;
    }

    public int centrarXJefe(int x){
        return x + ConstantesVista.TAMANIO_TILES*2;
    }

    public int centrarYJefe(int y){
        return y - ConstantesVista.TAMANIO_TILES*2;
    }
}
