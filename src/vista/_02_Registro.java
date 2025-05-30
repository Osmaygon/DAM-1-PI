// @Autor: Oscar Mayoral
package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;
import java.awt.SystemColor;

public class _02_Registro extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JPanel panel;
	private JTextField txtCorreo;
	private JLabel lblCorreoElectronico;
	private JLabel lblRegistroUsuario;
	private JLabel lblContraseña;
	private JButton btnRegistrarse;
	private JLabel lblRepetirContrasea;
	private JButton btnAyuda;
	private JButton btnAyuda_2;
	private JLabel lblPreguntaSeguridad;
	private JLabel lblPreguntaSeguridad_1;
	private JTextField txtRespuesta_1;
	private JLabel lblRespuesta;
	private JLabel lblRespuesta_1;
	private JTextField txtRespuesta_2;
	private JRadioButton rdbtnUsuario;
	private JRadioButton rdbtnAdministrador;
	private JLabel lblContraseaDeAdmin;
	private JLabel lblFoto;
	private JPasswordField pwd_1;
	private JPasswordField pwd_2;
	private JPasswordField pwdAdmin;
	private JCheckBox chckbxMayorDe16;
	private JCheckBox chckBxCAPTCHA;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JLabel lblError;
	private JComboBox comboBoxPregunta1;
	private JComboBox comboBoxPregunta2;
	private String[] preguntas = new String[5];
	private JButton btnVerCerrado1;
	private JButton btnVerCerrado2;
	private JButton btnVerAbierto1;
	private JButton btnVerAbierto2;

	/**
	 * metodo para actualizar el boton de registrarse para que salga en enabled
	 */
	private void updateRegistrarse() {
		if (txtCorreo.getText().length() == 0 || pwd_1.getPassword().length == 0 || pwd_2.getPassword().length == 0
				|| txtRespuesta_1.getText().length() == 0 || txtRespuesta_2.getText().length() == 0
				|| !chckbxMayorDe16.isSelected() || !chckBxCAPTCHA.isSelected() || (!rdbtnUsuario.isSelected()
						&& (!rdbtnAdministrador.isSelected() || pwdAdmin.getPassword().length == 0))) {
			btnRegistrarse.setEnabled(false);
		} else {
			btnRegistrarse.setEnabled(true);
		}
	}

	/**
	 * metodo que actualiza la visibilidad del label y el txt de la contraseña del
	 * admin
	 */
	private void updatePwdAdmin() {
		if (rdbtnAdministrador.isSelected()) {
			lblContraseaDeAdmin.setVisible(true);
			pwdAdmin.setVisible(true);
		} else {
			lblContraseaDeAdmin.setVisible(false);
			pwdAdmin.setVisible(false);
		}
	}

	public _02_Registro() {
		setTitle("RegistroSesion");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnInicio = new JButton("Inicio");
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(2, 1, -1);
			}
		});

		btnInicio.setBounds(10, 11, 142, 23);
		contentPane.add(btnInicio);

		lblRegistroUsuario = new JLabel("Registro de Usuario\r\n");
		lblRegistroUsuario.setBounds(274, 49, 270, 40);
		contentPane.add(lblRegistroUsuario);
		lblRegistroUsuario.setFont(new Font("Tahoma", Font.PLAIN, 30));

		panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setForeground(new Color(128, 128, 128));
		panel.setBounds(100, 95, 600, 401);
		contentPane.add(panel);
		panel.setLayout(null);

		txtCorreo = new JTextField();
		txtCorreo.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				updateRegistrarse();
			}
		});
		txtCorreo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtCorreo.setBounds(174, 31, 402, 20);
		panel.add(txtCorreo);
		txtCorreo.setColumns(10);

		lblCorreoElectronico = new JLabel("Correo electrónico:");
		lblCorreoElectronico.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblCorreoElectronico.setBounds(35, 31, 129, 20);
		panel.add(lblCorreoElectronico);

		lblContraseña = new JLabel("Contraseña:");
		lblContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblContraseña.setBounds(35, 62, 129, 20);
		panel.add(lblContraseña);

		btnVerCerrado1 = new JButton("");
		btnVerCerrado1.setBackground(new Color(255, 255, 255));
		btnVerCerrado1.setForeground(new Color(0, 0, 0));
		btnVerCerrado1.setOpaque(true);
		btnVerCerrado1.setBorderPainted(false);
		btnVerCerrado1.setIcon(new ImageIcon(_02_Registro.class.getResource("/img/Ver3.jpg")));
		btnVerCerrado1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pwd_1.setEchoChar((char) 0);
				btnVerCerrado1.setVisible(false);
				btnVerAbierto1.setVisible(true);
			}
		});
		btnVerCerrado1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVerCerrado1.setBounds(487, 59, 89, 33);
		panel.add(btnVerCerrado1);

		btnRegistrarse = new JButton("Registrarse");
		btnRegistrarse.setEnabled(false);
		btnRegistrarse.setBackground(new Color(255, 128, 128));
		btnRegistrarse.setBorderPainted(false);
		btnRegistrarse.setForeground(new Color(0, 0, 0));
		btnRegistrarse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblError.setText("");
				// llama al metodo de comprobarPwd si es false cambiara el lblError y le dare un
				// texto nuevo
				String correo = txtCorreo.getText();
				if (!miControlador.esCorreoValido(correo)) {
					lblError.setText("Correo electrónico erróneo.");
				} else if (!comprobarPwd()) {
					lblError.setText("* Las contraseñas no coinciden");
					// llama al metodo de comprobarUsr si es false cambiara el lblError y le dare un
					// texto nuevo
				} else if (!miControlador.comprobarUsr(txtCorreo.getText().toLowerCase())) {
					lblError.setText("* Usuario existente");
					// comprueba si la contraseña del admin es correcta
				} else if (comboBoxPregunta1.getSelectedIndex() == comboBoxPregunta2.getSelectedIndex()) {
					lblError.setText("* Preguntas repetidas");
				} else if (rdbtnAdministrador.isSelected() && !String.valueOf(pwdAdmin.getPassword()).equals("1234")) {
					lblError.setText("* Contraseña de admin incorrecta");
					// si todo es correcto sale un popUp, registra al usuario y cambia de ventana
				} else {
					JOptionPane.showMessageDialog(null, "Registro exitoso", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					miModelo.registrarUsuario(txtCorreo.getText().toLowerCase(), String.valueOf(pwd_1.getPassword()),
							rdbtnUsuario.isSelected() ? "U" : "A", comboBoxPregunta1.getSelectedIndex() + 1,
							txtRespuesta_1.getText(), comboBoxPregunta2.getSelectedIndex() + 1,
							txtRespuesta_2.getText());
					miControlador.cambiarVentana(2, 3, -1);
				}

			}

			/**
			 * metodo para comprobar si las dos contraseñas son iguales o no
			 * 
			 * @return
			 */
			private boolean comprobarPwd() {
				return String.valueOf(pwd_1.getPassword()).equals(String.valueOf(pwd_2.getPassword()));
			}

		});
		btnRegistrarse.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnRegistrarse.setBounds(429, 315, 147, 22);
		panel.add(btnRegistrarse);

		lblRepetirContrasea = new JLabel("Repetir Contraseña:");
		lblRepetirContrasea.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblRepetirContrasea.setBounds(35, 93, 129, 20);
		panel.add(lblRepetirContrasea);

		btnVerCerrado2 = new JButton("");
		btnVerCerrado2.setIcon(new ImageIcon(_02_Registro.class.getResource("/img/Ver3.jpg")));
		btnVerCerrado2.setBackground(new Color(255, 255, 255));
		btnVerCerrado2.setOpaque(true);
		btnVerCerrado2.setBorderPainted(false);
		btnVerCerrado2.setForeground(new Color(0, 0, 0));
		btnVerCerrado2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pwd_2.setEchoChar((char) 0);
				btnVerCerrado2.setVisible(false);
				btnVerAbierto2.setVisible(true);
			}
		});
		btnVerCerrado2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVerCerrado2.setBounds(487, 90, 89, 33);
		panel.add(btnVerCerrado2);

		comboBoxPregunta2 = new JComboBox();
		comboBoxPregunta2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		comboBoxPregunta2.setBounds(193, 183, 284, 20);
		panel.add(comboBoxPregunta2);

		comboBoxPregunta1 = new JComboBox();
		comboBoxPregunta1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		comboBoxPregunta1.setBounds(193, 124, 284, 20);
		panel.add(comboBoxPregunta1);

		btnAyuda = new JButton("Ayuda");
		btnAyuda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.actualizarTablas();
				miControlador.cambiarVentana(2, 0, -1);
			}
		});
		btnAyuda.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAyuda.setBounds(487, 182, 89, 23);
		panel.add(btnAyuda);

		btnAyuda_2 = new JButton("Ayuda");
		btnAyuda_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.actualizarTablas();
				miControlador.cambiarVentana(2, 0, -1);
			}
		});
		btnAyuda_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAyuda_2.setBounds(487, 123, 89, 23);
		panel.add(btnAyuda_2);

		lblPreguntaSeguridad = new JLabel("1ª Pregunta Seguridad:");
		lblPreguntaSeguridad.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPreguntaSeguridad.setBounds(35, 124, 148, 20);
		panel.add(lblPreguntaSeguridad);

		lblPreguntaSeguridad_1 = new JLabel("2ª Pregunta Seguridad:");
		lblPreguntaSeguridad_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPreguntaSeguridad_1.setBounds(35, 183, 148, 20);
		panel.add(lblPreguntaSeguridad_1);

		txtRespuesta_1 = new JTextField();
		txtRespuesta_1.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				updateRegistrarse();
			}
		});
		txtRespuesta_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtRespuesta_1.setColumns(10);
		txtRespuesta_1.setBounds(174, 155, 402, 20);
		panel.add(txtRespuesta_1);

		lblRespuesta = new JLabel("1ª Respuesta:");
		lblRespuesta.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblRespuesta.setBounds(35, 155, 129, 20);
		panel.add(lblRespuesta);

		lblRespuesta_1 = new JLabel("2ª Respuesta:");
		lblRespuesta_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblRespuesta_1.setBounds(35, 214, 129, 20);
		panel.add(lblRespuesta_1);

		txtRespuesta_2 = new JTextField();
		txtRespuesta_2.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				updateRegistrarse();
			}
		});
		txtRespuesta_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtRespuesta_2.setColumns(10);
		txtRespuesta_2.setBounds(174, 214, 402, 20);
		panel.add(txtRespuesta_2);

		rdbtnUsuario = new JRadioButton("Usuario");
		rdbtnUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateRegistrarse();
				updatePwdAdmin();
			}
		});
		buttonGroup.add(rdbtnUsuario);
		rdbtnUsuario.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rdbtnUsuario.setBounds(35, 259, 120, 23);
		panel.add(rdbtnUsuario);

		rdbtnAdministrador = new JRadioButton("Administrador");
		rdbtnAdministrador.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateRegistrarse();
				updatePwdAdmin();
			}

		});
		buttonGroup.add(rdbtnAdministrador);
		rdbtnAdministrador.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rdbtnAdministrador.setBounds(35, 285, 120, 23);
		panel.add(rdbtnAdministrador);

		lblContraseaDeAdmin = new JLabel("Contraseña de Admin:");
		lblContraseaDeAdmin.setVisible(false);
		lblContraseaDeAdmin.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblContraseaDeAdmin.setBounds(35, 315, 140, 20);
		panel.add(lblContraseaDeAdmin);

		chckBxCAPTCHA = new JCheckBox("CAPTCHA");
		chckBxCAPTCHA.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateRegistrarse();
			}
		});
		chckBxCAPTCHA.setFont(new Font("Tahoma", Font.PLAIN, 14));
		chckBxCAPTCHA.setBounds(429, 285, 147, 23);
		panel.add(chckBxCAPTCHA);

		chckbxMayorDe16 = new JCheckBox("Mayor de 16");
		chckbxMayorDe16.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateRegistrarse();
			}
		});
		chckbxMayorDe16.setFont(new Font("Tahoma", Font.PLAIN, 14));
		chckbxMayorDe16.setBounds(429, 259, 147, 23);
		panel.add(chckbxMayorDe16);

		pwd_1 = new JPasswordField();
		pwd_1.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				updateRegistrarse();
			}
		});
		pwd_1.setToolTipText("Incluye números y letras");
		pwd_1.setBounds(174, 62, 303, 20);
		panel.add(pwd_1);

		pwd_2 = new JPasswordField();
		pwd_2.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				updateRegistrarse();
			}
		});
		pwd_2.setToolTipText("");
		pwd_2.setBounds(174, 93, 303, 20);
		panel.add(pwd_2);

		pwdAdmin = new JPasswordField();
		pwdAdmin.setVisible(false);
		pwdAdmin.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				updateRegistrarse();
			}
		});
		pwdAdmin.setToolTipText("Código de entrada: 1234");
		pwdAdmin.setBounds(174, 315, 245, 20);
		panel.add(pwdAdmin);

		lblError = new JLabel("");
		lblError.setForeground(new Color(255, 0, 0));
		lblError.setBounds(174, 259, 245, 23);
		lblError.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblError);

		btnVerAbierto1 = new JButton("");
		btnVerAbierto1.setBounds(487, 59, 89, 30);
		panel.add(btnVerAbierto1);
		btnVerAbierto1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pwd_1.setEchoChar('●');
				btnVerAbierto1.setVisible(false);
				btnVerCerrado1.setVisible(true);
			}
		});
		btnVerAbierto1.setIcon(new ImageIcon(_02_Registro.class.getResource("/img/Ver2.jpg")));
		btnVerAbierto1.setForeground(new Color(255, 255, 255));
		btnVerAbierto1.setBackground(Color.WHITE);
		btnVerAbierto1.setBorderPainted(false);

		btnVerAbierto2 = new JButton("");
		btnVerAbierto2.setBounds(487, 93, 89, 30);
		panel.add(btnVerAbierto2);
		btnVerAbierto2.setForeground(new Color(255, 255, 255));
		btnVerAbierto2.setBackground(new Color(255, 255, 255));
		btnVerAbierto2.setBorderPainted(false);
		btnVerAbierto2.setVisible(false);
		btnVerAbierto2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pwd_2.setEchoChar('●');
				btnVerAbierto2.setVisible(false);
				btnVerCerrado2.setVisible(true);
			}
		});

		btnVerAbierto2.setIcon(new ImageIcon(_02_Registro.class.getResource("/img/Ver2.jpg")));
		btnVerAbierto1.setVisible(false);

		lblFoto = new JLabel("");
		lblFoto.setIcon(new ImageIcon(_02_Registro.class.getResource("/img/CampusUE.jpg")));
		lblFoto.setBounds(0, 0, 800, 600);
		contentPane.add(lblFoto);

	}

	@Override
	public void setModelo(Modelo miModelo) {
		this.miModelo = miModelo;
	}

	@Override
	public void setControlador(Controlador miControlador) {
		this.miControlador = miControlador;
	}

	public void getPreguntas() {
		preguntas = miControlador.getPreguntasAll();
		actualizarPreguntasComboBox();
	}

	/**
	 * metodo que actualiza los combobox con la DB
	 */
	public void actualizarPreguntasComboBox() {
		comboBoxPregunta1.setModel(new DefaultComboBoxModel<>(preguntas));
		comboBoxPregunta2.setModel(new DefaultComboBoxModel<>(preguntas));
	}
}
