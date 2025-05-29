//Author: Victor Fdez
package vista;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.Random;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;

public class _13_Estadisticas extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JButton btnMisIncidencias;
	private JButton btnReportarIncidencia;
	private JButton btnNotificaciones;
	private JButton btnImagenUsuario;
	private JLabel lblNewLabel_2;
	private JCheckBox chckbxNewCheckBox;
	private JCheckBox chckbxEnProceso;
	private JCheckBox chckbxEnEspera;
	private JCheckBox chckbxIrresoluble;
	
	Random random = new Random();
	String[] rutasImagenesEstadisticas = {
		    "/img/barrasFinal.png",
		    "/img/diagramaFinal.png",
		    "/img/disFinal.png",
		    "/img/lineasFinal.png",
		    "/img/barras2Final.png"
		};
	
	ItemListener listener = e -> {
	    if (e.getStateChange() == ItemEvent.SELECTED) {
	        int index = random.nextInt(rutasImagenesEstadisticas.length);
	        String ruta = rutasImagenesEstadisticas[index];
	        lblNewLabel_2.setIcon(new ImageIcon(getClass().getResource(ruta)));
	    }
	};

	public _13_Estadisticas() {
		setTitle("Estadisticas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnInicio = new JButton("Inicio");
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(13, 12, -1);
			}
		});
		btnInicio.setBounds(10, 23, 120, 23);
		contentPane.add(btnInicio);

		btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(13, 7, -1);
			}
		});
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);

		btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(13, 8, -1);
			}
		});
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);

		btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(13, 9, -1);
			}
		});
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);

		JLabel lblNewLabel = new JLabel("Nombre de Usuario");
		lblNewLabel.setBounds(569, 25, 104, 18);
		contentPane.add(lblNewLabel);

		btnImagenUsuario = new JButton("");
		btnImagenUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(13, 10, -1);
			}
		});
		btnImagenUsuario
				.setIcon(new ImageIcon(_13_Estadisticas.class.getResource("/img/istockphoto-1223671392-612x612.png")));
		btnImagenUsuario.setBounds(697, 4, 54, 60);
		contentPane.add(btnImagenUsuario);

		JPanel panel_1 = new JPanel();
		panel_1.setLayout(null);
		panel_1.setForeground(Color.RED);
		panel_1.setBackground(Color.RED);
		panel_1.setBounds(80, 80, 619, 424);
		contentPane.add(panel_1);

		JComboBox comboBox_4 = new JComboBox();
		comboBox_4.setBounds(476, 17, 86, 22);
		panel_1.add(comboBox_4);
		comboBox_4.setModel(new DefaultComboBoxModel(new String[] { "Fecha" }));

		JComboBox comboBox_3 = new JComboBox();
		comboBox_3.setBounds(380, 17, 86, 22);
		panel_1.add(comboBox_3);
		comboBox_3.setModel(new DefaultComboBoxModel(new String[] { "Aula" }));

		JComboBox comboBox_2 = new JComboBox();
		comboBox_2.setBounds(284, 17, 86, 22);
		panel_1.add(comboBox_2);
		comboBox_2.setModel(new DefaultComboBoxModel(new String[] { "Piso" }));

		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setBounds(188, 17, 86, 22);
		panel_1.add(comboBox_1);
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] { "Edificio" }));

		JComboBox comboBox = new JComboBox();
		comboBox.setBounds(92, 17, 86, 22);
		panel_1.add(comboBox);
		comboBox.setModel(new DefaultComboBoxModel(new String[] { "Campus" }));

		JLabel lblNewLabel_1 = new JLabel("Filtros:");
		lblNewLabel_1.setBackground(new Color(255, 255, 255));
		lblNewLabel_1.setBounds(20, 11, 71, 34);
		panel_1.add(lblNewLabel_1);

		chckbxNewCheckBox = new JCheckBox("Resuelto");
		chckbxNewCheckBox.setBounds(29, 110, 99, 23);
		panel_1.add(chckbxNewCheckBox);
		chckbxNewCheckBox.addItemListener(listener);

		chckbxEnProceso = new JCheckBox("En proceso");
		chckbxEnProceso.setBounds(29, 136, 99, 23);
		panel_1.add(chckbxEnProceso);
		chckbxEnProceso.addItemListener(listener);

		chckbxEnEspera = new JCheckBox("En espera");
		chckbxEnEspera.setBounds(29, 162, 99, 23);
		panel_1.add(chckbxEnEspera);
		chckbxEnEspera.addItemListener(listener);

		chckbxIrresoluble = new JCheckBox("Irresoluble");
		chckbxIrresoluble.setBounds(29, 190, 99, 23);
		panel_1.add(chckbxIrresoluble);
		chckbxIrresoluble.addItemListener(listener);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(151, 89, 375, 256);
		panel_1.add(panel);
		panel.setLayout(null);

		lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon(_13_Estadisticas.class.getResource("/img/pie-chart-examplebuena.png")));
		lblNewLabel_2.setBounds(10, 11, 355, 234);
		panel.add(lblNewLabel_2);
		
		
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
