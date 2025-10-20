package Juego.Nivel;

public class Piso {
    private char[][] mapa;

    public Piso(){
        mapa= new char[][] {{' '}};
    }

    public void setMapa(char[][] mapa){
        this.mapa= mapa;
    }

    public char[][] getMapa(){
        return mapa;
    }


}
