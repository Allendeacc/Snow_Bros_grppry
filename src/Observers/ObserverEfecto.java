package Observers;

public class ObserverEfecto extends ObserverGrafico{

    public ObserverEfecto(){
        super();
    }

    @Override
    public void actualizar() {
        if(isVisible()) setVisible(false);
        else setVisible(true);
    }
    
}
