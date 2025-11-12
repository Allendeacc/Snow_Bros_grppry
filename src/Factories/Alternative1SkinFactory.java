package Factories;

import Entidades.Skin;

public class Alternative1SkinFactory implements SkinFactory{
    String raiz;

    public Alternative1SkinFactory(){
        raiz = "src/Assets/img/dominioAlternativo/";
    }

    public Skin crearSkinBro() {
        Skin res = new Skin(raiz,"bro_magoDeHielo/");
        return res;
    }

    public Skin crearSkinBolaDeNieve() {
        Skin res = new Skin(raiz, "bolaDeNieve/");
        return res;
    }   

    public Skin crearSkinDemonioRojo() {
        Skin res = new Skin(raiz, "demonioRojo_caballero/");
        return res;
    }

    public Skin crearSkinTrollAmarillo(){
        Skin res = new Skin(raiz, "trollAmarillo_montaPuercos/");
        return res;
    }

    public Skin crearSkinRanaDeFuego() {
        Skin res = new Skin(raiz, "ranaDeFuego_magoDeFuego/");
        return res;
    }

    public Skin crearSkinFantasma() {
        Skin res = new Skin(raiz, "fantasma_murcielago/");;
        return res;
    }

    public Skin crearSkinCalabaza() {
        Skin res = new Skin(raiz, "calabaza_brujaNocturna/");
        return res;
    }

    public Skin crearSkinMoghera() {
        Skin res = new Skin(raiz, "moghera_giganteNoble/");
        return res;
    }

    public Skin crearSkinKamakichi() {
        Skin res = new Skin(raiz, "kamakichi_horno/");
        return res;
    }

    public Skin crearSkinBolaDeFuego() {
        Skin res = new Skin(raiz, "bolaDeFuego/");
        return res;
    }

    public Skin crearSkinLlamarada() {
        Skin res = new Skin(raiz, "llamarada_balasDeCanion/");
        return res;
    }

    public Skin crearSkinBomba() {
        Skin res = new Skin(raiz, "bomba_espirituDeFuego/");
        return res;
    }

    public Skin crearSkinPocionAzul() {
        Skin res = new Skin(raiz, "pocionAzul_furia/");
        return res;
    }

    public Skin crearSkinPocionRoja() {
        Skin res = new Skin(raiz, "pocionRoja_veneno/");
        return res;
    }

    public Skin crearSkinPocionVerde() {
        Skin res = new Skin(raiz, "pocionVerde_congelar/");
        return res;
    }

    public Skin crearSkinFruta() {
        Skin res = new Skin(raiz, "fruta_moneda/");
        return res;
    }

    public Skin crearSkinVidaExtra() {
        Skin res = new Skin(raiz, "vidaExtra_corazon/");
        return res;
    }

    public Skin crearSkinPlataformaEstatica() {
        Skin res = new Skin(raiz, "plataformaEstatica/");
        return res;
    }

    public Skin crearSkinPlataformaMovible() {
        Skin res = new Skin(raiz, "plataformaMovil/");
        return res;
    }

    public Skin crearSkinPlataformaQuebradiza() {
        Skin res = new Skin(raiz, "plataformaQuebradiza/");
        return res;
    }
    
    public Skin crearSkinPared() {
        Skin res = new Skin(raiz, "pared/");
        return res;
    }
    
    public Skin crearSkinEscalera() {
        Skin res = new Skin(raiz, "escalera/");
        return res;
    }

    public Skin crearSkinSueloResbaladizo() {
        Skin res = new Skin(raiz, "sueloresbaladizo/");
        return res;
    }

    public Skin crearSkinTrampa() {
        Skin res = new Skin(raiz, "trampa/");
        return res;
    }

    public Skin crearSkinParedDestructible() {
        Skin res = new Skin(raiz, "paredDestructible/");
        return res;
    }
}
