//Author: Victor Fdez
package vista;

import java.awt.Color;
import java.awt.Graphics;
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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;

public class _10_PerfilUsuario extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JTextField txtNombreDePerfil;
	private JTextField txtCampusMatriculado;
	private JTextField txtContraseaPosibilidad;
	private JTextField txtRespuestaEditable1;
	private JTextField txtRespuestaEditable2;
	private JButton btnMisIncidencias;
	private JButton btnReportarIncidencia;
	private JButton btnNotificaciones;
	private JComboBox comboBoxPreg1;
	private JComboBox comboBoxPreg2;
	private String[] datos = new String[3];
	private String[] datosPreg = new String[5];
	private String[] datosResp = new String[2];
	private JButton btnFotoPerfil;
	private JButton btnNewButton;
	private JButton btnCerrarSesion;
	private int[] idpregs = new int[2];
	private JButton btnMisIncidencias_1;
	private JButton btnReportarIncidencia_1;
	private JButton btnNotificaciones_1;

	public _10_PerfilUsuario() {
		setTitle("PerfilUsuario");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);

		// Carga la imagen de fondo
		ImageIcon fondoIcon = new ImageIcon(getClass().getResource("/img/fondo1.png")); // cambia la ruta
		Image imagenFondo = fondoIcon.getImage();

		// JPanel anónimo con imagen de fondo
		JPanel contentPane = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
			}
		};

		contentPane.setLayout(null);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		btnInicio = new JButton("");
		btnInicio.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Inicio1.png")));

		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(10, 6, 12);
			}
		});
		btnInicio.setBounds(80, 19, 69, 21);
		contentPane.add(btnInicio);

		btnMisIncidencias_1 = new JButton("");
		btnMisIncidencias_1.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/MisIncidencia.png")));
		btnMisIncidencias_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(10, 7, -1);
			}
		});
		btnMisIncidencias_1.setBounds(165, 19, 153, 21);
		contentPane.add(btnMisIncidencias_1);

		btnReportarIncidencia_1 = new JButton("");
		btnReportarIncidencia_1.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/reportar1.png")));
		btnReportarIncidencia_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(10, 8, -1);
			}
		});
		
		btnReportarIncidencia_1.setBounds(340, 19, 112, 21);
		contentPane.add(btnReportarIncidencia_1);

		btnNotificaciones_1 = new JButton("");
		btnNotificaciones_1.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Notificaciones1.png")));
		btnNotificaciones_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(10, 9, -1);
			}
		});
		btnNotificaciones_1.setBounds(469, 19, 162, 21);
		contentPane.add(btnNotificaciones_1);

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
		txtCampusMatriculado.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				if (txtCampusMatriculado.getText().equals("Escriba aquí su campus.")) {
					txtCampusMatriculado.setText("");
				}else if(txtCampusMatriculado.getText().equals("")) {
					txtCampusMatriculado.setText("Escriba aquí su campus.");
				}
			}
		});

		btnFotoPerfil = new JButton("");
		btnFotoPerfil.setIcon(new ImageIcon(_10_PerfilUsuario.class.getResource("/img/imgPerfilUsuGrande.png")));
		btnFotoPerfil.setBounds(335, 97, 105, 105);
		contentPane.add(btnFotoPerfil);
		btnFotoPerfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser fileChooser = new JFileChooser();
				int result = fileChooser.showOpenDialog(_10_PerfilUsuario.this);

				if (result == JFileChooser.APPROVE_OPTION) {
					File selectedFile = fileChooser.getSelectedFile();

					// Mostrar imagen en el botón
					ImageIcon icon = new ImageIcon(selectedFile.getAbsolutePath());
					Image img = icon.getImage().getScaledInstance(btnFotoPerfil.getWidth(), btnFotoPerfil.getHeight(),
							Image.SCALE_SMOOTH);
					btnFotoPerfil.setIcon(new ImageIcon(img));

					// Guardar imagen en la base de datos (ruta o bytes)
					String correo = txtNombreDePerfil.getText();
					miControlador.actualizarFotoPerfil(selectedFile, correo);
				}
			}
		});

		btnNewButton = new JButton("Confirmar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String usr = txtNombreDePerfil.getText();
				String campus = txtCampusMatriculado.getText();
				String pwd = txtContraseaPosibilidad.getText();
				// comprueba si el correo es valido
				if (!miControlador.esCorreoValido(usr)) {
					JOptionPane.showMessageDialog(null,
							"Correo electrónico incorrecto, introduzca un correo válido para cambiar su nombre de perfil.");
				} else {
					boolean isActualizadoperfil = miModelo.actualizarDatosPerfil(usr, pwd, campus);
					boolean isDatoActualizado = false;

					int[] idPregBD = new int[2];
					String resp1 = txtRespuestaEditable1.getText();
					String resp2 = txtRespuestaEditable2.getText();
					int id1 = comboBoxPreg1.getSelectedIndex();
					int id2 = comboBoxPreg2.getSelectedIndex();
					// comprueba si el perfil ha sido actualizado
					if (isActualizadoperfil) {
						// comprueba si las preguntas son diferentes, si son iguales salta un error
						if (id1 != id2) {
							idPregBD = miControlador.getIdPreg();
							// comprueba si las preguntas son diferentes a las de dentro dela DB si son
							// diferente llama un metodo en especifico si no solo actualiza la respuesta
							if (idPregBD[0] != id1) {
								miControlador.setPregyResp(idPregBD[0] + 1, id1 + 1, resp1);
							} else {
								miControlador.setRespuesta(id1 + 1, resp1);
							}
							// comprueba si las preguntas son diferentes a las de dentro dela DB si son
							// diferente llama un metodo en especifico si no solo actualiza la respuesta
							if (idPregBD[1] != id2) {
								miControlador.setPregyResp(idPregBD[1] + 1, id2 + 1, resp2);
							} else {
								miControlador.setRespuesta(id2 + 1, resp2);
							}
							isDatoActualizado = true;
						} else {
							JOptionPane.showMessageDialog(null,
									"Error al actualizar las preguntas: Preguntas repetidas.");
						}
						if (isDatoActualizado) {
							miControlador.getFotoPerfil2();
							JOptionPane.showMessageDialog(null, "Datos actualizados correctamente.");
						}
					}
				}
			}
		});
		btnNewButton.setBounds(440, 442, 112, 23);
		contentPane.add(btnNewButton);

		txtContraseaPosibilidad = new JTextField();
		txtContraseaPosibilidad.setText("Contraseña - Posibilidad de ser editada");
		txtContraseaPosibilidad.setColumns(10);
		txtContraseaPosibilidad.setBounds(221, 275, 331, 20);
		contentPane.add(txtContraseaPosibilidad);
		txtContraseaPosibilidad.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				if (txtContraseaPosibilidad.getText().equals("Contraseña - Posibilidad de ser editada")) {
					txtContraseaPosibilidad.setText("");
				}else if(txtContraseaPosibilidad.getText().equals("")) {
					txtContraseaPosibilidad.setText("Contraseña - Posibilidad de ser editada");
				}
			}
		});

		txtRespuestaEditable1 = new JTextField();
		txtRespuestaEditable1.setText("Respuesta (1) Editable");
		txtRespuestaEditable1.setColumns(10);
		txtRespuestaEditable1.setBounds(221, 337, 331, 20);
		contentPane.add(txtRespuestaEditable1);

		txtRespuestaEditable2 = new JTextField();
		txtRespuestaEditable2.setText("Respuesta (2) Editable");
		txtRespuestaEditable2.setColumns(10);
		txtRespuestaEditable2.setBounds(221, 402, 331, 20);
		contentPane.add(txtRespuestaEditable2);

		comboBoxPreg1 = new JComboBox();
		comboBoxPreg1.setBounds(221, 306, 331, 23);
		contentPane.add(comboBoxPreg1);

		comboBoxPreg2 = new JComboBox();
		comboBoxPreg2.setBounds(221, 368, 331, 23);
		contentPane.add(comboBoxPreg2);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 0, 0));
		panel.setForeground(new Color(255, 0, 0));
		panel.setBounds(80, 80, 619, 424);
		contentPane.add(panel);
		panel.setLayout(null);

		btnCerrarSesion = new JButton("Cerrar Sesión");
		btnCerrarSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miModelo.cerrarSesion();
				miControlador.cambiarVentana(10, 1, -1);
			}
		});
		btnCerrarSesion.setBounds(654, 19, 120, 23);
		contentPane.add(btnCerrarSesion);
	}

	@Override
	public void setModelo(Modelo miModelo) {
		this.miModelo = miModelo;
	}

	@Override
	public void setControlador(Controlador miControlador) {
		this.miControlador = miControlador;
	}

	/**
	 * metodo para mostrar los datos del usuario
	 */
	public void cargarDatosUsuario() {
		datos = miModelo.obtenerDatosPerfil(); // usr, campus
		txtNombreDePerfil.setText(datos[0]);
		txtCampusMatriculado.setText(datos[1]);

		ImageIcon foto = miModelo.getFotoPerfil(datos[0]); // datos[0] = correo
		if (foto != null) {
			Image img = foto.getImage().getScaledInstance(btnFotoPerfil.getWidth(), btnFotoPerfil.getHeight(),
					Image.SCALE_SMOOTH);
			btnFotoPerfil.setIcon(new ImageIcon(img));
		}
	}

	/**
	 * metodo para mostrar los datos de las preguntas del usuariuo actual
	 */
	public void cargarPregYResp() {
		datosPreg = miControlador.getPreguntasAll();
		comboBoxPreg1.setModel(new DefaultComboBoxModel<>(datosPreg));
		comboBoxPreg2.setModel(new DefaultComboBoxModel<>(datosPreg));
		idpregs = miControlador.getIdPreg();
		comboBoxPreg1.setSelectedIndex(idpregs[0]);
		comboBoxPreg2.setSelectedIndex(idpregs[1]);
		datosResp = miModelo.getRespuestas(miControlador.getUsrActual());
		txtRespuestaEditable1.setText(datosResp[0]);
		txtRespuestaEditable2.setText(datosResp[1]);
	}
}
