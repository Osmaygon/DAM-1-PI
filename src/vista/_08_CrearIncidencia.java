//Author: Victor Fdez
package vista;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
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
	private JTextField txtAula;
	private JButton btnMisIncidencias;
	private JButton btnReportarIncidencia;
	private JButton btnNotificaciones;
	private JButton btnImagenUsuario;
	private JButton btnSubirIncidencia;
	private JButton btnAyuda;
	private JComboBox comboCampus;
	private JTextArea txtDescripcion;
	private JButton btnNewButton_1;
	private JComboBox comboEdificio;
	private JComboBox comboPiso;
	private File imagenFile;
	private JButton btnNewButton;

	public _08_CrearIncidencia() {
		setTitle("CrearIncidencia");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnInicio = new JButton("Inicio");
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 6, 12);
			}
		});
		btnInicio.setBounds(10, 23, 120, 23);
		contentPane.add(btnInicio);

		btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 7, -1);
			}
		});
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);

		btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 8, -1);
			}
		});
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);

		btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 9, -1);
			}
		});
		btnNotificaciones.setBounds(400, 23, 120, 23);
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

		JLabel lblNewLabel = new JLabel("Nombre de Usuario");
		lblNewLabel.setBounds(569, 25, 104, 18);
		contentPane.add(lblNewLabel);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 0, 0));
		panel.setBounds(80, 80, 619, 424);
		contentPane.add(panel);
		panel.setLayout(null);

		txtAula = new JTextField();
		txtAula.setText("Aula");
		txtAula.setBounds(395, 25, 144, 20);
		panel.add(txtAula);
		txtAula.setColumns(10);
		txtAula.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				if (txtAula.getText().equals("Aula")) {
					txtAula.setText("");
				}else if(txtAula.getText().equals("")) {
					txtAula.setText("Aula");
				}
			}
		});

		comboCampus = new JComboBox();
		comboCampus.setModel(new DefaultComboBoxModel(new String[] {"Campus ", "Campus Norte", "Campus Sur", "Campus Este", "Campus Oeste", "Campus Central"}));
		comboCampus.setBounds(20, 24, 132, 22);
		panel.add(comboCampus);
		comboCampus.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String selected = (String) comboCampus.getSelectedItem();
				if ("Campus (Obligatorio)".equals(selected)) {
					// Mostrar un mensaje o resetear la selección
					comboCampus.setSelectedIndex(-1); // Quita la selección
					javax.swing.JOptionPane.showMessageDialog(null, "Por favor, selecciona un campus válido.");
				}
			}
		});

		comboPiso = new JComboBox();
		comboPiso.setModel(new DefaultComboBoxModel(new String[] {"Piso", "1", "2", "3", "4", "5"}));
		comboPiso.setBounds(287, 24, 98, 22);
		panel.add(comboPiso);

		comboEdificio = new JComboBox();
		comboEdificio.setModel(new DefaultComboBoxModel(new String[] {"Edificio", "Edificio A", "Edificio B", "Edificio C", "Edificio D", "Edificio E"}));
		comboEdificio.setBounds(162, 24, 115, 22);
		panel.add(comboEdificio);

		txtDescripcion = new JTextArea();
		txtDescripcion.setText("Descripción");
		txtDescripcion.setBounds(20, 57, 523, 121);
		panel.add(txtDescripcion);
		txtDescripcion.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				if (txtDescripcion.getText().equals("Descripción")) {
					txtDescripcion.setText("");
				}else if (txtDescripcion.getText().equals("")){
					txtDescripcion.setText("Descripción");
				}
			}
		});

		btnNewButton = new JButton("Imagen Previsualizada");
		btnNewButton.setBounds(40, 205, 144, 108);
		panel.add(btnNewButton);

		btnNewButton_1 = new JButton("Elegir archivo");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser fileChooser = new JFileChooser();
				fileChooser.setDialogTitle("Seleccionar imagen PNG o JPG");

				fileChooser.setAcceptAllFileFilterUsed(false);
				fileChooser
						.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Imágenes", "png", "jpg"));

				int result = fileChooser.showOpenDialog(null);
				if (result == JFileChooser.APPROVE_OPTION) {
					imagenFile = fileChooser.getSelectedFile(); // << GUARDAR AQUÍ

					System.out.println("Archivo seleccionado: " + imagenFile.getAbsolutePath());

					ImageIcon originalIcon = new ImageIcon(imagenFile.getAbsolutePath());
					Image scaledImage = originalIcon.getImage().getScaledInstance(btnNewButton.getWidth(),
							btnNewButton.getHeight(), Image.SCALE_SMOOTH);
					btnNewButton.setIcon(new ImageIcon(scaledImage));
					btnNewButton.setText("");
				}
			}
		});

		btnNewButton_1.setBounds(213, 222, 122, 23);
		panel.add(btnNewButton_1);

		btnAyuda = new JButton("Ayuda");
		btnAyuda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(8, 0, -1);
			}
		});
		btnAyuda.setBounds(20, 371, 91, 23);
		panel.add(btnAyuda);

		btnSubirIncidencia = new JButton("Subir Incidencia");
		btnSubirIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Obtener datos de los campos o combos (ajusta los nombres a los tuyos reales)
				String campus = comboCampus.getSelectedItem().toString();
				String edificio = comboEdificio.getSelectedItem().toString();
				String piso = comboPiso.getSelectedItem().toString();
				String aula = txtAula.getText().toString();
				String descripcion = txtDescripcion.getText(); // Asumiendo un JTextArea o JTextField

				// Ejecutar el método
				boolean exito = miControlador.crearIncidencia(campus, edificio, piso, aula, descripcion, imagenFile);
				
				// Mostrar mensaje según resultado
				if (exito) {
					JOptionPane.showMessageDialog(null, "Incidencia registrada correctamente.");
					comboCampus.setSelectedIndex(0);
		            comboEdificio.setSelectedIndex(0);
		            comboPiso.setSelectedIndex(0);
		            txtAula.setText("Aula");
		            txtDescripcion.setText("Descripción");
		            imagenFile = null;
		            btnNewButton.setIcon(null);
		            btnNewButton.setText("Foto");
					miControlador.cambiarVentana(8, 6, 12);
				} else {
					JOptionPane.showMessageDialog(null, "Error al registrar la incidencia.");
				}
			}
		});
		btnSubirIncidencia.setBounds(487, 365, 122, 34);
		panel.add(btnSubirIncidencia);
	}

	@Override
	public void setModelo(Modelo miModelo) {
		this.miModelo = miModelo;
	}

	@Override
	public void setControlador(Controlador miControlador) {
		this.miControlador = miControlador;
	}
	
	public void setFoto(ImageIcon foto) {
		btnImagenUsuario.setIcon(foto);
	}
	
	
}
