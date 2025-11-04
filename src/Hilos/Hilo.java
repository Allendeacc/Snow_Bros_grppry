package Hilos;

public abstract class Hilo extends Thread{
    protected boolean durmiendo;
    protected boolean destruir;

    public Hilo(){
        destruir=false;
    }

    @Override
    public abstract void run();
}
