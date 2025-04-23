// @Autor: Oscar Mayoral 
package vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class _00_Lanzadera extends JFrame implements Vista{
	
	private Controlador miControlador;
	private Modelo miModelo;
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnPPSinSesion;
	private JButton btnRegistro;
	private JButton btnInicioSesion;
	private JButton btnPreguntasSeguridad;
	private JButton btnNuevaContraseña;
	private JButton btnPPSesionUsuario;
	private JButton btnMisIncidencias;
	private JButton btnCrearIncidencia;
	private JButton btnNotificaciones;
	private JButton btnPerfilUsuario;
	private JButton btnIncidenciaIndividual;
	private JButton btnPPSesionAdmin;
	private JButton btnEstadisticas;
	private JButton btnAyuda;

	public static void main(String[] args) {
		_00_Lanzadera frame = new _00_Lanzadera();
		frame.setVisible(true);
	}

	public _00_Lanzadera() {
		setTitle("_00_Lanzadera");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnPPSinSesion = new JButton("01_PaginaPrincipalSinSesion");
		btnPPSinSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 1);
			}
		});
		btnPPSinSesion.setBounds(10, 11, 250, 23);
		contentPane.add(btnPPSinSesion);
		
		btnRegistro = new JButton("02_Registro");
		btnRegistro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 2);
			}
		});
		btnRegistro.setBounds(270, 11, 250, 23);
		contentPane.add(btnRegistro);
		
		btnInicioSesion = new JButton("03_InicioSesion");
		btnInicioSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 3);
			}
		});
		btnInicioSesion.setBounds(10, 45, 250, 23);
		contentPane.add(btnInicioSesion);
		
		btnPreguntasSeguridad = new JButton("04_PreguntasSeguridad");
		btnPreguntasSeguridad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 4);
			}
		});
		btnPreguntasSeguridad.setBounds(270, 45, 250, 23);
		contentPane.add(btnPreguntasSeguridad);
		
		btnNuevaContraseña = new JButton("05_NuevaContraseña");
		btnNuevaContraseña.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 5);
			}
		});
		btnNuevaContraseña.setBounds(10, 79, 250, 23);
		contentPane.add(btnNuevaContraseña);
		
		btnPPSesionUsuario = new JButton("06_PaginaPrincipalSesionUsuario");
		btnPPSesionUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 6);
			}
		});
		btnPPSesionUsuario.setBounds(270, 79, 250, 23);
		contentPane.add(btnPPSesionUsuario);
		
		btnMisIncidencias = new JButton("07_MisIncidencias");
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 7);
			}
		});
		btnMisIncidencias.setBounds(10, 113, 250, 23);
		contentPane.add(btnMisIncidencias);
		
		btnCrearIncidencia = new JButton("08_CrearIncidencia");
		btnCrearIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 8);
			}
		});
		btnCrearIncidencia.setBounds(270, 113, 250, 23);
		contentPane.add(btnCrearIncidencia);
		
		btnNotificaciones = new JButton("09_Notificaciones");
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 9);
			}
		});
		btnNotificaciones.setBounds(10, 147, 250, 23);
		contentPane.add(btnNotificaciones);
		
		btnPerfilUsuario = new JButton("10_PerfilUsuario");
		btnPerfilUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 10);
			}
		});
		btnPerfilUsuario.setBounds(270, 147, 250, 23);
		contentPane.add(btnPerfilUsuario);
		
		btnIncidenciaIndividual = new JButton("11_IncidenciaIndividual");
		btnIncidenciaIndividual.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 11);
			}
		});
		btnIncidenciaIndividual.setBounds(10, 181, 250, 23);
		contentPane.add(btnIncidenciaIndividual);
		
		btnPPSesionAdmin = new JButton("12_PaginaPrincipalSesionAdmin");
		btnPPSesionAdmin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 12);
			}
		});
		btnPPSesionAdmin.setBounds(270, 181, 250, 23);
		contentPane.add(btnPPSesionAdmin);
		
		btnEstadisticas = new JButton("13_Estadisticas");
		btnEstadisticas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 13);
			}
		});
		btnEstadisticas.setBounds(10, 215, 250, 23);
		contentPane.add(btnEstadisticas);
		
		btnAyuda = new JButton("14_Ayuda");
		btnAyuda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(0, 14);
			}
		});
		btnAyuda.setBounds(270, 215, 250, 23);
		contentPane.add(btnAyuda);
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
