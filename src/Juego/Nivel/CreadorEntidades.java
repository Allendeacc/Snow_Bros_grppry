package Juego.Nivel;

import Juego.Nivel.ConstanteEntidades;
import Entidades.Entidad;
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
import Entidades.PowerUps.Fruta;
import Entidades.PowerUps.PocionAzul;
import Entidades.PowerUps.PocionRoja;
import Entidades.PowerUps.PocionVerde;
import Entidades.PowerUps.VidaExtra;
import Entidades.Proyectiles.BolaDeFuego;
import Entidades.Proyectiles.Llamarada;
import Entidades.Proyectiles.Bomba;
import Factories.SkinFactory;

public class CreadorEntidades {

    private Nivel nivel; //si no conoce el nivel, no le puede decir al constructor de la entidad que nivel conoce
    private SkinFactory skinFactory;

    public CreadorEntidades(SkinFactory skinFactory){
        this.skinFactory = skinFactory;
    }

    public Entidad createEntity(char entidad, int x, int y,boolean direccion) {
        Entidad entidadCreada = null;
        switch (entidad) {
            case ConstanteEntidades.bro:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); break;}
            case ConstanteEntidades.bolaDeNieve:{entidadCreada = new BolaDeNieve(x,y,skinFactory.crearSkinBolaDeNieve(),nivel,direccion); break;}
            case ConstanteEntidades.demonioRojo:/* {entidadCreada = new DemonioRojo(x,y,skinFactory.crearSkinDemonioRojo(),nivel,direccion);
                nivel.agregarEntidad(entidadCreada);nivel.agregarEnemigo((Enemigo)entidadCreada); break;}*/
            case ConstanteEntidades.trollAmarillo:/*{entidadCreada = new Bro(x,y,skinFactory.crearSkinTrollAmarillo(),nivel,true);
                nivel.agregarEnemigo((Enemigo)entidadCreada); nivel.agregarEnemigoMatable(entidadCreada); break;} */
            case ConstanteEntidades.kamakichi:/*{entidadCreada = new Kamakichi(x,y,skinFactory.crearSkinKamakichi(),nivel,true);
                nivel.agregarEnemigo(entidadCreada); nivel.agregarEnemigoMatable(entidadCreada); break;}*/
            case ConstanteEntidades.moghera:/*{entidadCreada = new Moghera(x,y,skinFactory.crearSkinMoghera(),nivel,true);
                nivel.agregarEnemigo(entidadCreada); nivel.agregarEnemigoMatable(entidadCreada); break;}*/
            case ConstanteEntidades.ranaDeFuego:/*{entidadCreada = new RanaDeFuego(x,y,skinFactory.crearSkinRanaDeFuego(),nivel,true);
                nivel.agregarEnemigo(entidadCreada); nivel.agregarEnemigoMatable(entidadCreada); break;}*/
            case ConstanteEntidades.fantasma:/*{entidadCreada = new Fantasma(x,y,skinFactory.crearSkinFantasma(),nivel,true);
                nivel.agregarEnemigo(entidadCreada); break;}*/
            case ConstanteEntidades.calabaza:/*{entidadCreada = new Calabaza(x,y,skinFactory.crearSkinCalabaza(),nivel,true);//direccion derecha a todos los enemigos
                nivel.agregarEnemigo(entidadCreada); break;}*/
            case ConstanteEntidades.trampa:{entidadCreada = new Trampa(x,y,skinFactory.crearSkinTrampa(),nivel); break;}
            case ConstanteEntidades.pared:{entidadCreada = new Pared(x,y,skinFactory.crearSkinPared(),nivel); break;}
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
            case ConstanteEntidades.bolaDeFuego:{entidadCreada = new BolaDeFuego(x,y,skinFactory.crearSkinBolaDeFuego(),nivel,direccion); break;}
            case ConstanteEntidades.llamarada:{entidadCreada = new Llamarada(x,y,skinFactory.crearSkinLlamarada(),nivel,direccion); break;}
            case ConstanteEntidades.bomba:{entidadCreada = new Bomba(x,y,skinFactory.crearSkinBomba(),nivel,direccion); break;}
        }
        nivel.agregarEntidad(entidadCreada);
        return entidadCreada;
    }
}
