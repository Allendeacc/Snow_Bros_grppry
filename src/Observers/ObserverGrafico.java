package Observers;

import javax.swing.JLabel;

public abstract class ObserverGrafico extends JLabel implements Observer{

    boolean eliminado;

    public ObserverGrafico(){
        super();
        eliminado= false;
    }
}
