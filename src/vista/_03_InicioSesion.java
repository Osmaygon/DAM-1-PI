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
import javax.swing.ImageIcon;

public class _03_InicioSesion extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JPanel panel;
	private JTextField txtContraseña;
	private JLabel lblCorreoElectronico;
	private JLabel lblInicioSesion;
	private JTextField txtRepetirContraseña;
	private JLabel lblContraseña;
	private JButton btnOlvidoContraseña;
	private JButton btnRegistroSesion;
	private JLabel lblFoto;

	public static void main(String[] args) {
		_03_InicioSesion frame = new _03_InicioSesion();
		frame.setVisible(true);
	}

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
				miControlador.cambiarVentana(3, 1);
			}
		});
		btnInicio.setBounds(10, 11, 142, 23);
		contentPane.add(btnInicio);
		
		lblInicioSesion = new JLabel("Inicio Sesión\r\n");
		lblInicioSesion.setBounds(323, 49, 173, 40);
		contentPane.add(lblInicioSesion);
		lblInicioSesion.setFont(new Font("Tahoma", Font.PLAIN, 30));
		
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
		
		lblCorreoElectronico = new JLabel("Correo electrónico");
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
		btnVer.setIcon(new ImageIcon(_03_InicioSesion.class.getResource("/img/Ver3.jpg")));
		btnVer.setBackground(new Color(255, 255, 255));
		btnVer.setForeground(new Color(255, 255, 255));
		btnVer.setOpaque(true);
		btnVer.setBorderPainted(false);
		btnVer.setForeground(new Color(0, 0, 0));
		btnVer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnVer.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVer.setBounds(487, 61, 89, 23);
		panel.add(btnVer);
		
		JButton btnIniciarSesion = new JButton("Iniciar Sesión");
		btnIniciarSesion.setBackground(new Color(255, 128, 128)); 
		btnIniciarSesion.setOpaque(true);
		btnIniciarSesion.setBorderPainted(false);
		btnIniciarSesion.setForeground(new Color(0, 0, 0));
		btnIniciarSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(3, 6);
			}
		});
		btnIniciarSesion.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnIniciarSesion.setBounds(433, 111, 143, 23);
		panel.add(btnIniciarSesion);
		
		btnOlvidoContraseña = new JButton("Olvido de Contraseña");
		btnOlvidoContraseña.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(3, 4);
			}
		});
		btnOlvidoContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnOlvidoContraseña.setBounds(35, 301, 165, 20);
		panel.add(btnOlvidoContraseña);
		
		btnRegistroSesion = new JButton("Registro de sesión");
		btnRegistroSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(3, 2);
			}
		});
		btnRegistroSesion.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnRegistroSesion.setBounds(411, 301, 165, 20);
		panel.add(btnRegistroSesion);
		
		lblFoto = new JLabel("");
		lblFoto.setIcon(new ImageIcon(_03_InicioSesion.class.getResource("/img/CampusUE.jpg")));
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
