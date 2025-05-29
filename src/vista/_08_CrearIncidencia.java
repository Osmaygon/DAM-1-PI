//Author: Victor Fdez
package vista;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;

public class _08_CrearIncidencia extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JTextField txtCampusobligatorio;
	private JButton btnMisIncidencias;
	private JButton btnReportarIncidencia;
	private JButton btnNotificaciones;
	private JButton btnImagenUsuario;
	private JButton btnNewButton_2;
	private JButton btnAyuda;
	private JLabel lblNombreUsuario;

	public _08_CrearIncidencia() {
		setTitle("CrearIncidencia");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnInicio = new JButton("");
		btnInicio.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Inicio1.png")));
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 6, -1);
			}
		});
		btnInicio.setBounds(10, 19, 69, 21);
		contentPane.add(btnInicio);

		JButton btnMisIncidencias = new JButton("");
		btnMisIncidencias.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/MisIncidencia.png")));
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 7, -1);
			}
		});
		btnMisIncidencias.setBounds(99, 19, 153, 21);
		contentPane.add(btnMisIncidencias);

		JButton btnReportarIncidencia = new JButton("");
		btnReportarIncidencia.setEnabled(false);
		btnReportarIncidencia.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/reportar1.png")));
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(7, 8, -1);
			}
		});
		btnReportarIncidencia.setBounds(262, 19, 119, 21);
		contentPane.add(btnReportarIncidencia);

		JButton btnNotificaciones = new JButton("");
		btnNotificaciones.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Notificaciones1.png")));
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 9, -1);
			}
		});
		btnNotificaciones.setBounds(391, 19, 162, 21);
		contentPane.add(btnNotificaciones);

		btnImagenUsuario = new JButton("");
		btnImagenUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 10, -1);
			}
		});
		btnImagenUsuario.setIcon(
				new ImageIcon(_08_CrearIncidencia.class.getResource("/img/istockphoto-1223671392-612x612.png")));
		btnImagenUsuario.setBounds(697, 4, 54, 60);
		contentPane.add(btnImagenUsuario);

		lblNombreUsuario = new JLabel("");
		lblNombreUsuario.setBounds(569, 25, 104, 18);
		contentPane.add(lblNombreUsuario);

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
		comboBox.setModel(new DefaultComboBoxModel(new String[] { "Aula" }));
		comboBox.setBounds(467, 24, 98, 22);
		panel.add(comboBox);

		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] { "Piso" }));
		comboBox_1.setBounds(359, 24, 98, 22);
		panel.add(comboBox_1);

		JComboBox comboBox_2 = new JComboBox();
		comboBox_2.setModel(new DefaultComboBoxModel(new String[] { "Edificio" }));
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
				miControlador.cambiarVentana(8, 0, -1);
			}
		});
		btnAyuda.setBounds(20, 371, 91, 23);
		panel.add(btnAyuda);

		btnNewButton_2 = new JButton("Subir Incidencia");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 7, -1);
			}
		});
		btnNewButton_2.setBounds(487, 365, 122, 34);
		panel.add(btnNewButton_2);
		
		lblNombreUsuario = new JLabel();
		lblNombreUsuario.setBounds(599, 25, 104, 18);


		contentPane.add(lblNombreUsuario);
	}
	public void mostrarUsuario() {
	    // Es crucial ejecutar las actualizaciones de la UI en el EDT
	   
	        // Obtenemos el nombre de usuario del modelo
	        String nombreUsuario = miModelo.getUsrActual();

	        // Comprobamos si no es nulo y si no está vacío (esto es más robusto)
	        if (nombreUsuario != null && !nombreUsuario.isEmpty()) {
	            lblNombreUsuario.setText("Bienvenido: " + nombreUsuario.toUpperCase()); // Puedes añadir un prefijo
	   
	        }
	    
	}
	@Override
	public void setModelo(Modelo miModelo) {
		this.miModelo = miModelo;
	}

	@Override
	public void setControlador(Controlador miControlador) {
		this.miControlador = miControlador;
	}
}
