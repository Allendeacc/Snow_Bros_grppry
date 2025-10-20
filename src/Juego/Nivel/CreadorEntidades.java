package Juego.Nivel;

import Juego.Nivel.ConstanteEntidades;
import Entidades.Entidad;
import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.Enemigo;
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
            case ConstanteEntidades.bro:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.bolaDeNieve:{entidadCreada = new BolaDeNieve(x,y,skinFactory.crearSkinBolaDeNieve(),nivel,direccion); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.demonioRojo:/*TODO {entidadCreada = new DemonioRojo(x,y,skinFactory.crearSkinDemonioRojo(),nivel,direccion);
                nivel.agregarEntidad(entidadCreada);nivel.agregarEnemigo((Enemigo)entidadCreada); break;}*/
            case ConstanteEntidades.trollAmarillo:/*TODO {entidadCreada = new Bro(x,y,skinFactory.crearSkinTrollAmarillo(),nivel);
                nivel.agregarEntidad(entidadCreada); nivel.agregarEnemigo((Enemigo)entidadCreada); break;} */ 
            case ConstanteEntidades.kamakichi:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.moghera:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.ranaDeFuego:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.fantasma:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.calabaza:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.trampa:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.pared:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.paredDestructible:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.escalera:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.sueloResbaladizo:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.pocionAzul:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.pocionRoja:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.pocionVerde:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.fruta:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.vidaExtra:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.plataformaQuebradiza:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.plataformaEstatica:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.plataformaMovil:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.bolaDeFuego:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.llamarada:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
            case ConstanteEntidades.bomba:{entidadCreada = new Bro(x,y,skinFactory.crearSkinBro(),nivel); nivel.agregarEntidad(entidadCreada); break;}
        }
        return entidadCreada;
    }//falta terminar, aun asi los enemigos no extienden de Entidad entonces no les puedo pasar Skin ni direccion
    //Luego de los TODO no termine de implementar pero es analogo a Bro y BolaDeNieve
}
