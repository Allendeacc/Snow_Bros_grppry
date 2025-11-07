package Observers;

public class ObserverEfectos extends ObserverGrafico{

    public ObserverEfectos(){
        super();
    }

    @Override
    public void actualizar() {
        if(isVisible()) setVisible(false);
        else setVisible(true);
    }
    
}
