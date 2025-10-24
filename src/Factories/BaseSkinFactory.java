package Factories;

import Entidades.Skin;

public class BaseSkinFactory implements SkinFactory{
    String raiz;

    public BaseSkinFactory(){
        raiz = "src/Assets/img/dominioclasico/";
    }


    // Bro
    @Override
    public Skin crearSkinBro() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"bro/static_left.png");
        res.setTexturas("static-r", raiz+"bro/static_left.png");
        res.setTexturas("walking-l", raiz+"bro/walking_left.gif");
        res.setTexturas("walking-r", raiz+"bro/walking_right.gif");
        res.setTexturas("attacking-l", raiz+"bro/attacking_left.gif");
        res.setTexturas("attacking-r", raiz+"bro/attacking_right.gif");
        res.setTexturas("jumping-l-u", raiz+"bro/jumping_left.png");
        res.setTexturas("jumping-r-u", raiz+"bro/jumping_right.png");
        res.setTexturas("falling-l-d", raiz+"bro/jumping_left.png");
        res.setTexturas("falling-r-d", raiz+"bro/jumping_right.png");
        return res;
    }


    // BolaDeNieve
    @Override
    public Skin crearSkinBolaDeNieve() {
        Skin res = new Skin();
        res.setTexturas("static-l",raiz+"boladenieve/snowball_left.gif");
        res.setTexturas("static-r",raiz+"boladenieve/snowball_right.gif");
        return res;
    }   


    // Enemigos
    @Override
    public Skin crearSkinDemonioRojo() {
        Skin res = new Skin();
        res.setTexturas("static", raiz+"demonioRojo/static_left.png");
        res.setTexturas("congelado", raiz+"congelamiento/congelado1.png");
        return res;
    }

    @Override
    public Skin crearSkinTrollAmarillo(){
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"trollAmarillo/static_left.png");
        res.setTexturas("static-r", raiz+"trollAmarillo/static_right.png");
        res.setTexturas("walking-l", raiz+"trollAmarillo/walking_left.gif");
        res.setTexturas("walking-r", raiz+"trollAmarillo/walking_right.gif");
        res.setTexturas("jumping-r", raiz+"trollAmarillo/jumping_right1.png");
        res.setTexturas("jumping-l", raiz+"trollAmarillo/jumping_left1.png");
        return res;
    }

    @Override
    public Skin crearSkinRanaDeFuego() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"ranaDeFuego/static_left.png");
        res.setTexturas("static-r", raiz+"ranaDeFuego/static_right.png");
        return res;
    }

    @Override
    public Skin crearSkinFantasma() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"fantasma/static_left.png");
        res.setTexturas("static-r", raiz+"fantasma/static_right.png");
        return res;
    }

    @Override
    public Skin crearSkinCalabaza() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"calabaza/static_left.png");
        res.setTexturas("static-r", raiz+"calabaza/static_right.png");
        return res;
    }


    // Jefes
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


    // Proyectiles
    @Override
    public Skin crearSkinBolaDeFuego() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"bolaDeFuego/static_left.png");
        res.setTexturas("static-r", raiz+"bolaDeFuego/static_right.png");
        return res;
    }

    @Override
    public Skin crearSkinLlamarada() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"llamarada/static_left.png");
        res.setTexturas("static-r", raiz+"llamarada/static-right.png");
        return res;
    }

    @Override
    public Skin crearSkinBomba() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"bomba/static_left.png");
        res.setTexturas("static-r", raiz+"bomba/static-right.png");
        res.setTexturas("explosion", raiz+"bomba/explosion.png");
        return res;
    }


    // PowerUps
    @Override
    public Skin crearSkinPocionAzul() {
        Skin res = new Skin();
        res.setTexturas("static", raiz+"poweUps/pocionAzul.png");
        return res;
    }

    @Override
    public Skin crearSkinPocionRoja() {
        Skin res = new Skin();
        res.setTexturas("static", raiz+"poweUps/pocionRoja.png");
        return res;
    }

    @Override
    public Skin crearSkinPocionVerde() {
        Skin res = new Skin();
        res.setTexturas("static", raiz+"poweUps/pocionVerde.png");
        return res;
    }

    @Override
    public Skin crearSkinFruta() {
        Skin res = new Skin();
        res.setTexturas("static", raiz+"poweUps/fruta.png");
        return res;
    }

    @Override
    public Skin crearSkinVidaExtra() {
        Skin res = new Skin();
        res.setTexturas("static", raiz+"poweUps/vidaExtra.png");
        return res;
    }


    // Plataformas
    @Override
    public Skin crearSkinPlataformaEstatica() {
        Skin res = new Skin();
        res.setTexturas("static-l",raiz+"plataformaEstatica/plataforma1.png");
        return res;
        
    }

    @Override
    public Skin crearSkinPlataformaMovible() {
        Skin res = new Skin();
        //TODO
        return res;
    }

    @Override
    public Skin crearSkinPlataformaQuebradiza() {
        Skin res = new Skin();
        //TODO
        return res;
    }


    // Obstaculos
    @Override
    public Skin crearSkinPared() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"pared/pared1.png");
        return res;
    }

    @Override
    public Skin crearSkinEscalera() {
        Skin res = new Skin();
        //TODO
        return res;
    }

    @Override
    public Skin crearSkinSueloResbaladizo() {
        Skin res = new Skin();
        //TODO
        return res;
    }

    @Override
    public Skin crearSkinTrampa() {
        Skin res = new Skin();
        //TODO
        return res;
    }

    @Override
    public Skin crearSkinParedDestructible() {
        Skin res = new Skin();
        //TODO
        return res;
    }

}
