//@Author: Victor Fernández
package vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import configuracion.ConfiguracionBD;
import controlador.Controlador;
import modelo.Modelo;

public class _15_VentanaConfiguracion extends JFrame implements Vista {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;
	private JTextField txtUsuario;
	private JTextField txtPassword;
	private JTextField txtUrl;
	private JLabel lblUsuario;
	private JLabel lblPassword;
	private JLabel lblUrl;
	private JButton btnGuardar;
	private JButton btnCancelar;

	private Modelo miModelo;
	private Controlador miControlador;

	public _15_VentanaConfiguracion() {
		setTitle("Configuración de Base de Datos");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		
		lblUsuario = new JLabel("Usuario:");
		lblUsuario.setBounds(30, 30, 150, 25);
		contentPane.add(lblUsuario);

		txtUsuario = new JTextField();
		txtUsuario.setBounds(180, 30, 200, 25);
		contentPane.add(txtUsuario);
		txtUsuario.setColumns(10);

		
		lblPassword = new JLabel("Contraseña:");
		lblPassword.setBounds(30, 70, 150, 25);
		contentPane.add(lblPassword);

		txtPassword = new JTextField();
		txtPassword.setBounds(180, 70, 200, 25);
		contentPane.add(txtPassword);
		txtPassword.setColumns(10);

		
		lblUrl = new JLabel("URL de conexión:");
		lblUrl.setBounds(30, 110, 150, 25);
		contentPane.add(lblUrl);

		txtUrl = new JTextField();
		txtUrl.setBounds(180, 110, 200, 25);
		contentPane.add(txtUrl);
		txtUrl.setColumns(10);

		
		btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(30, 160, 150, 30);
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				guardarConfiguracion();
				miControlador.cambiarVentana(15, 3, -1);
			}
		});
		contentPane.add(btnGuardar);

		
		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(230, 160, 150, 30);
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(15, 3, -1);
			}
		});
		contentPane.add(btnCancelar);

		cargarConfiguracion();
		setSize(450, 260);
		
		
	}

	/**
	 * Carga la configuración actual desde el archivo config.ini y la muestra
	 * en los campos de texto.
	 */
	private void cargarConfiguracion() {
		Map<String, String> config = ConfiguracionBD.leerConfiguracion();
		txtUsuario.setText(config.getOrDefault("usr", ""));
		txtPassword.setText(config.getOrDefault("pwd", ""));
		txtUrl.setText(config.getOrDefault("url", ""));
	}

	/**
	 * Valida los campos y guarda la configuración usando la clase ConfiguracionBD.
	 * Muestra un mensaje de éxito o error según corresponda.
	 */
	private void guardarConfiguracion() {
		String usr = txtUsuario.getText().trim();
		String pwd = txtPassword.getText().trim();
		String url = txtUrl.getText().trim();

		// Validación de campos obligatorios
		if (usr.isEmpty() || url.isEmpty()) {
			JOptionPane.showMessageDialog(this,
					"El usuario y la URL no pueden estar vacíos.",
					"Error",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		// Guardar configuración
		ConfiguracionBD.guardarConfiguracion(usr, pwd, url);

		// Mostrar mensaje de confirmación
		JOptionPane.showMessageDialog(this,
				"Configuración guardada correctamente.",
				"Éxito",
				JOptionPane.INFORMATION_MESSAGE);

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
