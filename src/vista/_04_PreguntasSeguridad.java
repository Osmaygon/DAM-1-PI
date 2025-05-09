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

public class _04_PreguntasSeguridad extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JPanel panel;
	private JTextField txtContraseña;
	private JLabel lblCorreoElectronico;
	private JLabel lblPreguntasSeguridad;
	private JTextField txtRespuesta1;
	private JLabel lblPregunta;
	private JButton btnAyuda;
	private JButton btnComprobar;
	private JLabel lblPregunta_2;
	private JButton btnConfirmar;
	private JLabel lblPregunta_2_1;
	private JLabel lblRespuesta1;
	private JTextField txtRespuesta2;
	private JLabel lblFoto;

	public static void main(String[] args) {
		_04_PreguntasSeguridad frame = new _04_PreguntasSeguridad();
		frame.setVisible(true);
	}

	public _04_PreguntasSeguridad() {
		setTitle("PreguntasSeguridad");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnInicio = new JButton("Inicio");
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(4, 1);
			}
		});
		btnInicio.setBounds(10, 11, 142, 23);
		contentPane.add(btnInicio);
		lblPreguntasSeguridad = new JLabel("Preguntas de Seguridad");
		lblPreguntasSeguridad.setBounds(238, 49, 322, 40);
		contentPane.add(lblPreguntasSeguridad);
		lblPreguntasSeguridad.setFont(new Font("Tahoma", Font.PLAIN, 30));
		
		panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setForeground(new Color(128, 128, 128));
		panel.setBounds(100, 100, 600, 350);
		contentPane.add(panel);
		panel.setLayout(null);
		
		txtContraseña = new JTextField();
		txtContraseña.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtContraseña.setText("\r\n");
		txtContraseña.setBounds(157, 31, 419, 20);
		panel.add(txtContraseña);
		txtContraseña.setColumns(10);
		
		lblCorreoElectronico = new JLabel("Correo electrónico:");
		lblCorreoElectronico.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblCorreoElectronico.setBounds(35, 31, 120, 20);
		panel.add(lblCorreoElectronico);
		
		txtRespuesta1 = new JTextField();
		txtRespuesta1.setText("\r\n");
		txtRespuesta1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtRespuesta1.setColumns(10);
		txtRespuesta1.setBounds(125, 126, 451, 20);
		panel.add(txtRespuesta1);
		
		lblPregunta = new JLabel("Pregunta 1: ¿Cual es el nombre de tu perro?");
		lblPregunta.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPregunta.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPregunta.setBounds(35, 95, 541, 20);
		panel.add(lblPregunta);
		
		btnConfirmar = new JButton("Confirmar");
		btnConfirmar.setBackground(new Color(255, 128, 128)); 
		btnConfirmar.setOpaque(true);
		btnConfirmar.setBorderPainted(false);
		btnConfirmar.setForeground(new Color(0, 0, 0));
		btnConfirmar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnConfirmar.setBounds(456, 61, 120, 23);
		panel.add(btnConfirmar);
		
		btnAyuda = new JButton("Ayuda");
		btnAyuda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(4, 0);
			}
		});
		btnAyuda.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAyuda.setBounds(35, 229, 120, 20);
		panel.add(btnAyuda);
		
		btnComprobar = new JButton("Comprobar");
		btnComprobar.setBackground(new Color(255, 128, 128)); 
		btnComprobar.setOpaque(true);
		btnComprobar.setBorderPainted(false);
		btnComprobar.setForeground(new Color(0, 0, 0));
		btnComprobar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(4, 5);
			}
		});
		btnComprobar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnComprobar.setBounds(456, 229, 120, 20);
		panel.add(btnComprobar);
		
		lblPregunta_2 = new JLabel("Pregunta 2: ¿Cual es el nombre de tu abuela por parte de madre?");
		lblPregunta_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPregunta_2.setBounds(35, 157, 541, 20);
		panel.add(lblPregunta_2);
		
		lblRespuesta1 = new JLabel("Respuesta 1:");
		lblRespuesta1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblRespuesta1.setBounds(35, 126, 120, 20);
		panel.add(lblRespuesta1);
		
		lblPregunta_2_1 = new JLabel("Respuesta 2:");
		lblPregunta_2_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPregunta_2_1.setBounds(35, 188, 120, 20);
		panel.add(lblPregunta_2_1);
		
		txtRespuesta2 = new JTextField();
		txtRespuesta2.setText("\r\n");
		txtRespuesta2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtRespuesta2.setColumns(10);
		txtRespuesta2.setBounds(125, 188, 451, 20);
		panel.add(txtRespuesta2);
		
		lblFoto = new JLabel("");
		lblFoto.setIcon(new ImageIcon(_04_PreguntasSeguridad.class.getResource("/img/CampusUE.jpg")));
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
