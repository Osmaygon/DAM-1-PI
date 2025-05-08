// @Autor: Oscar Fernandez 
package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;

public class _05_NuevaContraseña extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JPanel panel;
	private JTextField txtContraseña;
	private JLabel lblContraseña;
	private JLabel lblNuevaContraseña;
	private JTextField txtRepetirContraseña;
	private JLabel lblRepetirContraseña;
	private JLabel lblFoto;

	public static void main(String[] args) {
		_05_NuevaContraseña frame = new _05_NuevaContraseña();
		frame.setVisible(true);
	}

	public _05_NuevaContraseña() {
		setTitle("NuevaContraseña");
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
				miControlador.cambiarVentana(5, 0);
			}
		});
		btnInicio.setBounds(10, 11, 142, 23);
		contentPane.add(btnInicio);
		
		lblNuevaContraseña = new JLabel("Nueva Contraseña");
		lblNuevaContraseña.setBounds(275, 50, 250, 40);
		contentPane.add(lblNuevaContraseña);
		lblNuevaContraseña.setFont(new Font("Tahoma", Font.PLAIN, 30));
		
		panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setForeground(new Color(128, 128, 128));
		panel.setBounds(100, 100, 600, 350);
		contentPane.add(panel);
		panel.setLayout(null);
		
		txtContraseña = new JTextField();
		txtContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtContraseña.setText("\r\n");
		txtContraseña.setBounds(174, 31, 303, 20);
		panel.add(txtContraseña);
		txtContraseña.setColumns(10);
		
		lblContraseña = new JLabel("Contraseña:");
		lblContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblContraseña.setBounds(35, 31, 120, 20);
		panel.add(lblContraseña);
		
		txtRepetirContraseña = new JTextField();
		txtRepetirContraseña.setText("\r\n");
		txtRepetirContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtRepetirContraseña.setColumns(10);
		txtRepetirContraseña.setBounds(174, 62, 303, 20);
		panel.add(txtRepetirContraseña);
		
		lblRepetirContraseña = new JLabel("Repetir Contraseña:");
		lblRepetirContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblRepetirContraseña.setBounds(35, 62, 140, 20);
		panel.add(lblRepetirContraseña);
		
		JButton btnVer2 = new JButton("");
		btnVer2.setBackground(new Color(255, 255, 255));
		btnVer2.setForeground(new Color(255, 255, 255));
		btnVer2.setOpaque(true);
		btnVer2.setBorderPainted(false);
		btnVer2.setForeground(new Color(0, 0, 0));
		btnVer2.setIcon(new ImageIcon(_05_NuevaContraseña.class.getResource("/img/Ver3.jpg")));
		btnVer2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnVer2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVer2.setBounds(487, 31, 89, 22);
		panel.add(btnVer2);
		
		JButton btnVer = new JButton("");
		btnVer.setIcon(new ImageIcon(_05_NuevaContraseña.class.getResource("/img/Ver3.jpg")));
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
		
		JButton btnConfirmar = new JButton("Confirmar");
		btnConfirmar.setBackground(new Color(255, 128, 128)); 
		btnConfirmar.setOpaque(true);
		btnConfirmar.setBorderPainted(false);
		btnConfirmar.setForeground(new Color(0, 0, 0));
		btnConfirmar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(5, 6);
			}
		});
		btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnConfirmar.setBounds(433, 111, 143, 23);
		panel.add(btnConfirmar);
		
		lblFoto = new JLabel("");
		lblFoto.setIcon(new ImageIcon(_05_NuevaContraseña.class.getResource("/img/CampusUE.jpg")));
		lblFoto.setBounds(0, -15, 800, 600);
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
