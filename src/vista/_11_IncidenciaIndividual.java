// @Autor: Oscar Mayoral 
package vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Color;
import javax.swing.JTextArea;
import javax.swing.ImageIcon;
import javax.swing.JScrollPane;

public class _11_IncidenciaIndividual extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JLabel lblEdificio;
	private JLabel lblCampus;
	private JPanel panel_1;
	private JLabel lblIMG;
	private JTextArea txtDescripcion;
	private JLabel lblAula;
	private JPanel panel_2;
	private JLabel lblEstado;
	private JPanel panel;
	private JTextArea txtrEstoEsUn;
	private JButton btnMisIncidencias;
	private JButton btnReportarIncidencia;
	private JButton btnNotificaciones;

	public static void main(String[] args) {
		_11_IncidenciaIndividual frame = new _11_IncidenciaIndividual();
		frame.setVisible(true);
	}

	public _11_IncidenciaIndividual() {
		setTitle("IncidenciaIndividual");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnInicio = new JButton("Inicio");
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(11, 6);
			}
		});
		btnInicio.setBounds(10, 11, 142, 23);
		contentPane.add(btnInicio);
		
		panel = new JPanel();
		panel.setForeground(new Color(0, 0, 0));
		panel.setBackground(new Color(192, 192, 192));
		panel.setBounds(100, 45, 600, 453);
		contentPane.add(panel);
		panel.setLayout(null);
		
		panel_1 = new JPanel();
		panel_1.setBounds(0, 0, 459, 30);
		panel.add(panel_1);
		
		lblCampus = new JLabel("Campus");
		panel_1.add(lblCampus);
		
		lblEdificio = new JLabel("Edificio");
		panel_1.add(lblEdificio);
		
		JLabel lblPiso = new JLabel("Piso");
		panel_1.add(lblPiso);
		
		lblAula = new JLabel("Aula");
		panel_1.add(lblAula);
		
		txtDescripcion = new JTextArea();
		txtDescripcion.setBackground(new Color(255, 255, 255));
		txtDescripcion.setText("Muchisimo texto porque esto es una muy grande descripcion y ya");
		txtDescripcion.setBounds(0, 315, 600, 57);
		panel.add(txtDescripcion);
		
		lblIMG = new JLabel("");
		lblIMG.setIcon(new ImageIcon(_11_IncidenciaIndividual.class.getResource("/img/rotura de ninio.png")));
		lblIMG.setBounds(93, 31, 395, 284);
		panel.add(lblIMG);
		
		panel_2 = new JPanel();
		panel_2.setBounds(459, 0, 141, 30);
		panel.add(panel_2);
		
		lblEstado = new JLabel("Estado");
		panel_2.add(lblEstado);
		
		txtrEstoEsUn = new JTextArea();
		txtrEstoEsUn.setText("Esto es un justificacion escrita por un administrad. si eres administrador\r\n puedes cambiarladirectamente haciendo dobleclick en la justificacion");
		txtrEstoEsUn.setBounds(0, 372, 600, 81);
		panel.add(txtrEstoEsUn);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Tipos de estado"}));
		comboBox.setBounds(100, 509, 142, 22);
		contentPane.add(comboBox);
		
		JButton btnNewButton = new JButton("Confirmar cambios");
		btnNewButton.setBounds(558, 509, 142, 23);
		contentPane.add(btnNewButton);
		
		btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(11, 7);
			}
		});
		btnMisIncidencias.setBounds(162, 11, 120, 23);
		contentPane.add(btnMisIncidencias);
		
		btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(11, 8);
			}
		});
		btnReportarIncidencia.setBounds(292, 11, 120, 23);
		contentPane.add(btnReportarIncidencia);
		
		btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(11, 9);
			}
		});
		btnNotificaciones.setBounds(422, 11, 120, 23);
		contentPane.add(btnNotificaciones);
		
		JLabel lblNewLabel = new JLabel("Nombre de Usuario");
		lblNewLabel.setBounds(580, 13, 120, 18);
		contentPane.add(lblNewLabel);
		
		JButton btnImagen = new JButton("Imagen");
		btnImagen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(11, 10);
			}
		});
		btnImagen.setBounds(705, 11, 69, 23);
		contentPane.add(btnImagen);
	}

	@Override
	public void setModelo(Modelo miModelo) {
		this.miModelo=miModelo;
	}

	@Override
	public void setControlador(Controlador miControlador) {
		this.miControlador=miControlador;
	}
}
