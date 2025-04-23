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

public class _08_CrearIncidencia extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnLanzadera;
	private JTextField txtCampusobligatorio;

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
				miControlador.cambiarVentana(8, 0);
			}
		});
		btnLanzadera.setBounds(10, 23, 120, 23);
		contentPane.add(btnLanzadera);
		
		JButton btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);
		
		JButton btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);
		
		JButton btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);
		
		JButton btnImagen = new JButton("Imagen");
		btnImagen.setBounds(697, 4, 79, 60);
		contentPane.add(btnImagen);
		
		JLabel lblNewLabel = new JLabel("Nombre de Usuario");
		lblNewLabel.setBounds(569, 25, 104, 18);
		contentPane.add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(192, 192, 192));
		panel.setBounds(100, 90, 575, 405);
		contentPane.add(panel);
		panel.setLayout(null);
		
		txtCampusobligatorio = new JTextField();
		txtCampusobligatorio.setText("Campus (Obligatorio)");
		txtCampusobligatorio.setBounds(10, 25, 174, 20);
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
		
		JButton btnAyuda = new JButton("Ayuda");
		btnAyuda.setBounds(20, 371, 91, 23);
		panel.add(btnAyuda);
		
		JButton btnNewButton_2 = new JButton("Subir Incidencia");
		btnNewButton_2.setBounds(421, 329, 122, 34);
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
