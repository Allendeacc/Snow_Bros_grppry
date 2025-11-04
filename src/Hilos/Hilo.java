package Hilos;

public abstract class Hilo extends Thread{
    protected boolean durmiendo;
    protected boolean destruir;

    public Hilo(){
        destruir=false;
    }

    @Override
    public abstract void run();

    public void destruir(){
        destruir = true;
        if (durmiendo) {
            durmiendo = false; 
            synchronized (this) {
                notify(); //despertar hilo en caso de estar durmiendo
            }
        }
    }

    protected long obtenerTiempoRestante(double proximoIntervaloAccion){
        double tiempoRestante = proximoIntervaloAccion - System.nanoTime();
        tiempoRestante/=1000000;
        return (long) Math.max(tiempoRestante,0);
    }

    public void pausar(){ 
        durmiendo = true;
    }

    public void reanudar(){ 
        durmiendo = false;
    }
}
