package Grafica;

import Entidades.Entidad;
import Juego.Jugador;
import Observers.ObserverEfectos;
import Observers.ObserverEntidad;
import Observers.ObserverJugador;
import Observers.ObserverTiempo;
import Observers.ObserverTiempoInvertido;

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

	private static final int TAMANIO_FUENTE = ConstantesVista.TAMANIO_TILES/2;

    private int nivelActual;
    private JLabel infoJugador;
	private JPanel panelNivel;
	private JLabel fondoPanelNivel;
	private JScrollPane panelScrollNivel;
	private JLabel labelNroPiso;
	private JLabel labelReloj;
	private JLabel fondoPanelInformacion;

	private ObserverEfectos efectoA;
	private ObserverEfectos efectoV;
	private ObserverEfectos efectoR;


	public PanelPantallaNivel(ControladorVistas controladorVista) {
		super(controladorVista);
		setPreferredSize(new Dimension(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO));
		setLayout(new BorderLayout());
		setDoubleBuffered(true);
		agregarPanelNivelConFondoYScroll();
		agregarPocionesActivas();
	}

	public ObserverTiempo incorporarReloj(){
		ObserverTiempo observerTiempo = new ObserverTiempo(this);
		labelReloj = observerTiempo;
		fondoPanelNivel.add(labelReloj, 0);
		decorarReloj();
		return observerTiempo;
	}

	public ObserverTiempo incorporarRelojInvertido(){
		ObserverTiempo observerTiempo = new ObserverTiempoInvertido(this);
		labelReloj = observerTiempo;
		fondoPanelNivel.add(labelReloj, 0);
		decorarReloj();
		return observerTiempo;
	}
	
    public ObserverEntidad incorporarEntidad(Entidad entidad){
        ObserverEntidad observerGrafico = new ObserverEntidad(entidad,this);
        fondoPanelNivel.add(observerGrafico, 1);
		entidad.setObserver(observerGrafico);
        return observerGrafico;
    }

    public ObserverJugador incorporarJugador(Jugador jugador){
        ObserverJugador observerJugador = new ObserverJugador(this, jugador);
		infoJugador = observerJugador;
		jugador.setObserverJugador(observerJugador);
        fondoPanelNivel.add(infoJugador, 0);
        decorarInfoJugador();
        return observerJugador;
    }

	public void agregarPocionesActivas(){
		int escalado = ConstantesVista.TAMANIO_TILES/2;
		efectoR = new ObserverEfectos();
		efectoV = new ObserverEfectos();
		efectoA = new ObserverEfectos();
		ImageIcon iconoRojo = new ImageIcon("src/Assets/img/dominioclasico/pocionRoja/pocion_roja.png");
		ImageIcon iconoVerde = new ImageIcon("src/Assets/img/dominioclasico/pocionVerde/pocion_verde.png");
		ImageIcon iconoAzul = new ImageIcon("src/Assets/img/dominioclasico/pocionAzul/pocion_azul.png");
		Image imagenEscaladaR = iconoRojo.getImage().getScaledInstance(escalado, escalado, Image.SCALE_DEFAULT);
		Image imagenEscaladaV = iconoVerde.getImage().getScaledInstance(escalado, escalado, Image.SCALE_DEFAULT);
		Image imagenEscaladaA = iconoAzul.getImage().getScaledInstance(escalado, escalado, Image.SCALE_DEFAULT);
		Icon iconoImagenEscaladaR = new ImageIcon(imagenEscaladaR);
		Icon iconoImagenEscaladaV = new ImageIcon(imagenEscaladaV);
		Icon iconoImagenEscaladaA = new ImageIcon(imagenEscaladaA);
		efectoR.setIcon(iconoImagenEscaladaR);
		efectoV.setIcon(iconoImagenEscaladaV);
		efectoA.setIcon(iconoImagenEscaladaA);
		efectoR.setBounds(ConstantesVista.PANEL_ANCHO-ConstantesVista.TAMANIO_TILES*10/3, escalado/2, escalado , escalado);
		efectoV.setBounds(ConstantesVista.PANEL_ANCHO-ConstantesVista.TAMANIO_TILES*10/3, escalado*3/2, escalado , escalado);
		efectoA.setBounds(ConstantesVista.PANEL_ANCHO-ConstantesVista.TAMANIO_TILES*10/3, escalado*5/2, escalado , escalado);
		

		fondoPanelNivel.add(efectoR,0);
		fondoPanelNivel.add(efectoV,0);
		fondoPanelNivel.add(efectoA,0);
		efectoR.setVisible(false);
		efectoV.setVisible(false);
		efectoA.setVisible(false);
	}

	public ObserverEfectos getObserverEfectoVerde(){
		return efectoV;
	}

	public ObserverEfectos getObserverEfectoRojo(){
		return efectoR;
	}

	public ObserverEfectos getObserverEfectoAzul(){
		return efectoA;
	}

    public void setNivelActual(int nivel){
        nivelActual = nivel;
    }
	
    public void siguientePiso(){
		int conjuntoPisos = 1;
		int pisoActual = Integer.parseInt(labelNroPiso.getText().split(" ")[1]);
		pisoActual += 1;
        labelNroPiso.setText("Piso "+ pisoActual);
		if(pisoActual >= 6 && pisoActual <10){
			conjuntoPisos = 2;
		}
		else if (pisoActual == 10){
			conjuntoPisos = 3;
		}
        agregarImagenFondo(conjuntoPisos);
    }

	public void reiniciarPiso(){
		labelNroPiso.setText("Piso 1");
	}
	
	//A chequear los parametros de delimitadores
	protected void agregarPanelNivelConFondoYScroll() {
		fondoPanelNivel = new JLabel();
		fondoPanelNivel.setLayout(null);
		fondoPanelNivel.setBounds(0,0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
		
		panelNivel = new JPanel(null);
		panelNivel.setPreferredSize(new Dimension(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO));
		panelNivel.add(fondoPanelNivel,-1);
		
		panelScrollNivel = new JScrollPane(panelNivel);
		panelScrollNivel.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		panelScrollNivel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		panelScrollNivel.setWheelScrollingEnabled(false);
		panelScrollNivel.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
		
		fondoPanelInformacion = new JLabel();
		fondoPanelInformacion.setBackground(Color.BLACK);
		fondoPanelInformacion.setOpaque(true);
		fondoPanelInformacion.setBounds(0,0,ConstantesVista.PANEL_ANCHO,ConstantesVista.TAMANIO_TILES*2);

		fondoPanelNivel.add(fondoPanelInformacion,-1);

        agregarImagenFondo(1);
		agregarLabelPiso();
		
		add(panelScrollNivel, BorderLayout.CENTER);
	}

	protected void agregarLabelPiso(){
		labelNroPiso = new JLabel("Piso 1");
		labelNroPiso.setBounds(ConstantesVista.PANEL_ANCHO/2-ConstantesVista.TAMANIO_TILES, 0, ConstantesVista.TAMANIO_TILES*2, ConstantesVista.TAMANIO_TILES*2);
		labelNroPiso.setForeground(Color.WHITE);

		labelNroPiso.setFont(new Font(ConstantesVista.NOMBRE_FUENTE_LABELS, 0, TAMANIO_FUENTE));
		fondoPanelNivel.add(labelNroPiso,0);
	}
	
	protected void decorarInfoJugador() {
		//TODO: que sea un jtextarea en vez de un jlabel para poder wrappear el contenido

		infoJugador.setBounds(ConstantesVista.TAMANIO_TILES/2, 0, ConstantesVista.TAMANIO_TILES*6, ConstantesVista.TAMANIO_TILES*2);
		infoJugador.setForeground(Color.WHITE);

		infoJugador.setFont(new Font(ConstantesVista.NOMBRE_FUENTE_LABELS, 0, TAMANIO_FUENTE));
	}

    protected void agregarImagenFondo(int conjuntoPisos){
        ImageIcon iconoImagen = new ImageIcon("src/Assets/img/fondos/fondo_nivel"+(conjuntoPisos)+".png");//
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO, Image.SCALE_SMOOTH);
        Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
        fondoPanelNivel.setIcon(iconoImagenEscalada);
    }

	protected void decorarReloj(){
		labelReloj.setBounds(ConstantesVista.PANEL_ANCHO-ConstantesVista.TAMANIO_TILES*2, 0, ConstantesVista.TAMANIO_TILES*2, ConstantesVista.TAMANIO_TILES*2);
		labelReloj.setForeground(Color.WHITE);

		labelReloj.setFont(new Font(ConstantesVista.NOMBRE_FUENTE_LABELS, 0, TAMANIO_FUENTE));
	}
    
}
