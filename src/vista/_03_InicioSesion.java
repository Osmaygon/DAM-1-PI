// @Autor: Oscar Fernandez
package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;

public class _03_InicioSesion extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JPanel panel;
	private JLabel lblInicioSesion;
	private JLabel lblFoto;
	private JLabel lblOlvidoPwd;
	private Color colorApagado = Color.LIGHT_GRAY;
	private Color colorEncendido = Color.BLUE;
	private JLabel lblRegistro;
	private JButton btnVer;
	private JButton btnVer_1;
	private JTextField txtCorreo;
	private JPasswordField pwdLogin;
	private String textoInicialCorreo = "Correo Electronico";
	private String textoInicialContraseña = "Contraseña";
	private Color colorTextoNormal = Color.BLACK;
	private JButton btnIniciarSesion;
	private JLabel lblRespuesta;
	private int intentosFallidos = 0;

	public _03_InicioSesion() {
		setTitle("InicioSesion");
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
				miControlador.cambiarVentana(3, 1, -1);
			}
		});

		JButton btnConfig = new JButton("");
		btnConfig.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(3, 15, -1);
			}
		});
		btnConfig.setContentAreaFilled(false);
		btnConfig.setBorderPainted(false);
		btnConfig.setFocusPainted(false);
		btnConfig.setOpaque(false);
		btnConfig.setIcon(new ImageIcon(_03_InicioSesion.class.getResource("/img/botonConfig.png")));
		btnConfig.setBounds(702, 11, 74, 67);
		contentPane.add(btnConfig);

		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(
				new ImageIcon(_03_InicioSesion.class.getResource("/img/LogoPInoName-removebg-preview (1).png")));
		lblNewLabel.setBounds(316, 0, 169, 110);
		contentPane.add(lblNewLabel);
		btnInicio.setBounds(10, 11, 142, 23);
		contentPane.add(btnInicio);

		panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setForeground(new Color(128, 128, 128));
		panel.setBounds(136, 110, 499, 400);
		contentPane.add(panel);
		panel.setLayout(null);

		btnVer_1 = new JButton("");
		btnVer_1.setIcon(new ImageIcon(_03_InicioSesion.class.getResource("/img/Ver2.jpg")));
		btnVer_1.setForeground(Color.WHITE);
		btnVer_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVer_1.setBorderPainted(false);
		btnVer_1.setBackground(Color.WHITE);
		btnVer_1.setBounds(408, 143, 49, 30);
		btnVer_1.setVisible(false);

		btnVer = new JButton("");
		btnVer.setVisible(true);
		btnVer.setIcon(new ImageIcon(_03_InicioSesion.class.getResource("/img/Ver3.jpg")));
		btnVer.setBackground(new Color(255, 255, 255));
		btnVer.setForeground(new Color(0, 0, 0));
		btnVer.setOpaque(true);
		btnVer.setBorderPainted(false);
		btnVer.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVer.setBounds(408, 143, 49, 30);
		panel.add(btnVer);

		btnVer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pwdLogin.setEchoChar((char) 0);
				btnVer.setVisible(false);
				btnVer_1.setVisible(true);
			}
		});
		panel.add(btnVer_1);

		btnVer_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pwdLogin.setEchoChar('●');
				btnVer_1.setVisible(false);
				btnVer.setVisible(true);
			}
		});

		txtCorreo = new JTextField();
		txtCorreo.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				updateInicioSesion();
			}
		});

		txtCorreo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtCorreo.setText(textoInicialCorreo);
		txtCorreo.setForeground(colorApagado);
		txtCorreo.setBounds(103, 71, 303, 35);
		panel.add(txtCorreo);
		txtCorreo.setColumns(10);

		txtCorreo.addFocusListener(new FocusAdapter() {
			// Esta parte es para que aparezca un texto inicial en el recuadro del
			// correo y cuando el usuario ponga el foco en el recuadro este texto
			// desaparezca y no haya texto para que se pueda escribir
			@Override
			public void focusGained(FocusEvent e) {
				if (txtCorreo.getText().equals(textoInicialCorreo)) {
					txtCorreo.setText("");
					txtCorreo.setForeground(colorTextoNormal);
				}
			}

			@Override
			public void focusLost(FocusEvent e) {
				if (txtCorreo.getText().isEmpty()) {
					txtCorreo.setText(textoInicialCorreo);
					txtCorreo.setForeground(colorApagado);
				}
			}
		});

		btnIniciarSesion = new JButton("Iniciar Sesión");
		btnIniciarSesion.setBackground(new Color(255, 128, 128));
		btnIniciarSesion.setOpaque(true);
		btnIniciarSesion.setBorderPainted(false);
		btnIniciarSesion.setForeground(new Color(0, 0, 0));
		btnIniciarSesion.setEnabled(false);
		btnIniciarSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String correo = txtCorreo.getText();
				if (!miControlador.esCorreoValido(correo)) {
					lblRespuesta.setText("Correo electrónico erróneo.");
				} else {
					miControlador.login(txtCorreo.getText(), String.valueOf(pwdLogin.getPassword()));
					foto();
				}
			}

		});
		btnIniciarSesion.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnIniciarSesion.setBounds(184, 250, 143, 23);
		panel.add(btnIniciarSesion);

		lblOlvidoPwd = new JLabel("¿Has olvidado tu contraseña?");

		// Esta parte es para que si el usuario pasa el raton por encima del texto
		// cambie de color o si hace click que le dirija a otra ventana
		lblOlvidoPwd.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				miControlador.cambiarVentana(3, 4, -1);
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				lblOlvidoPwd.setForeground(colorEncendido);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblOlvidoPwd.setForeground(colorApagado);
			}
		});
		lblOlvidoPwd.setForeground(new Color(211, 211, 211));
		lblOlvidoPwd.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblOlvidoPwd.setBounds(159, 300, 207, 20);
		panel.add(lblOlvidoPwd);

		lblRegistro = new JLabel("¿Todavía no tienes cuenta?");
		lblRegistro.addMouseListener(new MouseAdapter() {
			// Esta parte es para que si el usuario pasa el raton por encima del texto
			// cambie de color o si hace click que le dirija a otra ventana
			@Override
			public void mouseClicked(MouseEvent e) {
				miControlador.cargarPreguntas();
				miControlador.cambiarVentana(3, 2, -1);
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				lblRegistro.setForeground(colorEncendido);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblRegistro.setForeground(colorApagado);
			}
		});
		lblRegistro.setForeground(new Color(211, 211, 211));
		lblRegistro.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblRegistro.setBounds(165, 335, 207, 20);
		panel.add(lblRegistro);

		lblInicioSesion = new JLabel("Inicio Sesión\r\n");
		lblInicioSesion.setBounds(159, 10, 207, 40);
		panel.add(lblInicioSesion);
		lblInicioSesion.setFont(new Font("Verdana", Font.PLAIN, 30));

		pwdLogin = new JPasswordField();
		pwdLogin.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				updateInicioSesion();
			}
		});

		pwdLogin.setText(textoInicialContraseña);
		pwdLogin.setForeground(colorApagado);
		pwdLogin.setBounds(103, 138, 305, 35);
		panel.add(pwdLogin);

		lblRespuesta = new JLabel("");
		lblRespuesta.setForeground(new Color(255, 0, 0));
		lblRespuesta.setBounds(133, 194, 233, 30);
		panel.add(lblRespuesta);

		pwdLogin.addFocusListener(new FocusAdapter() {
			/**
			 * es para que aparezca un texto inicial en el recuadro de la contraseña y
			 * cuando el usuario ponga el foco en el recuadro este texto desaparezca y no
			 * haya texto para que se peuda escribir
			 * 
			 * @param e
			 */
			@Override
			public void focusGained(FocusEvent e) {
				if (String.valueOf(pwdLogin.getPassword()).equals(textoInicialContraseña)) {
					pwdLogin.setText("");
					pwdLogin.setForeground(colorTextoNormal);
				}
			}

			@Override
			public void focusLost(FocusEvent e) {
				if (pwdLogin.getPassword().length == 0) {
					pwdLogin.setText(textoInicialContraseña);
					pwdLogin.setForeground(colorApagado);
				}
			}
		});

		lblFoto = new JLabel("");
		lblFoto.setIcon(new ImageIcon(_03_InicioSesion.class.getResource("/img/CampusUE.jpg")));
		lblFoto.setBounds(0, 0, 800, 600);
		contentPane.add(lblFoto);
	}

	/**
	 * Este metodo sirve para que el boton de iniciar sesion no este activo hasta
	 * que el usuario haya rellenado todos los campos
	 */
	private void updateInicioSesion() {

		if (txtCorreo.getText().length() == 0 || pwdLogin.getPassword().length == 0
				|| txtCorreo.getText().equals(textoInicialCorreo)
				|| String.valueOf(pwdLogin.getPassword()).equals(textoInicialContraseña)) {
			btnIniciarSesion.setEnabled(false);

		} else {
			btnIniciarSesion.setEnabled(true);
		}
	}

	public String getUsr() {

		return txtCorreo.getText();
	}

	public String getPwd() {
		return String.valueOf(pwdLogin.getPassword());
	}

	/**
	 * Segun los resultados de la base de datos este metodo decide a que ventana
	 * dirigir al usuario y que si se alcanzan los 3 fallos se cierre la aplicacion
	 * 
	 * @param ROL
	 */
	public void actualizar(String ROL) {

		if (!ROL.isEmpty()) {
			lblRespuesta.setText("");
			intentosFallidos = 0;
			miControlador.cambiarVentana(3, 6, 12);
		} else {
			intentosFallidos++;
			lblRespuesta.setText("Usuario o contraseña incorrectos");

		}
		if (intentosFallidos == 3) {
			System.exit(0);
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

	/**
	 * metodo que llama a otro metodo solo cuando pulsas el boton de iniciar sesion
	 * se ejecuta este metodo
	 */
	public void foto() {
		miControlador.getFotoPerfil2();
	}

}