// @Autor: Oscar Mayoral 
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
import javax.swing.JPasswordField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class _05_NuevaContraseña extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JPanel panel;
	private JLabel lblContraseña;
	private JLabel lblNuevaContraseña;
	private JLabel lblRepetirContraseña;
	private JLabel lblFoto;
	private JPasswordField pwd_1;
	private JPasswordField pwd_2;
	private JButton btnConfirmar;
	private JLabel lblErrorMsg;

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
				miControlador.cambiarVentana(5, 1, -1);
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

		lblContraseña = new JLabel("Contraseña:");
		lblContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblContraseña.setBounds(35, 31, 120, 20);
		panel.add(lblContraseña);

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

		btnConfirmar = new JButton("Confirmar");
		btnConfirmar.setEnabled(false);
		btnConfirmar.setBackground(new Color(255, 128, 128));
		btnConfirmar.setOpaque(true);
		btnConfirmar.setBorderPainted(false);
		btnConfirmar.setForeground(new Color(0, 0, 0));
		btnConfirmar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!String.valueOf(pwd_1.getPassword()).equals(String.valueOf(pwd_2.getPassword()))) {
					lblErrorMsg.setText("Error: Las contraseñas no son iguales.");
				} else {
					miControlador.setNewPwd(String.valueOf(pwd_1.getPassword()));
					miControlador.login(miControlador.getUsrActual(), String.valueOf(pwd_1.getPassword()));
				}
			}
		});
		btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnConfirmar.setBounds(433, 111, 143, 23);
		panel.add(btnConfirmar);

		pwd_1 = new JPasswordField();
		pwd_1.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				actualizarBtnConfirmar();
			}
		});
		pwd_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		pwd_1.setBounds(174, 31, 303, 20);
		panel.add(pwd_1);

		pwd_2 = new JPasswordField();
		pwd_2.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				actualizarBtnConfirmar();
			}
		});
		pwd_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		pwd_2.setBounds(174, 62, 303, 20);
		panel.add(pwd_2);

		lblErrorMsg = new JLabel("");
		lblErrorMsg.setForeground(new Color(255, 0, 0));
		lblErrorMsg.setBounds(35, 114, 388, 20);
		panel.add(lblErrorMsg);

		lblFoto = new JLabel("");
		lblFoto.setIcon(new ImageIcon(_05_NuevaContraseña.class.getResource("/img/CampusUE.jpg")));
		lblFoto.setBounds(0, -15, 800, 600);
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

	/**
	 * actualiza el boton de confirmar solo si estan rellenos los campos
	 */
	private void actualizarBtnConfirmar() {
		if (String.valueOf(pwd_1.getPassword()).isEmpty() || String.valueOf(pwd_2.getPassword()).isEmpty()) {
			btnConfirmar.setEnabled(false);
		} else {
			btnConfirmar.setEnabled(true);
		}
	}

}
