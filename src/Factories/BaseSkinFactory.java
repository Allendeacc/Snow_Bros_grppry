package Factories;

import Entidades.Skin;

public class BaseSkinFactory implements SkinFactory{
    String raiz;

    public BaseSkinFactory(){
        raiz = "Assets/img/dominioclasico/";
    }

    @Override
    public Skin crearSkinDemonioRojo() {
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"demonioRojo/static_left.png"});
        res.setTexturas("static-c", new String[] {
            raiz+"congelamiento/congelado1.png",
            raiz+"congelamiento/congelado2.png",
            raiz+"congelamiento/congelado3.png",
        });
        return res;
    }

    @Override
    public Skin crearSkinTrollAmarillo(){
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"trollAmarillo/static_left.png"});
        res.setTexturas("static-r", new String[] {raiz+"trollAmarillo/static-right.png"});
        return res;
    }

    @Override
    public Skin crearSkinRanaDeFuego() {
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"ranaDeFuego/static_left.png"});
        res.setTexturas("static-r", new String[] {raiz+"ranaDeFuego/static_right.png"});
        return res;
    }

    @Override
    public Skin crearSkinFantasma() {
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"fantasma/static_left.png"});
        res.setTexturas("static-r", new String[] {raiz+"fantasma/static_right.png"});
        return res;
    }

    @Override
    public Skin crearSkinCalabaza() {
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"calabaza/static_left.png"});
        res.setTexturas("static-r", new String[] {raiz+"calabaza/static_right.png"});
        return res;
    }

    @Override
    public Skin crearSkinLlamarada() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinBomba() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinBolaDeFuego() {
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"bolaDeFuego/static_left.png"});
        res.setTexturas("static-r", new String[] {raiz+"bolaDeFuego/static_right.png"});
        return res;
    }

    @Override
    public Skin crearSkinBro() {
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"bro/static_left.png"});
        res.setTexturas("static-r", new String[] {raiz+"bro/static_right.png"});
        return res;
    }

    @Override
    public Skin crearSkinBolaDeNieve() {
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"boladenieve/static_left.png"});
        return res;
    }

    @Override
    public Skin crearSkinMoghera() {
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"moghera/static_left.png"});
        res.setTexturas("static-r", new String[] {raiz+"moghera/static_right.png"});
        return res;
    }

    @Override
    public Skin crearSkinKamakichi() {
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"kamakichi/static.png"});
        return res;
    }

    @Override
    public Skin crearSkinPlataformaMovible() {
        Skin res = new Skin();
        return res;
        
    }

    @Override
    public Skin crearSkinPlataformaEstatica() {
        Skin res = new Skin();

        res.setTexturas("static-l", new String[] {
            raiz+"plataformaEstatica/plataforma1.png", 
            raiz+"plataformaEstatica/plataforma2.png",
            raiz+"plataformaEstatica/plataforma3.png",
            raiz+"plataformaEstatica/plataforma4.png"
        });

        return res;
        
    }

    @Override
    public Skin crearSkinPlataformaQuebradiza() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinEscalera() {
        Skin res = new Skin();
        return res;
        
    }

    @Override
    public Skin crearSkinPocionAzul() {
        Skin res = new Skin();
        res.setTexturas("static", new String[] {raiz+"poweUps/pocionAzul.png"});
        return res;
    }

    @Override
    public Skin crearSkinPocionRoja() {
        Skin res = new Skin();
        res.setTexturas("static", new String[] {raiz+"poweUps/pocionRoja.png"});
        return res;
    }

    @Override
    public Skin crearSkinPocionVerde() {
        Skin res = new Skin();
        res.setTexturas("static", new String[] {raiz+"poweUps/pocionVerde.png"});
        return res;
    }

    @Override
    public Skin crearSkinFruta() {
        Skin res = new Skin();
        res.setTexturas("static", new String[] {raiz+"poweUps/fruta.png"});
        return res;
    }

    @Override
    public Skin crearSkinVidaExtra() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinSueloResbaladizo() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinTrampa() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinPared() {
        Skin res = new Skin();
        res.setTexturas("static-l", new String[] {raiz+"pared/pared1.png"});
        return res;
    }

    @Override
    public Skin crearSkinParedDestructible() {
        Skin res = new Skin();
        return res;
    }

}
