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

public class _04_PreguntasSeguridad extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JPanel panel;
	private JTextField txtCorreo;
	private JLabel lblCorreoElectronico;
	private JLabel lblPreguntasSeguridad;
	private JTextField txtRespuesta1;
	private JLabel lblPregunta_1;
	private JButton btnAyuda;
	private JButton btnComprobar;
	private JLabel lblPregunta_2;
	private JButton btnConfirmar;
	private JLabel lblRespuesta_2;
	private JLabel lblRespuesta_1;
	private JTextField txtRespuesta2;
	private JLabel lblFoto;
	private JLabel lblErrorCorreo;
	private JLabel lblErrorRespuestas;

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
				miControlador.cambiarVentana(4, 1, -1);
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

		txtCorreo = new JTextField();
		txtCorreo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtCorreo.setBounds(157, 31, 419, 20);
		panel.add(txtCorreo);
		txtCorreo.setColumns(10);

		lblCorreoElectronico = new JLabel("Correo electrónico:");
		lblCorreoElectronico.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblCorreoElectronico.setBounds(35, 31, 120, 20);
		panel.add(lblCorreoElectronico);

		txtRespuesta1 = new JTextField();
		txtRespuesta1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtRespuesta1.setColumns(10);
		txtRespuesta1.setBounds(125, 126, 451, 20);
		panel.add(txtRespuesta1);

		lblPregunta_1 = new JLabel("Pregunta 1: ");
		lblPregunta_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPregunta_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPregunta_1.setBounds(35, 95, 541, 20);
		panel.add(lblPregunta_1);

		btnConfirmar = new JButton("Confirmar");
		btnConfirmar.setBackground(new Color(255, 128, 128));
		btnConfirmar.setOpaque(true);
		btnConfirmar.setBorderPainted(false);
		btnConfirmar.setForeground(new Color(0, 0, 0));
		btnConfirmar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (txtCorreo.getText().isEmpty()) {
					lblErrorCorreo.setText("Error: Falta correo electrónico.");
				} else if (miControlador.comprobarUsr(txtCorreo.getText().toLowerCase())) {
					lblErrorCorreo.setText("Error: Usuario incorrecto.");
				} else {
					lblErrorCorreo.setText("");
					String[] preguntas = new String[2];
					preguntas = miControlador.getPreguntasSeguridad(txtCorreo.getText());
					lblPregunta_1.setText("Pregunta 1: " + preguntas[0]);
					lblPregunta_2.setText("Pregunta 2: " + preguntas[1]);
					btnComprobar.setEnabled(true);
				}
			}
		});
		btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnConfirmar.setBounds(456, 61, 120, 23);
		panel.add(btnConfirmar);

		btnAyuda = new JButton("Ayuda");
		btnAyuda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.actualizarTablas();
				miControlador.cambiarVentana(4, 0, -1);
			}
		});
		btnAyuda.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAyuda.setBounds(35, 229, 120, 20);
		panel.add(btnAyuda);

		btnComprobar = new JButton("Comprobar");
		btnComprobar.setEnabled(false);
		btnComprobar.setBackground(new Color(255, 128, 128));
		btnComprobar.setOpaque(true);
		btnComprobar.setBorderPainted(false);
		btnComprobar.setForeground(new Color(0, 0, 0));
		btnComprobar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (miControlador.comprobarRespuestas(txtCorreo.getText(), txtRespuesta1.getText(),
						txtRespuesta2.getText())) {
					lblErrorRespuestas.setText("");
					miControlador.cambiarVentana(4, 5, -1);
				} else {
					lblErrorRespuestas.setText("Error: Respuestas o respuestas incorrectas.");
				}
			}
		});
		btnComprobar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnComprobar.setBounds(456, 229, 120, 20);
		panel.add(btnComprobar);

		lblPregunta_2 = new JLabel("Pregunta 2: ");
		lblPregunta_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPregunta_2.setBounds(35, 157, 541, 20);
		panel.add(lblPregunta_2);

		lblRespuesta_1 = new JLabel("Respuesta 1:");
		lblRespuesta_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblRespuesta_1.setBounds(35, 126, 120, 20);
		panel.add(lblRespuesta_1);

		lblRespuesta_2 = new JLabel("Respuesta 2:");
		lblRespuesta_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblRespuesta_2.setBounds(35, 188, 120, 20);
		panel.add(lblRespuesta_2);

		txtRespuesta2 = new JTextField();
		txtRespuesta2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtRespuesta2.setColumns(10);
		txtRespuesta2.setBounds(125, 188, 451, 20);
		panel.add(txtRespuesta2);

		lblErrorCorreo = new JLabel("");
		lblErrorCorreo.setForeground(new Color(255, 0, 0));
		lblErrorCorreo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblErrorCorreo.setBounds(35, 62, 411, 23);
		panel.add(lblErrorCorreo);

		lblErrorRespuestas = new JLabel("");
		lblErrorRespuestas.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblErrorRespuestas.setForeground(new Color(255, 0, 0));
		lblErrorRespuestas.setBounds(171, 229, 275, 19);
		panel.add(lblErrorRespuestas);

		lblFoto = new JLabel("");
		lblFoto.setIcon(new ImageIcon(_04_PreguntasSeguridad.class.getResource("/img/CampusUE.jpg")));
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
}
