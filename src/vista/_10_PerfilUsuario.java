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
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class _10_PerfilUsuario extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnLanzadera;
	private JTextField txtNombreDePerfil;
	private JTextField txtCampusMatriculado;
	private JTextField txtContraseaPosibilidad;
	private JTextField txtRespuestaEditable;
	private JTextField txtRespuestaEditable_1;

	public static void main(String[] args) {
		_10_PerfilUsuario frame = new _10_PerfilUsuario();
		frame.setVisible(true);
	}

	public _10_PerfilUsuario() {
		setTitle("PerfilUsuario");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnLanzadera = new JButton("Lanzadera");
		btnLanzadera.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(10, 0);
			}
		});
		btnLanzadera.setBounds(10, 23, 120, 23);
		contentPane.add(btnLanzadera);
		
		JLabel lblNewLabel = new JLabel("Nombre de Usuario");
		lblNewLabel.setBounds(569, 25, 104, 18);
		contentPane.add(lblNewLabel);
		
		JButton btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);
		
		JButton btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);
		
		JButton btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);
		
		txtNombreDePerfil = new JTextField();
		txtNombreDePerfil.setText("Nombre de Perfil - Predefinido (Correo electrónico)");
		txtNombreDePerfil.setBounds(221, 213, 331, 20);
		contentPane.add(txtNombreDePerfil);
		txtNombreDePerfil.setColumns(10);
		
		txtCampusMatriculado = new JTextField();
		txtCampusMatriculado.setText("Campus en el que esté matriculado");
		txtCampusMatriculado.setColumns(10);
		txtCampusMatriculado.setBounds(221, 244, 331, 20);
		contentPane.add(txtCampusMatriculado);
		
		JButton btnNewButton = new JButton("Imagen de usuario");
		btnNewButton.setBounds(300, 84, 185, 103);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Confirmar");
		btnNewButton_1.setBounds(463, 442, 89, 23);
		contentPane.add(btnNewButton_1);
		
		txtContraseaPosibilidad = new JTextField();
		txtContraseaPosibilidad.setText("Contraseña - Posibilidad de ser editada");
		txtContraseaPosibilidad.setColumns(10);
		txtContraseaPosibilidad.setBounds(221, 275, 331, 20);
		contentPane.add(txtContraseaPosibilidad);
		
		txtRespuestaEditable = new JTextField();
		txtRespuestaEditable.setText("Respuesta (1) Editable");
		txtRespuestaEditable.setColumns(10);
		txtRespuestaEditable.setBounds(221, 337, 331, 20);
		contentPane.add(txtRespuestaEditable);
		
		txtRespuestaEditable_1 = new JTextField();
		txtRespuestaEditable_1.setText("Respuesta (2) Editable");
		txtRespuestaEditable_1.setColumns(10);
		txtRespuestaEditable_1.setBounds(221, 402, 331, 20);
		contentPane.add(txtRespuestaEditable_1);
		
		JComboBox comboBoxPreg1 = new JComboBox();
		comboBoxPreg1.setModel(new DefaultComboBoxModel(new String[] {"Pregunta de seguridad (1) Editable"}));
		comboBoxPreg1.setBounds(221, 306, 331, 23);
		contentPane.add(comboBoxPreg1);
		
		JComboBox comboBoxPreg2 = new JComboBox();
		comboBoxPreg2.setModel(new DefaultComboBoxModel(new String[] {"Pregunta de seguridad (2) Editable"}));
		comboBoxPreg2.setBounds(221, 368, 331, 23);
		contentPane.add(comboBoxPreg2);
		
		JButton btnImagen = new JButton("Imagen");
		btnImagen.setBounds(697, 4, 79, 60);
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
