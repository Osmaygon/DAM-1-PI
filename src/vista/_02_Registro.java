// @Autor: Oscar Fernandez 
package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.ImageIcon;

public class _02_Registro extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JPanel panel;
	private JTextField txtContraseña;
	private JLabel lblCorreoElectronico;
	private JLabel lblRegistroUsuario;
	private JTextField txtRepetirContraseña;
	private JLabel lblContraseña;
	private JButton btnRegistrarse;
	private JLabel lblRepetirContrasea;
	private JTextField txtRepetirContraseña_2;
	private JButton btnVer_2;
	private JButton btnAyuda;
	private JButton btnAyuda_2;
	private JLabel lblPreguntaSeguridad;
	private JLabel lblPreguntaSeguridad_1;
	private JTextField textField;
	private JLabel lblRespuesta;
	private JLabel lblRespuesta_1;
	private JTextField textField_2;
	private JRadioButton rdbtnUsuario;
	private JRadioButton rdbtnAdministrador;
	private JLabel lblContraseaDeAdmin;
	private JTextField textField_1;
	private JLabel lblFoto;

	public static void main(String[] args) {
		_02_Registro frame = new _02_Registro();
		frame.setVisible(true);
	}

	public _02_Registro() {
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
				miControlador.cambiarVentana(2, 1);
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
		panel.setBounds(100, 100, 600, 350);
		contentPane.add(panel);
		panel.setLayout(null);
		
		txtContraseña = new JTextField();
		txtContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtContraseña.setText("\r\n");
		txtContraseña.setBounds(174, 31, 402, 20);
		panel.add(txtContraseña);
		txtContraseña.setColumns(10);
		
		lblCorreoElectronico = new JLabel("Correo electrónico:");
		lblCorreoElectronico.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblCorreoElectronico.setBounds(35, 31, 120, 20);
		panel.add(lblCorreoElectronico);
		
		txtRepetirContraseña = new JTextField();
		txtRepetirContraseña.setText("\r\n");
		txtRepetirContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtRepetirContraseña.setColumns(10);
		txtRepetirContraseña.setBounds(174, 62, 303, 20);
		panel.add(txtRepetirContraseña);
		
		lblContraseña = new JLabel("Contraseña:");
		lblContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblContraseña.setBounds(35, 62, 140, 20);
		panel.add(lblContraseña);
		
		JButton btnVer = new JButton("");
		btnVer.setBackground(new Color(255, 255, 255));
		btnVer.setForeground(new Color(255, 255, 255));
		btnVer.setOpaque(true);
		btnVer.setBorderPainted(false);
		btnVer.setForeground(new Color(0, 0, 0));
		btnVer.setIcon(new ImageIcon(_02_Registro.class.getResource("/img/Ver3.jpg")));
		btnVer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnVer.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVer.setBounds(487, 61, 89, 23);
		panel.add(btnVer);
		
		btnRegistrarse = new JButton("Registrarse");
		btnRegistrarse.setBackground(new Color(255, 128, 128)); 
		btnRegistrarse.setOpaque(true);
		btnRegistrarse.setBorderPainted(false);
		btnRegistrarse.setForeground(new Color(0, 0, 0));
		btnRegistrarse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(2, 6);
				
			}
		});
		btnRegistrarse.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnRegistrarse.setBounds(429, 315, 147, 22);
		panel.add(btnRegistrarse);
		
		lblRepetirContrasea = new JLabel("Repetir Contraseña:");
		lblRepetirContrasea.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblRepetirContrasea.setBounds(35, 93, 140, 20);
		panel.add(lblRepetirContrasea);
		
		txtRepetirContraseña_2 = new JTextField();
		txtRepetirContraseña_2.setText("\r\n");
		txtRepetirContraseña_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtRepetirContraseña_2.setColumns(10);
		txtRepetirContraseña_2.setBounds(174, 93, 303, 20);
		panel.add(txtRepetirContraseña_2);
		
		btnVer_2 = new JButton("");
		btnVer_2.setIcon(new ImageIcon(_02_Registro.class.getResource("/img/Ver3.jpg")));
		btnVer_2.setBackground(new Color(255, 255, 255));
		btnVer_2.setForeground(new Color(255, 255, 255));
		btnVer_2.setOpaque(true);
		btnVer_2.setBorderPainted(false);
		btnVer_2.setForeground(new Color(0, 0, 0));
		btnVer_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnVer_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVer_2.setBounds(487, 92, 89, 23);
		panel.add(btnVer_2);
		
		JComboBox comboBoxPregunta1Pregunta1 = new JComboBox();
		comboBoxPregunta1Pregunta1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		comboBoxPregunta1Pregunta1.setModel(new DefaultComboBoxModel(new String[] {"Pregunta1", "Pregunta2"}));
		comboBoxPregunta1Pregunta1.setBounds(193, 183, 284, 20);
		panel.add(comboBoxPregunta1Pregunta1);
		
		JComboBox comboBoxPregunta2 = new JComboBox();
		comboBoxPregunta2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		comboBoxPregunta2.setModel(new DefaultComboBoxModel(new String[] {"Pregunta1", "Pregunta2"}));
		comboBoxPregunta2.setBounds(193, 124, 284, 20);
		panel.add(comboBoxPregunta2);
		
		btnAyuda = new JButton("Ayuda");
		btnAyuda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(2, 0);
			}
		});
		btnAyuda.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAyuda.setBounds(487, 182, 89, 23);
		panel.add(btnAyuda);
		
		btnAyuda_2 = new JButton("Ayuda");
		btnAyuda_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(2, 0);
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
		
		textField = new JTextField();
		textField.setText("\r\n");
		textField.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textField.setColumns(10);
		textField.setBounds(174, 155, 402, 20);
		panel.add(textField);
		
		lblRespuesta = new JLabel("1ª Respuesta:");
		lblRespuesta.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblRespuesta.setBounds(35, 155, 148, 20);
		panel.add(lblRespuesta);
		
		lblRespuesta_1 = new JLabel("2ª Respuesta:");
		lblRespuesta_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblRespuesta_1.setBounds(35, 214, 148, 20);
		panel.add(lblRespuesta_1);
		
		textField_2 = new JTextField();
		textField_2.setText("\r\n");
		textField_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textField_2.setColumns(10);
		textField_2.setBounds(174, 214, 402, 20);
		panel.add(textField_2);
		
		rdbtnUsuario = new JRadioButton("Usuario");
		rdbtnUsuario.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rdbtnUsuario.setBounds(35, 259, 120, 23);
		panel.add(rdbtnUsuario);
		
		rdbtnAdministrador = new JRadioButton("Administrador");
		rdbtnAdministrador.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rdbtnAdministrador.setBounds(35, 285, 120, 23);
		panel.add(rdbtnAdministrador);
		
		lblContraseaDeAdmin = new JLabel("Contraseña de Admin:");
		lblContraseaDeAdmin.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblContraseaDeAdmin.setBounds(35, 315, 140, 20);
		panel.add(lblContraseaDeAdmin);
		
		textField_1 = new JTextField();
		textField_1.setText("\r\n");
		textField_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textField_1.setColumns(10);
		textField_1.setBounds(174, 317, 245, 20);
		panel.add(textField_1);
		
		JCheckBox checkBoxCAPTCHA = new JCheckBox("CAPTCHA");
		checkBoxCAPTCHA.setFont(new Font("Tahoma", Font.PLAIN, 14));
		checkBoxCAPTCHA.setBounds(429, 285, 147, 23);
		panel.add(checkBoxCAPTCHA);
		
		JCheckBox chckbxMayorDe16 = new JCheckBox("Mayor de 16");
		chckbxMayorDe16.setFont(new Font("Tahoma", Font.PLAIN, 14));
		chckbxMayorDe16.setBounds(429, 259, 147, 23);
		panel.add(chckbxMayorDe16);
		
		lblFoto = new JLabel("");
		lblFoto.setIcon(new ImageIcon(_02_Registro.class.getResource("/img/CampusUE.jpg")));
		lblFoto.setBounds(0, 0, 800, 600);
		contentPane.add(lblFoto);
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
