package Utilities;

public class Pair<T1, T2> {
    private T1 primerElemento;
    private T2 segundoElemento;

    public Pair(T1 primerElem, T2 segundoElem){
        primerElemento = primerElem;
        segundoElemento = segundoElem;
    }

    public void setFirst(T1 elem){primerElemento = elem;}

    public void setSecond(T2 elem){segundoElemento = elem;}

    public T1 getFirst(){return primerElemento;}

    public T2 getSecond(){return segundoElemento;} 

    public Pair<T1,T2> clonePair(){return new Pair<>(primerElemento, segundoElemento);}

    @Override
    public String toString(){return "<"+primerElemento+","+segundoElemento+">";}
}
