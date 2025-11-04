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
                nivel.setBro((Bro)entidadCreada);

                entidadCreada.getObserver().getParent().setComponentZOrder(entidadCreada.getObserver(), 0);
                break;
            }

            case ConstanteEntidades.bolaDeNieve:{
                entidadCreada = new BolaDeNieve(x,y,skinFactory.crearSkinBolaDeNieve(),nivel,direccion);
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante((BolaDeNieve)entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.demonioRojo:{
                entidadCreada = new DemonioRojo(x,y,skinFactory.crearSkinDemonioRojo(),nivel);
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo((Enemigo)entidadCreada, siguienteID);
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante((Enemigo)entidadCreada, siguienteID); 
                break;
            }

            case ConstanteEntidades.trollAmarillo:{
                entidadCreada = new TrollAmarillo(x,y,skinFactory.crearSkinTrollAmarillo(),nivel);
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo((Enemigo)entidadCreada, siguienteID); 
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante((Enemigo)entidadCreada, siguienteID); 
                break;
            } 
            
            case ConstanteEntidades.kamakichi:{
                entidadCreada = new Kamakichi(centrarXJefe(x),centrarYJefe(y),skinFactory.crearSkinKamakichi(),nivel);
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo((Enemigo)entidadCreada, siguienteID); 
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante((Enemigo)entidadCreada, siguienteID); 

                ObserverEntidad obs = entidadCreada.getObserver();
                obs.setEscalado(new Pair<>(ConstantesVista.TAMANIO_TILES*6, ConstantesVista.TAMANIO_TILES*6)); //cambiar escalado a gusto
                obs.actualizar();
                break;
            }

            case ConstanteEntidades.moghera:{
                entidadCreada = new Moghera(centrarXJefe(x),centrarYJefe(y),skinFactory.crearSkinMoghera(),nivel);
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo((Enemigo)entidadCreada, siguienteID); 
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante((Enemigo)entidadCreada,siguienteID); 

                entidadCreada.getObserver().setEscalado(new Pair<>(ConstantesVista.TAMANIO_TILES*4, ConstantesVista.TAMANIO_TILES*4)); //cambiar escalado a gusto
                break;
            }

            case ConstanteEntidades.ranaDeFuego:{
                entidadCreada = new RanaDeFuego(x,y,skinFactory.crearSkinRanaDeFuego(),nivel);
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo((Enemigo)entidadCreada, siguienteID); 
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante((Enemigo)entidadCreada, siguienteID);  
                break;
            }

            case ConstanteEntidades.fantasma:{
                entidadCreada = new Fantasma(x,y,skinFactory.crearSkinFantasma(),nivel, direccion);
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo((Enemigo)entidadCreada, siguienteID); 
                nivel.agregarMovibleColisionante((Enemigo)entidadCreada, siguienteID); 
                break;
            }

            case ConstanteEntidades.calabaza:{
                entidadCreada = new Calabaza(x,y,skinFactory.crearSkinCalabaza(),nivel);
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarEnemigo((Enemigo)entidadCreada, siguienteID); 
                nivel.agregarMovibleColisionante((Enemigo)entidadCreada, siguienteID); 
                break;
            }
            
            case ConstanteEntidades.trampa:{
                entidadCreada = new Trampa(x,y,skinFactory.crearSkinTrampa(),nivel,direccion); 
                nivel.agregarEntidad(entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.pared:{
                entidadCreada = new Pared(x,y,skinFactory.crearSkinPared(),nivel, direccion);
                nivel.agregarEntidad(entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.paredDestructible:{
                entidadCreada = new ParedDestructible(x,y,skinFactory.crearSkinParedDestructible(),nivel, direccion); 
                nivel.agregarEntidad(entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.escalera:{
                entidadCreada = new Escalera(x,y,skinFactory.crearSkinEscalera(),nivel, direccion); 
                nivel.agregarEntidad(entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.sueloResbaladizo:{
                entidadCreada = new SueloResbaladizo(x,y,skinFactory.crearSkinSueloResbaladizo(),nivel, direccion); 
                nivel.agregarEntidad(entidadCreada, siguienteID);
                break;
            }

            case ConstanteEntidades.pocionAzul:{
                entidadCreada = new PocionAzul(x,y,skinFactory.crearSkinPocionAzul(),nivel); 
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarPowerUp((PowerUp) entidadCreada);
                break;
            }

            case ConstanteEntidades.pocionRoja:{
                entidadCreada = new PocionRoja(x,y,skinFactory.crearSkinPocionRoja(),nivel); 
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarPowerUp((PowerUp) entidadCreada);
                break;
            }

            case ConstanteEntidades.pocionVerde:{
                entidadCreada = new PocionVerde(x,y,skinFactory.crearSkinPocionVerde(),nivel); 
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarPowerUp((PowerUp) entidadCreada);
                break;
            }

            case ConstanteEntidades.fruta:{
                entidadCreada = new Fruta(x,y,skinFactory.crearSkinFruta(),nivel); 
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarPowerUp((PowerUp) entidadCreada);
                break;
            }

            case ConstanteEntidades.vidaExtra:{
                entidadCreada = new VidaExtra(x,y,skinFactory.crearSkinVidaExtra(),nivel); 
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarPowerUp((PowerUp) entidadCreada);
                break;
            }

            case ConstanteEntidades.plataformaQuebradiza:{
                entidadCreada = new PlataformaQuebradiza(x,y,skinFactory.crearSkinPlataformaQuebradiza(),nivel);
                nivel.agregarEntidad(entidadCreada, siguienteID); 
                break;
            }

            case ConstanteEntidades.plataformaEstatica:{
                entidadCreada = new PlataformaEstatica(x,y,skinFactory.crearSkinPlataformaEstatica(),nivel);
                nivel.agregarEntidad(entidadCreada, siguienteID); 
                break;
            }

            case ConstanteEntidades.plataformaMovil:{
                entidadCreada = new PlataformaMovil(x,y,skinFactory.crearSkinPlataformaMovible(),nivel);
                nivel.agregarEntidad(entidadCreada, siguienteID); 
                nivel.agregarMovibleColisionante((PlataformaMovil)entidadCreada, siguienteID); 
                break;
            }

            case ConstanteEntidades.bolaDeFuego:{
                entidadCreada = new BolaDeFuego(x,y,skinFactory.crearSkinBolaDeFuego(),nivel,direccion);
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante((Proyectil)entidadCreada, siguienteID);  
                break;
            }

            case ConstanteEntidades.llamarada:{
                entidadCreada = new Llamarada(x,y,skinFactory.crearSkinLlamarada(),nivel,direccion); 
                nivel.agregarEntidad(entidadCreada, siguienteID);
                nivel.agregarMovibleColisionante((Proyectil)entidadCreada, siguienteID); 
                break;
            }

            case ConstanteEntidades.bomba:{
                entidadCreada = new Bomba(x,y,skinFactory.crearSkinBomba(),nivel,direccion);
                nivel.agregarEntidad(entidadCreada, siguienteID); 
                nivel.agregarMovibleColisionante((Proyectil)entidadCreada, siguienteID); 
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
