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
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import java.awt.Color;

public class _13_Estadisticas extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnLanzadera;

	public static void main(String[] args) {
		_13_Estadisticas frame = new _13_Estadisticas();
		frame.setVisible(true);
	}

	public _13_Estadisticas() {
		setTitle("Estadisticas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnLanzadera = new JButton("Lanzadera");
		btnLanzadera.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(13, 0);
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
		
		JLabel lblNewLabel = new JLabel("Nombre de Usuario");
		lblNewLabel.setBounds(569, 25, 104, 18);
		contentPane.add(lblNewLabel);
		
		JButton btnImagen = new JButton("Imagen");
		btnImagen.setBounds(697, 4, 79, 60);
		contentPane.add(btnImagen);
		
		JLabel lblNewLabel_1 = new JLabel("Filtros:");
		lblNewLabel_1.setBounds(37, 80, 86, 34);
		contentPane.add(lblNewLabel_1);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Campus"}));
		comboBox.setBounds(89, 86, 86, 22);
		contentPane.add(comboBox);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"Edificio"}));
		comboBox_1.setBounds(185, 86, 86, 22);
		contentPane.add(comboBox_1);
		
		JComboBox comboBox_2 = new JComboBox();
		comboBox_2.setModel(new DefaultComboBoxModel(new String[] {"Piso"}));
		comboBox_2.setBounds(278, 86, 86, 22);
		contentPane.add(comboBox_2);
		
		JComboBox comboBox_3 = new JComboBox();
		comboBox_3.setModel(new DefaultComboBoxModel(new String[] {"Aula"}));
		comboBox_3.setBounds(374, 86, 86, 22);
		contentPane.add(comboBox_3);
		
		JComboBox comboBox_4 = new JComboBox();
		comboBox_4.setModel(new DefaultComboBoxModel(new String[] {"Fecha"}));
		comboBox_4.setBounds(470, 86, 86, 22);
		contentPane.add(comboBox_4);
		
		JButton btnNewButton = new JButton("Aplicar");
		btnNewButton.setBounds(566, 86, 89, 23);
		contentPane.add(btnNewButton);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Resuelto");
		chckbxNewCheckBox.setBounds(76, 190, 99, 23);
		contentPane.add(chckbxNewCheckBox);
		
		JCheckBox chckbxEnProceso = new JCheckBox("En proceso");
		chckbxEnProceso.setBounds(76, 216, 99, 23);
		contentPane.add(chckbxEnProceso);
		
		JCheckBox chckbxEnEspera = new JCheckBox("En espera");
		chckbxEnEspera.setBounds(76, 242, 99, 23);
		contentPane.add(chckbxEnEspera);
		
		JCheckBox chckbxIrresoluble = new JCheckBox("Irresoluble");
		chckbxIrresoluble.setBounds(76, 268, 99, 23);
		contentPane.add(chckbxIrresoluble);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(192, 192, 192));
		panel.setBounds(185, 152, 470, 320);
		contentPane.add(panel);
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
