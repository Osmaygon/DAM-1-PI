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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class _07_MisIncidencias extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JButton btnNomUsr;
	private JTable tableIncidencias;
	private JScrollPane scrollPane;
	private JComboBox comboCampus;
	private JComboBox comboEdificio;
	private JComboBox comboAula;
	private JComboBox comboEstado;
	private JComboBox comboFecha;
	private JComboBox comboPiso;
	private JButton btnAplicar;
	private JLabel lblFiltros;
	private JButton btnLike;
	private JButton btnFav;
	private JButton btnNotificar;
	private JButton btnEstado;
	private JButton btnImagen;

	public _07_MisIncidencias() {
		setTitle("MisIncidencias");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnInicio = new JButton("Inicio");
		btnInicio.setBounds(10, 23, 120, 23);
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(7, 6, 12);
			}
		});
		contentPane.setLayout(null);
		contentPane.add(btnInicio);

		JButton btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.setEnabled(false);
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);

		JButton btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(7, 8, -1);
			}
		});
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);

		JButton btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(7, 9, -1);
			}
		});
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);

		btnImagen = new JButton("Imagen");
		btnImagen.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		    	miControlador.cambiarVentana(7, 10, -1);

		        String usr = miModelo.getUsrActual();
		        ImageIcon fotoPerfil = miModelo.getFotoPerfil(usr);

		        btnImagen.setIcon(fotoPerfil);
		        btnImagen.setText(""); // Oculta texto

		        btnImagen.revalidate();
		        btnImagen.repaint();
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

		DefaultTableModel modeloTabla = new DefaultTableModel(
			    new String[] { "ID", "Descripcion", "Fecha", "Likes", "Estado" }, 0
				) {
				    @Override
				    public boolean isCellEditable(int row, int column) {
				        return false; // Hace que ninguna celda sea editable
				    }
				};

				tableIncidencias = new JTable(modeloTabla);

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
				                miControlador.cambiarVentana(7, 11, -1);
				            }
				        }
				    }
				});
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

		    public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {}

		    public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
		});

		comboEdificio = new JComboBox();
		comboEdificio.setModel(new DefaultComboBoxModel(new String[] { "Edificio" }));
		comboEdificio.setToolTipText("Campus");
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

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {}

		    public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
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

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {}

		    public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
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

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {}

		    public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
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

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {}

		    public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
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

			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {}

		    public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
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

				String[][] incidencias = miControlador.misIncidenciasFiltradas(campus, edificio, piso, aula, fecha, estado);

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
		btnLike = new JButton("Like");
		btnLike.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnLike = new JButton("Like");
		btnLike.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnLike.setBounds(684, 142, 85, 21);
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

	/**
	 * Carga las incidencias del usuario desde la base de datos y las muestra en la
	 * tabla
	 */
	public void cargarIncidenciasDesdeBD() {
		DefaultTableModel modelo = (DefaultTableModel) tableIncidencias.getModel();
		modelo.setRowCount(0);
		for (String[] fila : miModelo.obtenerMisIncidencias()) {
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
	
	public void setUsrActual(String usuario) {
	    miModelo.setUsrActual(usuario);
	}
	
	public void setFoto(ImageIcon foto) {
		btnImagen.setIcon(foto);
	}

}
