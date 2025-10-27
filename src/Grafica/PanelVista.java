package Grafica;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

public abstract class PanelVista extends JPanel{
    protected ControladorVistas controladorVista;

    protected PanelVista(ControladorVistas controladorVista){
        this.controladorVista = controladorVista;
        this.setBackground(Color.BLACK);
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));

    }
}
