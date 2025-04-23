//Author: Victor Fdez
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
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextArea;
import java.awt.Color;
import javax.swing.ImageIcon;

public class _08_CrearIncidencia extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnLanzadera;
	private JTextField txtCampusobligatorio;
	private JButton btnMisIncidencias;
	private JButton btnReportarIncidencia;
	private JButton btnNotificaciones;
	private JButton btnImagenUsuario;
	private JButton btnNewButton_2;
	private JButton btnAyuda;

	public static void main(String[] args) {
		_08_CrearIncidencia frame = new _08_CrearIncidencia();
		frame.setVisible(true);
	}

	public _08_CrearIncidencia() {
		setTitle("CrearIncidencia");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnLanzadera = new JButton("Lanzadera");
		btnLanzadera.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 6);
			}
		});
		btnLanzadera.setBounds(10, 23, 120, 23);
		contentPane.add(btnLanzadera);
		
		btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 7);
			}
		});
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);
		
		btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 8);
			}
		});
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);
		
		btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 9);
			}
		});
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);
		
		btnImagenUsuario = new JButton("");
		btnImagenUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 10);
			}
		});
		btnImagenUsuario.setIcon(new ImageIcon(_08_CrearIncidencia.class.getResource("/img/istockphoto-1223671392-612x612.png")));
		btnImagenUsuario.setBounds(697, 4, 54, 60);
		contentPane.add(btnImagenUsuario);
		
		JLabel lblNewLabel = new JLabel("Nombre de Usuario");
		lblNewLabel.setBounds(569, 25, 104, 18);
		contentPane.add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 0, 0));
		panel.setBounds(80, 80, 619, 424);
		contentPane.add(panel);
		panel.setLayout(null);
		
		txtCampusobligatorio = new JTextField();
		txtCampusobligatorio.setText("Campus (Obligatorio)");
		txtCampusobligatorio.setBounds(20, 25, 174, 20);
		panel.add(txtCampusobligatorio);
		txtCampusobligatorio.setColumns(10);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Aula"}));
		comboBox.setBounds(467, 24, 98, 22);
		panel.add(comboBox);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"Piso"}));
		comboBox_1.setBounds(359, 24, 98, 22);
		panel.add(comboBox_1);
		
		JComboBox comboBox_2 = new JComboBox();
		comboBox_2.setModel(new DefaultComboBoxModel(new String[] {"Edificio"}));
		comboBox_2.setBounds(251, 24, 98, 22);
		panel.add(comboBox_2);
		
		JTextArea txtrDescripcinobligatorio = new JTextArea();
		txtrDescripcinobligatorio.setText("Descripción (Obligatorio)");
		txtrDescripcinobligatorio.setBounds(20, 56, 523, 121);
		panel.add(txtrDescripcinobligatorio);
		
		JButton btnNewButton = new JButton("Imagen Previsualizada");
		btnNewButton.setBounds(40, 205, 144, 108);
		panel.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Elegir archivo");
		btnNewButton_1.setBounds(213, 222, 122, 23);
		panel.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("Cargar imagen");
		btnNewButton_1_1.setBounds(213, 259, 122, 23);
		panel.add(btnNewButton_1_1);
		
		btnAyuda = new JButton("Ayuda");
		btnAyuda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 0);
			}
		});
		btnAyuda.setBounds(20, 371, 91, 23);
		panel.add(btnAyuda);
		
		btnNewButton_2 = new JButton("Subir Incidencia");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 7);
			}
		});
		btnNewButton_2.setBounds(487, 365, 122, 34);
		panel.add(btnNewButton_2);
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
