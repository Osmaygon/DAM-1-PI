//@Autor: Gabriel Rus
package vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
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

public class _09_Notificaciones extends JFrame implements Vista {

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
	private JComboBox comboPiso;
	private JComboBox comboAula;
	private JComboBox comboFecha;
	private JComboBox comboEstado;
	private JButton btnAplicar;
	private JComboBox comboFavoritos;
	private JLabel lblFiltros;
	private JButton btnLike;
	private JButton btnFav;
	private JButton btnNotificar;
	private JButton btnEstado;

	public _09_Notificaciones() {
		setTitle("Notificaciones");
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
				miControlador.cambiarVentana(9, 6, 12);
			}
		});
		contentPane.setLayout(null);
		contentPane.add(btnInicio);

		JButton btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(9, 7, -1);
			}
		});
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);

		JButton btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(9, 8, -1);
			}
		});
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);

		JButton btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.setEnabled(false);
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);

		JButton btnImagen = new JButton("Imagen");
		btnImagen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(9, 10, -1);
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
				                miControlador.cambiarVentana(9, 11, -1);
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

		comboEdificio = new JComboBox();
		comboEdificio.setModel(new DefaultComboBoxModel(new String[] { "Edificio" }));
		comboEdificio.setToolTipText("Campus");
		comboEdificio.setBounds(165, 91, 87, 21);
		contentPane.add(comboEdificio);

		comboPiso = new JComboBox();
		comboPiso.setModel(new DefaultComboBoxModel(new String[] { "Piso" }));
		comboPiso.setToolTipText("Campus");
		comboPiso.setBounds(262, 60, 87, 21);
		contentPane.add(comboPiso);

		comboAula = new JComboBox();
		comboAula.setModel(new DefaultComboBoxModel(new String[] { "Aula" }));
		comboAula.setToolTipText("Campus");
		comboAula.setBounds(262, 91, 87, 21);
		contentPane.add(comboAula);

		comboFecha = new JComboBox();
		comboFecha.setModel(new DefaultComboBoxModel(new String[] { "Fecha" }));
		comboFecha.setToolTipText("Campus");
		comboFecha.setBounds(359, 60, 87, 21);
		contentPane.add(comboFecha);

		comboEstado = new JComboBox();
		comboEstado.setModel(new DefaultComboBoxModel(new String[] { "Estado" }));
		comboEstado.setToolTipText("Campus");
		comboEstado.setBounds(359, 91, 87, 21);
		contentPane.add(comboEstado);

		btnAplicar = new JButton("Aplicar");
		btnAplicar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String seleccion = comboFavoritos.getSelectedItem().toString();
				miControlador.aplicarFiltroNotificaciones(seleccion);

			}
		});
		btnAplicar.setBounds(456, 91, 85, 21);
		contentPane.add(btnAplicar);

		comboFavoritos = new JComboBox();
		comboFavoritos.setModel(new DefaultComboBoxModel(new String[] { "Notificar", "Favoritos" }));
		comboFavoritos.setToolTipText("Campus");
		comboFavoritos.setBounds(456, 60, 87, 21);
		contentPane.add(comboFavoritos);

		lblFiltros = new JLabel("Filtros");
		lblFiltros.setFont(new Font("Tahoma", Font.PLAIN, 40));
		lblFiltros.setBounds(43, 56, 106, 48);
		contentPane.add(lblFiltros);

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
	 * Actualiza la tabla de incidencias con los datos proporcionados.
	 * 
	 * Este metodo borra todas las filas actuales de la tabla y luego agrega las
	 * nuevas filas pasadas como parámetro.
	 * 
	 * @param datos Lista de arreglos de String, donde cada arreglo representa una
	 *              fila con los datos de una incidencia.
	 */
	public void actualizarIncidenciasNotificar(List<String[]> datos) {
		DefaultTableModel modelo = (DefaultTableModel) tableIncidencias.getModel();
		modelo.setRowCount(0);
		for (String[] fila : datos) {
			modelo.addRow(fila);
		}
	}

	/**
	 * Carga las incidencias del tipo "NOTIFICAR" desde la base de datos y las
	 * muestra en la tabla de primeras segun se abre la vista
	 */
	public void cargarIncidenciasDesdeBD() {
		DefaultTableModel modelo = (DefaultTableModel) tableIncidencias.getModel();
		 modelo.setRowCount(0);
		for (String[] fila : miModelo.obtenerIncidenciasNotificaciones("NOTIFICAR")) {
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
