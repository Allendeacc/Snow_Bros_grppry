package Grafica;

import javax.swing.JPanel;

public abstract class PanelVista extends JPanel{
    protected ControladorVistas controladorVista;

    protected PanelVista(ControladorVistas controladorVista){
        this.controladorVista = controladorVista;
    }
}
