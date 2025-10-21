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

public class CreadorEntidades {

    private Nivel nivel; //si no conoce el nivel, no le puede decir al constructor de la entidad que nivel conoce
    private SkinFactory skinFactory;

    public CreadorEntidades(SkinFactory skinFactory){
        this.skinFactory = skinFactory;
    }

    public void setNivel(Nivel nivel){
        this.nivel = nivel;
    }

    public Entidad createEntity(char entidad, int x, int y) {
        Entidad entidadCreada = null;
        switch (entidad) {
            case ConstanteEntidades.bro:{
                entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); 
                nivel.setBro((Bro)entidadCreada);
                break;
            }
            case ConstanteEntidades.bolaDeNieve:{
                entidadCreada = new BolaDeNieve(x,y,skinFactory.crearSkinBolaDeNieve(),nivel); 
                break;
            }
            case ConstanteEntidades.demonioRojo:{
                entidadCreada = new DemonioRojo(x,y,skinFactory.crearSkinDemonioRojo(),nivel);
                nivel.agregarEnemigo((Enemigo)entidadCreada);
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada); 
                break;
            }
            case ConstanteEntidades.trollAmarillo:{
                entidadCreada = new TrollAmarillo(x,y,skinFactory.crearSkinTrollAmarillo(),nivel);
                nivel.agregarEnemigo((Enemigo)entidadCreada); 
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada);
                break;
            } 
            
            case ConstanteEntidades.kamakichi:{
                entidadCreada = new Kamakichi(x,y,skinFactory.crearSkinKamakichi(),nivel);
                nivel.agregarEnemigo((Enemigo)entidadCreada); 
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada);
                break;
            }

            case ConstanteEntidades.moghera:{entidadCreada = new Moghera(x,y,skinFactory.crearSkinMoghera(),nivel);
                nivel.agregarEnemigo((Enemigo)entidadCreada); 
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada);
                break;
            }

            case ConstanteEntidades.ranaDeFuego:{
                entidadCreada = new RanaDeFuego(x,y,skinFactory.crearSkinRanaDeFuego(),nivel);
                nivel.agregarEnemigo((Enemigo)entidadCreada); 
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada); 
                break;
            }

            case ConstanteEntidades.fantasma:{
                entidadCreada = new Fantasma(x,y,skinFactory.crearSkinFantasma(),nivel);
                nivel.agregarEnemigo((Enemigo)entidadCreada); 
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada);
                break;
            }

            case ConstanteEntidades.calabaza:{
                entidadCreada = new Calabaza(x,y,skinFactory.crearSkinCalabaza(),nivel);
                nivel.agregarEnemigo((Enemigo)entidadCreada); 
                nivel.agregarEnemigoMatable((Enemigo)entidadCreada);
                break;
            }
            
            case ConstanteEntidades.trampa:{entidadCreada = new Trampa(x,y,skinFactory.crearSkinTrampa(),nivel); break;}
            case ConstanteEntidades.pared:{
                entidadCreada = new Pared(x,y,skinFactory.crearSkinPared(),nivel);
                break;
            }
            case ConstanteEntidades.paredDestructible:{entidadCreada = new ParedDestructible(x,y,skinFactory.crearSkinParedDestructible(),nivel); break;}
            case ConstanteEntidades.escalera:{entidadCreada = new Escalera(x,y,skinFactory.crearSkinEscalera(),nivel); break;}
            case ConstanteEntidades.sueloResbaladizo:{entidadCreada = new SueloResbaladizo(x,y,skinFactory.crearSkinSueloResbaladizo(),nivel); break;}
            case ConstanteEntidades.pocionAzul:{entidadCreada = new PocionAzul(x,y,skinFactory.crearSkinPocionAzul(),nivel); break;}
            case ConstanteEntidades.pocionRoja:{entidadCreada = new PocionRoja(x,y,skinFactory.crearSkinPocionRoja(),nivel); break;}
            case ConstanteEntidades.pocionVerde:{entidadCreada = new PocionVerde(x,y,skinFactory.crearSkinPocionVerde(),nivel); break;}
            case ConstanteEntidades.fruta:{entidadCreada = new Fruta(x,y,skinFactory.crearSkinFruta(),nivel); break;}
            case ConstanteEntidades.vidaExtra:{entidadCreada = new VidaExtra(x,y,skinFactory.crearSkinVidaExtra(),nivel); break;}
            case ConstanteEntidades.plataformaQuebradiza:{entidadCreada = new PlataformaQuebradiza(x,y,skinFactory.crearSkinPlataformaQuebradiza(),nivel); break;}
            case ConstanteEntidades.plataformaEstatica:{entidadCreada = new PlataformaEstatica(x,y,skinFactory.crearSkinPlataformaEstatica(),nivel); break;}
            case ConstanteEntidades.plataformaMovil:{entidadCreada = new PlataformaMovil(x,y,skinFactory.crearSkinPlataformaMovible(),nivel); break;}
            case ConstanteEntidades.bolaDeFuego:{entidadCreada = new BolaDeFuego(x,y,skinFactory.crearSkinBolaDeFuego(),nivel); break;}
            case ConstanteEntidades.llamarada:{entidadCreada = new Llamarada(x,y,skinFactory.crearSkinLlamarada(),nivel); break;}
            case ConstanteEntidades.bomba:{entidadCreada = new Bomba(x,y,skinFactory.crearSkinBomba(),nivel); break;}
        }
        nivel.agregarEntidad(entidadCreada);
        return entidadCreada;
    }
}
