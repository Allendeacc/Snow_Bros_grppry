package Factories;

import Entidades.Skin;

public class BaseSkinFactory implements SkinFactory{
    String raiz;

    public BaseSkinFactory(){
        raiz = "src/Assets/img/dominioclasico/";
    }

    private void setearTexturasCongelamiento(Skin res){ //ESTO ESTA HORRIBLE CORREGIR L'S Y R'S
        res.setTexturas("semi-frozen1-l", raiz+"congelamiento/congelado1.png");
        res.setTexturas("semi-frozen1-r", raiz+"congelamiento/congelado1.png");
        res.setTexturas("semi-frozen2-l", raiz+"congelamiento/congelado2.png");
        res.setTexturas("semi-frozen2-r", raiz+"congelamiento/congelado2.png");
        res.setTexturas("frozen-l", raiz+"congelamiento/congelado3.png");
        res.setTexturas("frozen-r", raiz+"congelamiento/congelado3.png");
    }

    // Bro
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
        res.setTexturas("spawning-l", raiz+"bro/spawning_left.gif");
        res.setTexturas("spawning-r", raiz+"bro/spawning_right.gif");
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
        res.setTexturas("static-l", raiz+"demonioRojo/demonio_dying.png");
        res.setTexturas("static-r", raiz+"demonioRojo/static_right.png");
        res.setTexturas("walking-l", raiz+"demonioRojo/walking_left.gif");
        res.setTexturas("walking-r", raiz+"demonioRojo/walking_right.gif");
        res.setTexturas("falling-l", raiz+"demonioRojo/falling_left.png");
        res.setTexturas("falling-r", raiz+"demonioRojo/falling_right.png");
        setearTexturasCongelamiento(res);
        return res;
    }

    @Override
    public Skin crearSkinTrollAmarillo(){
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"trollAmarillo/static_left.png");
        res.setTexturas("static-r", raiz+"trollAmarillo/static_right.png");
        res.setTexturas("walking-l", raiz+"trollAmarillo/walking_left.gif");
        res.setTexturas("walking-r", raiz+"trollAmarillo/walking_right.gif");
        res.setTexturas("jumping-r", raiz+"trollAmarillo/jumping_right.png");
        res.setTexturas("jumping-l", raiz+"trollAmarillo/jumping_left.png");
        res.setTexturas("falling-l", raiz+"trollAmarillo/falling_left.png");
        res.setTexturas("falling-r", raiz+"trollAmarillo/falling_right.png");
        setearTexturasCongelamiento(res);
        return res;
    }

    @Override
    public Skin crearSkinRanaDeFuego() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"ranaDeFuego/static_left.png");
        res.setTexturas("static-r", raiz+"ranaDeFuego/static_right.png");
        res.setTexturas("walking-l", raiz+"ranaDeFuego/walking_left.gif");
        res.setTexturas("walking-r", raiz+"ranaDeFuego/walking_right.gif");
        res.setTexturas("falling-l", raiz+"ranaDeFuego/falling_left.png");
        res.setTexturas("falling-r", raiz+"ranaDeFuego/falling_right.png");
        res.setTexturas("attacking-l", raiz+"ranaDeFuego/attacking_left.gif");
        res.setTexturas("attacking-r", raiz+"ranaDeFuego/attacking_right.gif");
        setearTexturasCongelamiento(res);
        return res;
    }

    @Override
    public Skin crearSkinFantasma() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"fantasma/static_left.png");
        res.setTexturas("static-r", raiz+"fantasma/static_right.png");
        res.setTexturas("walking-l", raiz+"fantasma/walking_left.gif");
        res.setTexturas("walking-r", raiz+"fantasma/walking_right.gif");
        return res;
    }

    @Override
    public Skin crearSkinCalabaza() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"calabaza/static_left.png");
        res.setTexturas("static-r", raiz+"calabaza/static_right.png");
        res.setTexturas("walking-l", raiz+"calabaza/walking_left.gif");
        res.setTexturas("walking-r", raiz+"calabaza/walking_right.gif");
        res.setTexturas("attacking-l", raiz+"calabaza/attacking_left.png");
        res.setTexturas("attacking-r", raiz+"calabaza/attacking_right.png");
        res.setTexturas("falling-l", raiz+"calabaza/falling_left.png");
        res.setTexturas("falling-r", raiz+"calabaza/falling_right.png");
        res.setTexturas("jumping-l", raiz+"calabaza/jumping_left.png");
        res.setTexturas("jumping-r", raiz+"calabaza/jumping_right.png");
        return res;
    }


    // Jefes
    @Override
    public Skin crearSkinMoghera() {
        Skin res = new Skin();
        res.setTexturas("static-l", raiz+"moghera/static_left.png");
        res.setTexturas("static-r", raiz+"moghera/static_right.png");
        res.setTexturas("walking-l", raiz+"moghera/walking_left.gif");
        res.setTexturas("walking-r", raiz+"moghera/walking_right.gif");
        res.setTexturas("jumping-l", raiz+"moghera/jumping_left.png");
        res.setTexturas("jumping-r", raiz+"moghera/jumping_right.png");
        res.setTexturas("falling-l", raiz+"moghera/jumping_left.png");
        res.setTexturas("falling-r", raiz+"moghera/jumping_right.png");
        res.setTexturas("attacking-l", raiz+"moghera/attacking_left.png");
        res.setTexturas("attacking-r", raiz+"moghera/attacking_right.png");
        res.setTexturas("stunned-l", raiz+"moghera/stunned_left.png");
        res.setTexturas("stunned-r", raiz+"moghera/stunned_right.png");
        res.setTexturas("dying-l", raiz+"moghera/dying_left.gif");
        res.setTexturas("dying-r", raiz+"moghera/dying_right.gif");
        setearTexturasCongelamiento(res);
        return res;
    }

    @Override
    public Skin crearSkinKamakichi() {
        Skin res = new Skin();
        res.setTexturas("static-u",raiz+"kamakichi/static.png");
        res.setTexturas("static-d",raiz+"kamakichi/static.png");
        res.setTexturas("walking-u",raiz+"kamakichi/static.png");
        res.setTexturas("walking-d",raiz+"kamakichi/static.png");
        res.setTexturas("attacking-u",raiz+"kamakichi/attacking.png");
        res.setTexturas("attacking-d",raiz+"kamakichi/attacking.png");
        res.setTexturas("dying-u",raiz+"kamakichi/attacking.png");
        res.setTexturas("dying-d",raiz+"kamakichi/attacking.png");
        setearTexturasCongelamiento(res);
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
        res.setTexturas("static-r", raiz+"llamarada/static_right.png");
        return res;
    }

    @Override
    public Skin crearSkinBomba() {
        Skin res = new Skin();
        res.setTexturas("static-l",raiz+"kamakichi/static.png");
        res.setTexturas("static-r",raiz+"kamakichi/static.png");
        res.setTexturas("dying", raiz+"bomba/explosion.png");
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
        res.setTexturas("static-l",raiz+"sueloResbaladizo/sueloResbaladizo.png");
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
