//@Autor: Gabriel Rus
package vista;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;

import javax.swing.SwingUtilities;

import javax.swing.SwingConstants;

import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import controlador.Controlador;
import modelo.Modelo;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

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
	private JButton btnImagen;

	private JSeparator separator;
	private JSeparator separator_1;
	private JSeparator separator_2;

	private JLabel lblNombreUsuario;

	public _06_PPSesionUsuario() {
		setTitle("PaginaPrincipalSesionUsuario");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);

		// Carga la imagen de fondo
		ImageIcon fondoIcon = new ImageIcon(getClass().getResource("/img/fondo1.png")); // cambia la ruta
		Image imagenFondo = fondoIcon.getImage();

		// JPanel anónimo con imagen de fondo
		JPanel contentPane = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
			}
		};

		contentPane.setLayout(null);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		btnInicio = new JButton("");
		btnInicio.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Inicio1.png")));
		btnInicio.setEnabled(false);
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnInicio.setBounds(10, 19, 69, 21);
		contentPane.add(btnInicio);

		JButton btnMisIncidencias = new JButton("");
		btnMisIncidencias.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/MisIncidencia.png")));
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(6, 7, -1);
			}
		});
		btnMisIncidencias.setBounds(99, 19, 153, 21);
		contentPane.add(btnMisIncidencias);

		JButton btnReportarIncidencia = new JButton("");
		btnReportarIncidencia.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/reportar1.png")));
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(6, 8, -1);
			}
		});
		btnReportarIncidencia.setBounds(270, 19, 113, 21);
		contentPane.add(btnReportarIncidencia);

		JButton btnNotificaciones = new JButton("");
		btnNotificaciones.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Notificaciones1.png")));
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(6, 9, -1);
			}
		});
		btnNotificaciones.setBounds(401, 19, 162, 21);
		contentPane.add(btnNotificaciones);

		btnImagen = new JButton("");
		btnImagen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(6, 10, -1);

			}
		});

		btnImagen.setBounds(707, 0, 69, 60);
		contentPane.add(btnImagen);

		lblNombreUsuario = new JLabel();
		lblNombreUsuario.setBounds(563, 25, 140, 18);
		lblNombreUsuario.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(lblNombreUsuario);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 134, 650, 427);

		scrollPane.setOpaque(false);
		scrollPane.getViewport().setOpaque(false);
		scrollPane.setBorder(null);

		JPanel contenidoScroll = new JPanel();
		contenidoScroll.setOpaque(false); // muy importante
		contenidoScroll.setLayout(null); // o el layout que necesites
		contenidoScroll.setPreferredSize(new Dimension(800, 1000)); // tamaño mayor si necesitas scroll

		scrollPane.setViewportView(contenidoScroll);
		contentPane.add(scrollPane);
		/*
		 * Creamos un JTable que define cuatro columnas. Esta tabla se asigna a un
		 * scroll, lo que permite desplazarse para ver toda la información. Finalmente
		 * se muestran los datos de la tabla incidencias de la base de datos
		 */
		DefaultTableModel modeloTabla = new DefaultTableModel(
				new String[] { "ID", "Descripcion", "Fecha", "Likes", "Estado" }, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false; // Hace que ninguna celda sea editable
			}
		};

		tableIncidencias = new JTable(modeloTabla);
		tableIncidencias.setOpaque(false);
		tableIncidencias.setBackground(new Color(0, 0, 0, 0));
		tableIncidencias.getTableHeader().setOpaque(false);
		scrollPane.setOpaque(false);
		scrollPane.getViewport().setOpaque(false);
		DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
		renderer.setOpaque(true);
		renderer.setBackground(Color.WHITE);

		for (int i = 0; i < tableIncidencias.getColumnCount(); i++) {
			tableIncidencias.getColumnModel().getColumn(i).setCellRenderer(renderer);
		}

		// Oculta la columna ID (columna 0)
		tableIncidencias.getColumnModel().getColumn(0).setMinWidth(0);
		tableIncidencias.getColumnModel().getColumn(0).setMaxWidth(0);
		tableIncidencias.getColumnModel().getColumn(0).setWidth(0);

		// Agrega listener para doble clic
		tableIncidencias.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) { // Solo responde a doble clic
					JTable target = (JTable) e.getSource();
					int selectedRow = target.getSelectedRow();
					if (selectedRow >= 0) {
						int id = Integer.parseInt(target.getValueAt(selectedRow, 0).toString());
						miControlador.seleccionarIncidencia(id);
						miControlador.cambiarVentana(6, 11, -1);
					}
				}
			}
		});
		scrollPane.setViewportView(tableIncidencias);

		comboCampus = new JComboBox();
		comboCampus.setModel(new DefaultComboBoxModel(new String[] { "Campus" }));
		comboCampus.setToolTipText("Campus");
		comboCampus.setBounds(140, 70, 87, 21);
		contentPane.add(comboCampus);
		comboCampus.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarCampus();
			}

			/**
			 * metodo para cargar el campus en los filtros
			 */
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
		comboEdificio.setBounds(140, 102, 87, 21);
		contentPane.add(comboEdificio);
		comboEdificio.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarEdificio();
			}

			/**
			 * metodo para cargar el edificio en los filtros
			 */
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
		comboPiso.setBounds(270, 70, 87, 21);
		contentPane.add(comboPiso);
		comboPiso.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarPiso();
			}

			/**
			 * metodo para cargar el piso en los filtros
			 */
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
		comboAula.setBounds(270, 102, 87, 21);
		contentPane.add(comboAula);
		comboAula.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarAula();
			}

			/**
			 * metodo para cargar el aula en los filtros
			 */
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
		comboFecha.setBounds(400, 70, 87, 21);
		contentPane.add(comboFecha);
		comboFecha.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarFecha();
			}

			/**
			 * metodo para cargar la fecha en los filtros
			 */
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
		comboEstado.setBounds(400, 102, 87, 21);
		contentPane.add(comboEstado);
		comboEstado.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
				cargarEstado();
			}

			/**
			 * metodo para cargar el estado en los filtros
			 */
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
		btnAplicar.setBounds(518, 76, 104, 41);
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
		lblFiltros.setBounds(10, 70, 106, 48);
		contentPane.add(lblFiltros);

		separator = new JSeparator();
		separator.setBounds(0, 62, 784, 2);
		contentPane.add(separator);

		separator_1 = new JSeparator();
		separator_1.setOrientation(SwingConstants.VERTICAL);
		separator_1.setBounds(649, 134, 10, 427);
		contentPane.add(separator_1);

		JPanel panel = new JPanel();
		panel.setBounds(649, 134, 135, 427);
		panel.setOpaque(false);
		contentPane.add(panel);
		panel.setLayout(null);
		btnLike = new JButton("");
		btnLike.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedRow = tableIncidencias.getSelectedRow();

				if (selectedRow >= 0) {
					int id = Integer.parseInt(tableIncidencias.getValueAt(selectedRow, 0).toString());

					// Llamada al modelo para aumentar el like
					boolean exito = miModelo.sumarLikeAIncidencia(id);

					if (exito) {
						// Refrescar la tabla después de actualizar
						cargarIncidenciasDesdeBD();
						JOptionPane.showMessageDialog(_06_PPSesionUsuario.this, "¡Like registrado correctamente!",
								"Éxito", JOptionPane.INFORMATION_MESSAGE);
					} else {
						JOptionPane.showMessageDialog(_06_PPSesionUsuario.this,
								"No se pudo aumentar el like en la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
					}
				} else {
					JOptionPane.showMessageDialog(_06_PPSesionUsuario.this, "Selecciona una fila antes de dar like.",
							"Aviso", JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		btnLike.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Like.png")));
		btnLike.setBounds(32, 41, 65, 60);
		panel.add(btnLike);
		btnLike.setBackground(new Color(240, 240, 240));

		btnFav = new JButton("");
		btnFav.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedRow = tableIncidencias.getSelectedRow();

				if (selectedRow >= 0) {
					int idIncidencia = Integer.parseInt(tableIncidencias.getValueAt(selectedRow, 0).toString());
					miModelo.marcarFavorito(miModelo.getUsrActual(), idIncidencia); // Mensajes ya se manejan dentro
				} else {
					JOptionPane.showMessageDialog(_06_PPSesionUsuario.this, "Selecciona una incidencia primero.",
							"Atención", JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		btnFav.setBounds(32, 126, 65, 60);
		panel.add(btnFav);
		btnFav.setIcon(new ImageIcon(_01_PPSinSesion.class.getResource("/img/Favorito.png")));
		btnNotificar = new JButton("");
		btnNotificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedRow = tableIncidencias.getSelectedRow();

				if (selectedRow >= 0) {
					int idIncidencia = Integer.parseInt(tableIncidencias.getValueAt(selectedRow, 0).toString());

					boolean exito = miModelo.notificarIncidencia(miModelo.getUsrActual(), idIncidencia);

					// Ya no mostramos mensaje aquí, porque el método se encarga
				} else {
					JOptionPane.showMessageDialog(_06_PPSesionUsuario.this, "Selecciona una incidencia para notificar.",
							"Atención", JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		btnNotificar.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Notificar.png")));
		btnNotificar.setBounds(32, 210, 65, 60);
		panel.add(btnNotificar);

		btnEstado = new JButton("");
		btnEstado.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedRow = tableIncidencias.getSelectedRow();

				if (selectedRow >= 0) {
					int id = Integer.parseInt(tableIncidencias.getValueAt(selectedRow, 0).toString());

					// Llamada al modelo para aumentar el like
					boolean exito = miModelo.sumarRankingIncidencia(id);

					if (exito) {
						// Refrescar la tabla después de actualizar
						cargarIncidenciasDesdeBD();
						JOptionPane.showMessageDialog(_06_PPSesionUsuario.this,
								"¡Has votado para que esta incidencia suba en el ranking!", "Éxito",
								JOptionPane.INFORMATION_MESSAGE);
					} else {
						JOptionPane.showMessageDialog(_06_PPSesionUsuario.this,
								"No se pudo aumentar el ranking en la base de datos.", "Error",
								JOptionPane.ERROR_MESSAGE);
					}
				} else {
					JOptionPane.showMessageDialog(_06_PPSesionUsuario.this, "Selecciona una fila antes de dar tu voto.",
							"Aviso", JOptionPane.WARNING_MESSAGE);
				}
			}
		});

		btnEstado.setBounds(32, 299, 65, 60);
		panel.add(btnEstado);
		btnEstado.setIcon(new ImageIcon(_01_PPSinSesion.class.getResource("/img/Estado.png")));
	}

	/**
	 * metodo para mostrar el usuario en el lblnombre usuario en la esquina superior
	 */
	public void mostrarUsuario() {
		// Es crucial ejecutar las actualizaciones de la UI en el EDT

		// Obtenemos el nombre de usuario del modelo
		String nombreUsuario = miControlador.getUsrActual();

		// Comprobamos si no es nulo y si no está vacío (esto es más robusto)
		if (nombreUsuario != null && !nombreUsuario.isEmpty()) {
			lblNombreUsuario.setText(nombreUsuario); // Puedes añadir un prefijo
		}

	}
//	public void actualizarFotoPerfil() {
//		btnImagen.setIcon(null);
//	    String usr = miModelo.getUsrActual();
//	    ImageIcon fotoPerfil = miModelo.getFotoPerfil(usr);
//	    btnImagen.setIcon(fotoPerfil);
//	    btnImagen.setText("");
//	    btnImagen.revalidate();
//	    btnImagen.repaint();
//	}

	// Método que carga las incidencias desde la base de datos
	public void cargarIncidenciasDesdeBD() {
		DefaultTableModel modelo = (DefaultTableModel) tableIncidencias.getModel();
		modelo.setRowCount(0);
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

	public void setFoto(ImageIcon foto) {
		btnImagen.setIcon(foto);
	}

}
