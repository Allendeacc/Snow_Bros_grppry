package Factories;

import Entidades.Skin;

public class BaseSkinFactory implements SkinFactory{
    String raiz;

    public BaseSkinFactory(){
        raiz = "src/Assets/img/dominioclasico/";
    }

    @Override
    public Skin crearSkinDemonioRojo() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinTrollAmarillo(){
        //TODO
        return null;
    }

    @Override
    public Skin crearSkinRanaDeFuego() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinFantasma() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinCalabaza() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinLlamarada() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinBomba() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinBolaDeFuego() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinBro() {
        Skin res = new Skin();

        res.setTexturas("static", new String[] {raiz+"bro/static_left.png"});
        return res;
    }

    @Override
    public Skin crearSkinBolaDeNieve() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinMoghera() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinKamakichi() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinPlataformaMovible() {
        // TODO Auto-generated method stub
        return null;
        
    }

    @Override
    public Skin crearSkinPlataformaEstatica() {
        // TODO Auto-generated method stub
        return null;
        
    }

    @Override
    public Skin crearSkinPlataformaQuebradiza() {
        // TODO Auto-generated method stub
        return null;
        
    }

    @Override
    public Skin crearSkinEscalera() {
        // TODO Auto-generated method stub
        return null;
        
    }

    @Override
    public Skin crearSkinPocionAzul() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinPocionRoja() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinPocionVerde() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinFruta() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinVidaExtra() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinSueloResbaladizo() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinTrampa() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinPared() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Skin crearSkinParedDestructible() {
        // TODO Auto-generated method stub
        return null;
    }

}
