package Grafica;

import Entidades.Entidad;
import Juego.Jugador;
import Observers.Observer;
import Observers.ObserverEntidad;
import Observers.ObserverJugador;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class PanelPantallaNivel extends PanelVista {

    private int nivelActual;
    private JLabel infoJugador;
	private JPanel panelNivel;
	private JLabel fondoPanelNivel;
	private JScrollPane panelScrollNivel;
	private JLabel label_puntaje;


	public PanelPantallaNivel(ControladorVistas controladorVista) {
		super(controladorVista);
		setPreferredSize(new Dimension(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO));
		setLayout(new BorderLayout());
		setDoubleBuffered(true);
		nivelActual=1; //TODO: deshardcodear
		agregarPanelNivelConFondoYScroll();
	}
	
    public ObserverEntidad incorporarEntidad(Entidad entidad){
        ObserverEntidad observerGrafico = new ObserverEntidad(entidad,this);
        fondoPanelNivel.add(observerGrafico,-1);
		entidad.setObserver(observerGrafico);
        return observerGrafico;
    }

    public ObserverJugador incorporarJugador(Jugador jugador){
        ObserverJugador observerJugador = new ObserverJugador(this, jugador);
        add(observerJugador);
        infoJugador = observerJugador;
        decorarInfoJugador();
        return observerJugador;
    }

    public void setNivelActual(int nivel){
        nivelActual = nivel;
    }
	
    public void siguientePiso(){
        //TODO: tocaria mover el label infojugador a una nueva posicion
        
    }

    // == a utilizar en siguientePiso()==
    //	
	// protected void actualizar_scroll_hacia_jugador(EntidadJugador jugador) {
	//	int pos_y_jugador = AdaptadorPosicionPixel.transformar_y(jugador.get_pos_y());
	//	int margen_debajo_jugador = ConstantesVistas.MARGEN_DEBAJO_JUGADOR;
	//	int viewport_nuevo_y =  (pos_y_jugador + margen_debajo_jugador) - ConstantesVistas.PANEL_ALTO;
	//	panel_scroll_carrera.getViewport().setViewPosition(new Point(0,viewport_nuevo_y));		
	// }
	
	//A chequear los parametros de delimitadores
	protected void agregarPanelNivelConFondoYScroll() {
		fondoPanelNivel = new JLabel();
		fondoPanelNivel.setLayout(null);
		fondoPanelNivel.setBounds(0,0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
		
		panelNivel = new JPanel(null);
		panelNivel.setPreferredSize(new Dimension(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO));
		panelNivel.add(fondoPanelNivel);
		
		panelScrollNivel = new JScrollPane(panelNivel);
		panelScrollNivel.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		panelScrollNivel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		panelScrollNivel.setWheelScrollingEnabled(false);
		panelScrollNivel.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
		
        agregarImagenFondo();

		add(panelScrollNivel, BorderLayout.CENTER);
	}
	
	protected void decorarInfoJugador() {
		infoJugador.setBounds(0, 0, 150, 50); // parametros a chequear
		infoJugador.setForeground(Color.WHITE);
		infoJugador.setFont(new Font(label_puntaje.getFont().getName(), Font.BOLD, 24));
	}

    protected void agregarImagenFondo(){
        ImageIcon iconoImagen = new ImageIcon(getClass().getResource("/Assets/img/fondos/fondo_nivel"+nivelActual+".png"));
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO, Image.SCALE_SMOOTH);
        Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
        fondoPanelNivel.setIcon(iconoImagenEscalada);
    }
    
}
