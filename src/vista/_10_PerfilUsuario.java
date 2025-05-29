//Author: Victor Fdez
package vista;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;

public class _10_PerfilUsuario extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JTextField txtNombreDePerfil;
	private JTextField txtCampusMatriculado;
	private JTextField txtContraseaPosibilidad;
	private JTextField txtRespuestaEditable;
	private JTextField txtRespuestaEditable_1;
	private JButton btnMisIncidencias;
	private JButton btnReportarIncidencia;
	private JButton btnNotificaciones;
	private JComboBox comboBoxPreg1;
	private JComboBox comboBoxPreg2;
	private String[]datos = new String [3];
	private String[]datosPreg = new String [5];
	private String[]datosResp = new String [2];
	private JButton btnFotoPerfil;
	private JButton btnNewButton;
	private JButton btnCerrarSesion;
	
	public _10_PerfilUsuario() {
		setTitle("PerfilUsuario");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnInicio = new JButton("Inicio");
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(10, 6, 12);
			}
		});
		btnInicio.setBounds(10, 23, 120, 23);
		contentPane.add(btnInicio);

		btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(10, 7, -1);
			}
		});
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);

		btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(10, 8, -1);
			}
		});
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);

		btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(10, 9, -1);
			}
		});
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);

		txtNombreDePerfil = new JTextField();
		txtNombreDePerfil.setText("Nombre de Perfil - Predefinido (Correo electrónico)");
		txtNombreDePerfil.setBounds(221, 213, 331, 20);
		contentPane.add(txtNombreDePerfil);
		txtNombreDePerfil.setColumns(10);

		txtCampusMatriculado = new JTextField();
		txtCampusMatriculado.setText("Campus en el que esté matriculado");
		txtCampusMatriculado.setColumns(10);
		txtCampusMatriculado.setBounds(221, 244, 331, 20);
		contentPane.add(txtCampusMatriculado);

		btnFotoPerfil = new JButton("");
		btnFotoPerfil.setIcon(new ImageIcon(_10_PerfilUsuario.class.getResource("/img/imgPerfilUsuGrande.png")));
		btnFotoPerfil.setBounds(335, 97, 105, 105);
		contentPane.add(btnFotoPerfil);
		btnFotoPerfil.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        JFileChooser fileChooser = new JFileChooser();
		        int result = fileChooser.showOpenDialog(_10_PerfilUsuario.this);

		        if (result == JFileChooser.APPROVE_OPTION) {
		            File selectedFile = fileChooser.getSelectedFile();

		            // Mostrar imagen en el botón
		            ImageIcon icon = new ImageIcon(selectedFile.getAbsolutePath());
		            Image img = icon.getImage().getScaledInstance(btnFotoPerfil.getWidth(), btnFotoPerfil.getHeight(), Image.SCALE_SMOOTH);
		            btnFotoPerfil.setIcon(new ImageIcon(img));

		            // Guardar imagen en la base de datos (ruta o bytes)
		            String correo = txtNombreDePerfil.getText();
		            miControlador.actualizarFotoPerfil(selectedFile, correo);
		        }
		    }
		});

		btnNewButton = new JButton("Confirmar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String usr = txtNombreDePerfil.getText();
				String campus = txtCampusMatriculado.getText();
				String pwd = txtContraseaPosibilidad.getText();
				miModelo.actualizarDatosPerfil(usr, pwd, campus);
				String textoPreg1 = (String) comboBoxPreg1.getSelectedItem();
		        String textoPreg2 = (String) comboBoxPreg2.getSelectedItem();
		        String resp1 = txtRespuestaEditable.getText();
		        String resp2 = txtRespuestaEditable_1.getText();
		        int id1 = miModelo.getIdPreguntaPorTexto(textoPreg1);
		        int id2 = miModelo.getIdPreguntaPorTexto(textoPreg2);
		        
		        if (id1 != -1 && id2 != -1) {
		            boolean actualizado = miModelo.actualizarPreguntasYRespuestas(usr, new int[]{id1, id2}, new String[]{resp1, resp2});
		            if (actualizado) {
		                JOptionPane.showMessageDialog(null, "Datos actualizados correctamente.");
		            } else {
		                JOptionPane.showMessageDialog(null, "Error al actualizar.");
		            }
		        }
				}
		});
		btnNewButton.setBounds(440, 442, 112, 23);
		contentPane.add(btnNewButton);

		txtContraseaPosibilidad = new JTextField();
		txtContraseaPosibilidad.setText("Contraseña - Posibilidad de ser editada");
		txtContraseaPosibilidad.setColumns(10);
		txtContraseaPosibilidad.setBounds(221, 275, 331, 20);
		contentPane.add(txtContraseaPosibilidad);

		txtRespuestaEditable = new JTextField();
		txtRespuestaEditable.setText("Respuesta (1) Editable");
		txtRespuestaEditable.setColumns(10);
		txtRespuestaEditable.setBounds(221, 337, 331, 20);
		contentPane.add(txtRespuestaEditable);

		txtRespuestaEditable_1 = new JTextField();
		txtRespuestaEditable_1.setText("Respuesta (2) Editable");
		txtRespuestaEditable_1.setColumns(10);
		txtRespuestaEditable_1.setBounds(221, 402, 331, 20);
		contentPane.add(txtRespuestaEditable_1);

		comboBoxPreg1 = new JComboBox();
		comboBoxPreg1.setBounds(221, 306, 331, 23);
		contentPane.add(comboBoxPreg1);

		comboBoxPreg2 = new JComboBox();
		comboBoxPreg2.setBounds(221, 368, 331, 23);
		contentPane.add(comboBoxPreg2);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 0, 0));
		panel.setForeground(new Color(255, 0, 0));
		panel.setBounds(80, 80, 619, 424);
		contentPane.add(panel);
		panel.setLayout(null);
		
		btnCerrarSesion = new JButton("Cerrar Sesión");
		btnCerrarSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miModelo.cerrarSesion();
				miControlador.cambiarVentana(10, 1, -1);
			}
		});
		btnCerrarSesion.setBounds(656, 23, 120, 23);
		contentPane.add(btnCerrarSesion);
	}

	@Override
	public void setModelo(Modelo miModelo) {
		this.miModelo = miModelo;
	}

	@Override
	public void setControlador(Controlador miControlador) {
		this.miControlador = miControlador;
	}
	
	public void cargarDatosUsuario() {
			datos = miModelo.obtenerDatosPerfil(); // usr, campus
			txtNombreDePerfil.setText(datos[0]);
			txtCampusMatriculado.setText(datos[1]);
			
			ImageIcon foto = miModelo.getFotoPerfil(datos[0]); // datos[0] = correo
			if (foto != null) {
			    Image img = foto.getImage().getScaledInstance(btnFotoPerfil.getWidth(), btnFotoPerfil.getHeight(), Image.SCALE_SMOOTH);
			    btnFotoPerfil.setIcon(new ImageIcon(img));
			}
	}
	
	public void cargarPregYResp() {
			datosPreg = miControlador.getPreguntasAll();
			int [] idpregs = new int [2];
			comboBoxPreg1.setModel(new DefaultComboBoxModel<>(datosPreg));
			comboBoxPreg2.setModel(new DefaultComboBoxModel<>(datosPreg));
			idpregs = miControlador.getIdPreg();
			comboBoxPreg1.setSelectedIndex(idpregs[0]);
			comboBoxPreg2.setSelectedIndex(idpregs[1]);
			datosResp = miModelo.getRespuestas(txtNombreDePerfil.getText());
			txtRespuestaEditable.setText(datosResp[0]);
			txtRespuestaEditable_1.setText(datosResp[1]);
	}
}
