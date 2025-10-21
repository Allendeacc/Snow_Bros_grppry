package Factories;

import Entidades.Skin;

public class Alternative1SkinFactory implements SkinFactory{
    String raiz;

    public Alternative1SkinFactory(){
        raiz = "src/Assets/img/dominioalternativo/";
    }

    @Override
    public Skin crearSkinDemonioRojo() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinTrollAmarillo(){
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinRanaDeFuego() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinFantasma() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinCalabaza() {
        Skin res = new Skin();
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
        return res;
    }

    @Override
    public Skin crearSkinBro() {
        Skin res = new Skin();

        res.setTexturas("static", new String[] {raiz+"bro/static_left.png"});
        return res;
    }

    @Override
    public Skin crearSkinBolaDeNieve() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinMoghera() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinKamakichi() {
        Skin res = new Skin();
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
        return res;
    }

    @Override
    public Skin crearSkinPocionRoja() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinPocionVerde() {
        Skin res = new Skin();
        return res;
    }

    @Override
    public Skin crearSkinFruta() {
        Skin res = new Skin();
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
        return res;
    }

    @Override
    public Skin crearSkinParedDestructible() {
        Skin res = new Skin();
        return res;
    }
}
