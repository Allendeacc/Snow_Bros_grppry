package Factories;

import Entidades.Skin;

public class Alternative1SkinFactory implements SkinFactory{
    String raiz;

    public Alternative1SkinFactory(){
        raiz = "src/Assets/img/dominioAlternativo/";
    }

    //enemigos
    @Override
    public Skin crearSkinDemonioRojo() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"esqueleto/static_left.png");
        res.setTexturas("static-r", raiz+"esqueleto/static_right.png");
        res.setTexturas("walking-l", raiz+"esqueleto/walking_left.gif");
        res.setTexturas("walking-r", raiz+"esqueleto/walking_right.gif");
        // TODO: res.setTexturas("congelado", raiz+"congelamiento/congelado1.png");
        return res;
    }

    @Override
    public Skin crearSkinTrollAmarillo(){
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"caballero/static_left.png");
        res.setTexturas("static-r", raiz+"caballero/static_right.png");
        res.setTexturas("walking-l", raiz+"caballero/walking_left.gif");
        res.setTexturas("walking-r", raiz+"caballero/walking_right.gif");
        res.setTexturas("jumping-r", raiz+"caballero/static_right.png");
        res.setTexturas("jumping-l", raiz+"caballero/static_left.png");
        res.setTexturas("falling-l", raiz+"caballero/static_left.png");
        res.setTexturas("falling-r", raiz+"caballero/static_right.png");
        return res;
    }

    @Override
    public Skin crearSkinRanaDeFuego() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"miniPekka/static_left.png");
        res.setTexturas("static-r", raiz+"miniPekka/static_right.png");
        res.setTexturas("walking-l", raiz+"miniPekka/walking_left.gif");
        res.setTexturas("walking-r", raiz+"miniPekka/walking_right.gif");
        return res;
    }

    @Override
    public Skin crearSkinFantasma() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"esbirroblanco/static_left.png");
        res.setTexturas("static-r", raiz+"esbirroblanco/static_right.png");
        res.setTexturas("walking-l", raiz+"esbirroblanco/walking_left.gif");
        res.setTexturas("walking-r", raiz+"esbirroblanco/walking_right.gif");
        return res;
    }

    @Override
    public Skin crearSkinCalabaza() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"esbirro/static_left.png");
        res.setTexturas("static-r", raiz+"esbirro/static_right.png");
        res.setTexturas("walking-l", raiz+"esbirro/walking_left.gif");
        res.setTexturas("walking-r", raiz+"esbirro/walking_right.gif");
        return res;
    }

    //proyectiles
    @Override
    public Skin crearSkinLlamarada() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"llamarada/static_left.png");
        res.setTexturas("static-r", raiz+"llamarada/static_right.png");
        return res;
    }

    @Override
    public Skin crearSkinBomba() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"bolaDeFuego/static_left.png");
        res.setTexturas("static-r", raiz+"bolaDeFuego/static_right.png");
        return res;
    }

    @Override
    public Skin crearSkinBolaDeFuego() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"bolaDeFuego/static_left.png");
        res.setTexturas("static-r", raiz+"bolaDeFuego/static_right.png");
        return res;
    }

    //bro
    @Override
    public Skin crearSkinBro() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"bro/static_left.png");
        res.setTexturas("static-r", raiz+"bro/static_right.png");
        res.setTexturas("walking-l", raiz+"bro/walking_left.gif");
        res.setTexturas("walking-r", raiz+"bro/walking_right.gif");
        res.setTexturas("attacking-l", raiz+"bro/attacking_left.gif");
        res.setTexturas("attacking-r", raiz+"bro/attacking_right.gif");
        res.setTexturas("jumping-l", raiz+"bro/jumping_left.gif");
        res.setTexturas("jumping-r", raiz+"bro/jumping_right.gif");
        res.setTexturas("falling-l", raiz+"bro/jumping_left_1.png");
        res.setTexturas("falling-r", raiz+"bro/jumping_right_1.png");
        res.setTexturas("spawning-l", raiz+"bro/spawning_left.gif"); //TODO: hacer animacion de spawn y ponerla
        res.setTexturas("spawning-r", raiz+"bro/spawning_right.gif"); //TODO: hacer animacion de spawn y ponerla
        return res;
    }

    //bola de nieve
    @Override
    public Skin crearSkinBolaDeNieve() {
        Skin res = new Skin();
        res.setTexturas("static-l",raiz+"boladenieve/snowball_left.gif");
        res.setTexturas("static-r",raiz+"boladenieve/snowball_right.gif");
        return res;
    }

    //jefes
    @Override
    public Skin crearSkinMoghera() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"moghera/static_left.png");
        res.setTexturas("static-r", raiz+"moghera/static_right.png");
        return res;
    }

    @Override
    public Skin crearSkinKamakichi() {
        Skin res = new Skin();
        res.setTexturas("static-l",raiz+"kamakichi/static.png");
        return res;
    }

     // PowerUps
    @Override
    public Skin crearSkinPocionAzul() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"powerUps/pocion_azul.png");
        return res;
    }

    @Override
    public Skin crearSkinPocionRoja() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"powerUps/pocion_roja.png");
        return res;
    }

    @Override
    public Skin crearSkinPocionVerde() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"powerUps/pocion_verde.png");
        return res;
    }

    @Override
    public Skin crearSkinFruta() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"powerUps/fruta.png");
        return res;
    }

    @Override
    public Skin crearSkinVidaExtra() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"powerUps/vida_extra.png");
        return res;
    }


    // Plataformas
    @Override
    public Skin crearSkinPlataformaEstatica() {
        Skin res = new Skin();
        res.setTexturas("static-l",raiz+"plataformaEstatica/plataformaEstatica1.png"); // TODO implementar static-u 
        res.setTexturas("static-u",raiz+"plataformaEstatica/plataformaEstatica2.png");
        res.setTexturas("static-r",raiz+"plataformaEstatica/plataformaEstatica3.png");
        return res;
    }

    @Override
    public Skin crearSkinPlataformaMovible() {
        Skin res = new Skin();
        res.setTexturas("static-u",raiz+"plataformaMovible/plataformaMovible.png");
        return res;
    }

    @Override
    public Skin crearSkinPlataformaQuebradiza() {
        Skin res = new Skin();
        res.setTexturas("static-u",raiz+"plataformaQuebradiza/plataformaQuebradiza1.png");
        res.setTexturas("static-l",raiz+"plataformaQuebradiza/plataformaQuebradiza2.png");
        res.setTexturas("static-r",raiz+"plataformaQuebradiza/plataformaQuebradiza3.png");
        return res;
    }


    // Obstaculos
    @Override
    public Skin crearSkinPared() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"pared/pared.png");
        return res;
    }

    @Override
    public Skin crearSkinEscalera() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"escalera/escalera.png");
        return res;
    }

    @Override
    public Skin crearSkinSueloResbaladizo() {
        Skin res = new Skin();
        res.setTexturas("static-u",raiz+"sueloResbaladizo/sueloResbaladizo.png");
        return res;
    }

    @Override
    public Skin crearSkinTrampa() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"trampa/trampa.png");
        return res;
    }

    @Override
    public Skin crearSkinParedDestructible() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"paredDestructible/paredDestructible.png");
        return res;
    }
}
