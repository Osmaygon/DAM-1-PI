//@Autor: Gabriel Rus
package vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import controlador.Controlador;
import modelo.Modelo;

public class _06_PPSesionUsuario extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnNomUsr;
	private JTable tableIncidencias;
	private JScrollPane scrollPane;
	private JComboBox comboCampus;
	private JButton btnAplicar;
	private JLabel lblFiltros;
	private JButton btnLike;
	private JButton btnFav;
	private JButton btnNotificar;
	private JButton btnEstado;
	private JComboBox comboPiso;
	private JComboBox comboFecha;
	private JComboBox comboAula;
	private JComboBox comboEstado;
	private JComboBox comboEdificio;
	private JButton btnInicio;

	public _06_PPSesionUsuario() {
		setTitle("PaginaPrincipalSesionUsuario");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnInicio = new JButton("Inicio");
		btnInicio.setEnabled(false);
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnInicio.setBounds(10, 23, 120, 23);
		contentPane.add(btnInicio);

		JButton btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(6, 7, -1);
			}
		});
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);

		JButton btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(6, 8, -1);
			}
		});
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);

		JButton btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(6, 9, -1);
			}
		});
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);

		JButton btnImagen = new JButton("Imagen");
		btnImagen.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        // Cambiar ventana
		        miControlador.cambiarVentana(6, 10, -1);

		        // Obtener correo del usuario actual
		        String usr = miModelo.getUsrActual(); // o this.getUsrActual() si está en la misma clase

		        // Obtener la imagen desde la BD
		        ImageIcon fotoPerfil = miModelo.getFotoPerfil(usr);

		        // Cambiar el icono del botón
		        btnImagen.setIcon(fotoPerfil);

		        // Opcional: quitar el texto si solo quieres mostrar la imagen
		        btnImagen.setText("");
		    }
		});
		btnImagen.setBounds(707, 4, 69, 60);
		contentPane.add(btnImagen);

		JLabel lblNewLabel = new JLabel("Nombre de Usuario");
		lblNewLabel.setBounds(599, 25, 104, 18);
		contentPane.add(lblNewLabel);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(24, 122, 650, 441);
		contentPane.add(scrollPane);

		/*
		 * Creamos un JTable que define cuatro columnas. Esta tabla se asigna a un
		 * scroll, lo que permite desplazarse para ver toda la información. Finalmente
		 * se muestran los datos de la tabla incidencias de la base de datos
		 */
		DefaultTableModel modeloTabla = new DefaultTableModel(
				new String[] { "Descripcion", "Fecha", "Likes", "Estado" }, 0);
		tableIncidencias = new JTable(modeloTabla);
		scrollPane.setViewportView(tableIncidencias);

		comboCampus = new JComboBox();
		comboCampus.setModel(new DefaultComboBoxModel(new String[] { "Campus" }));
		comboCampus.setToolTipText("Campus");
		comboCampus.setBounds(165, 60, 87, 21);
		contentPane.add(comboCampus);
		comboCampus.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarCampus();
			}

			private void cargarCampus() {
				comboCampus.removeAllItems();
				comboCampus.addItem("Campus");

				String[] campusArray = miControlador.obtenerCampus();

				for (String campus : campusArray) {
					comboCampus.addItem(campus);
				}
			}

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {
			}

			public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {
			}
		});

		comboEdificio = new JComboBox();
		comboEdificio.setModel(new DefaultComboBoxModel(new String[] { "Edificio" }));
		comboEdificio.setToolTipText("Edificio");
		comboEdificio.setBounds(165, 91, 87, 21);
		contentPane.add(comboEdificio);
		comboEdificio.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarEdificio();
			}

			private void cargarEdificio() {
				comboEdificio.removeAllItems();
				comboEdificio.addItem("Edificio");

				String[] edificioArray = miControlador.obtenerEdificio();

				for (String edificio : edificioArray) {
					comboEdificio.addItem(edificio);
				}
			}

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {
			}

			public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {
			}
		});

		comboPiso = new JComboBox();
		comboPiso.setModel(new DefaultComboBoxModel(new String[] { "Piso" }));
		comboPiso.setToolTipText("Campus");
		comboPiso.setBounds(262, 60, 87, 21);
		contentPane.add(comboPiso);
		comboPiso.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarPiso();
			}

			private void cargarPiso() {
				comboPiso.removeAllItems();
				comboPiso.addItem("Piso");

				String[] PisoArray = miControlador.obtenerPiso();

				for (String Piso : PisoArray) {
					comboPiso.addItem(Piso);
				}
			}

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {
			}

			public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {
			}
		});

		comboAula = new JComboBox();
		comboAula.setModel(new DefaultComboBoxModel(new String[] { "Aula" }));
		comboAula.setToolTipText("Campus");
		comboAula.setBounds(262, 91, 87, 21);
		contentPane.add(comboAula);
		comboAula.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarAula();
			}

			private void cargarAula() {
				comboAula.removeAllItems();
				comboAula.addItem("Aula");

				String[] AulaArray = miControlador.obtenerAula();

				for (String Aula : AulaArray) {
					comboAula.addItem(Aula);
				}
			}

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {
			}

			public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {
			}
		});

		comboFecha = new JComboBox();
		comboFecha.setModel(new DefaultComboBoxModel(new String[] { "Fecha" }));
		comboFecha.setToolTipText("Campus");
		comboFecha.setBounds(359, 60, 87, 21);
		contentPane.add(comboFecha);
		comboFecha.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarFecha();
			}

			private void cargarFecha() {
				comboFecha.removeAllItems();
				comboFecha.addItem("Fecha");

				String[] FechaArray = miControlador.obtenerFecha();

				for (String Fecha : FechaArray) {
					comboFecha.addItem(Fecha);
				}
			}

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {
			}

			public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {
			}
		});

		comboEstado = new JComboBox();
		comboEstado.setModel(new DefaultComboBoxModel(new String[] { "Estado" }));
		comboEstado.setToolTipText("Campus");
		comboEstado.setBounds(359, 91, 87, 21);
		contentPane.add(comboEstado);
		comboEstado.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarEstado();
			}

			private void cargarEstado() {
				comboEstado.removeAllItems();
				comboEstado.addItem("Estado");

				String[] EstadoArray = miControlador.obtenerEstado();

				for (String Estado : EstadoArray) {
					comboEstado.addItem(Estado);
				}
			}

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {
			}

			public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {
			}
		});

		btnAplicar = new JButton("Aplicar");
		btnAplicar.setBounds(456, 91, 85, 21);
		contentPane.add(btnAplicar);
		btnAplicar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String campus = comboCampus.getSelectedItem().toString();
				String edificio = comboEdificio.getSelectedItem().toString();
				String piso = comboPiso.getSelectedItem().toString();
				String aula = comboAula.getSelectedItem().toString();
				String fecha = comboFecha.getSelectedItem().toString();
				String estado = comboEstado.getSelectedItem().toString();

				String[][] incidencias = miControlador.obtenerIncidenciasFiltradas(campus, edificio, piso, aula, fecha,
						estado);

				DefaultTableModel modelo = (DefaultTableModel) tableIncidencias.getModel();
				modelo.setRowCount(0); // Limpiar la tabla antes de rellenar

				for (String[] fila : incidencias) {
					modelo.addRow(fila);
				}
			}
		});

		lblFiltros = new JLabel("Filtros");
		lblFiltros.setFont(new Font("Tahoma", Font.PLAIN, 40));
		lblFiltros.setBounds(43, 56, 106, 48);
		contentPane.add(lblFiltros);

		btnLike = new JButton("");
		btnLike.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/like.png")));
		btnLike.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnLike.setBounds(684, 124, 44, 39);
		contentPane.add(btnLike);

		btnFav = new JButton("Favoritos");
		btnFav.setBounds(684, 173, 85, 21);
		contentPane.add(btnFav);

		btnNotificar = new JButton("Notificar");
		btnNotificar.setBounds(684, 204, 85, 21);
		contentPane.add(btnNotificar);

		btnEstado = new JButton("Estado");
		btnEstado.setBounds(684, 237, 85, 21);
		contentPane.add(btnEstado);
	}

	// Método que carga las incidencias desde la base de datos
	public void cargarIncidenciasDesdeBD() {
		DefaultTableModel modelo = (DefaultTableModel) tableIncidencias.getModel();
		for (String[] fila : miModelo.obtenerIncidenciasSesionUsuario()) {
			modelo.addRow(fila);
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

}
