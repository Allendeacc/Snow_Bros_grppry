package Grafica;

import javax.swing.JButton;
import javax.swing.JLabel;

import Utilities.Pair;

public class PanelPantallaPuntaje extends PanelVista{

    private JLabel fondo;
    private Ranking[] ranking;
    private JButton botonVolverAlInicio;
    private JLabel informacion;

    public PanelPantallaPuntaje(ControladorVistas controladorVista) {
        super(controladorVista);
        setSize(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        setLayout(null);
        agregarImagenFondo();
        cargarRanking();    
    }

    private void cargarRanking(){
        ranking = new Ranking[]; 
        ranking[0] = new Ranking("Assets/rankings/clasico.json");
        ranking[1] = new Ranking("Assets/rankings/supervivencia.json");
        ranking[2] = new Ranking("Assets/rankings/contrarreloj.json");
        Pair<String, Integer>[] rankingClasico = ranking[0].getTopHighScore();
        Pair<String, Integer>[] rankingSupervivencia = ranking[0].getTopHighScore();
        Pair<String, Integer>[] rankingContrarreloj = ranking[0].getTopHighScore();
        informacion.setText("Ranking Clasico: \n"+
                            rankingClasico[0].getFirst()+" - "+rankingClasico[0].getSecond()+"\n"+
                            rankingClasico[1].getFirst()+" - "+rankingClasico[1].getSecond()+"\n"+
                            rankingClasico[2].getFirst()+" - "+rankingClasico[2].getSecond()+"\n"+
                            rankingClasico[3].getFirst()+" - "+rankingClasico[3].getSecond()+"\n"+
                            rankingClasico[4].getFirst()+" - "+rankingClasico[4].getSecond()+"\n"+
                            "Ranking Supervivencia: \n"+
                            rankingSupervivencia[0].getFirst()+" - "+rankingSupervivencia[0].getSecond()+"\n"+
                            rankingSupervivencia[1].getFirst()+" - "+rankingSupervivencia[1].getSecond()+"\n"+
                            rankingSupervivencia[2].getFirst()+" - "+rankingSupervivencia[2].getSecond()+"\n"+
                            rankingSupervivencia[3].getFirst()+" - "+rankingSupervivencia[3].getSecond()+"\n"+
                            rankingSupervivencia[4].getFirst()+" - "+rankingSupervivencia[4].getSecond()+"\n"+
                            "Ranking Contrarreloj: \n"+
                            rankingContrarreloj[0].getFirst()+" - "+rankingContrarreloj[0].getSecond()+"\n"+
                            rankingContrarreloj[1].getFirst()+" - "+rankingContrarreloj[1].getSecond()+"\n"+
                            rankingContrarreloj[2].getFirst()+" - "+rankingContrarreloj[2].getSecond()+"\n"+
                            rankingContrarreloj[3].getFirst()+" - "+rankingContrarreloj[3].getSecond()+"\n"+
                            rankingContrarreloj[4].getFirst()+" - "+rankingContrarreloj[4].getSecond()+"\n");
    }

}
