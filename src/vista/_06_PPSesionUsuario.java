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
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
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
	private JLabel lblNombreUsuario;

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
				miControlador.cambiarVentana(6, 10, -1);
			}
		});
		btnImagen.setBounds(707, 4, 69, 60);
		contentPane.add(btnImagen);

		lblNombreUsuario = new JLabel();
		lblNombreUsuario.setBounds(599, 25, 104, 18);
		contentPane.add(lblNombreUsuario);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(24, 122, 650, 441);
		contentPane.add(scrollPane);

		/*
		 * Creamos un JTable que define cuatro columnas. Esta tabla se asigna a un
		 * scroll, lo que permite desplazarse para ver toda la información. Finalmente
		 * se muestran los datos de la tabla incidencias de la base de datos
		 */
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
			                miControlador.cambiarVentana(6, 11, -1);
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
		btnAplicar.setBounds(456, 91, 85, 21);
		contentPane.add(btnAplicar);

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

	public void mostrarUsuario() {
	    // Es crucial ejecutar las actualizaciones de la UI en el EDT
	   
	        // Obtenemos el nombre de usuario del modelo
	        String nombreUsuario = miModelo.getUsrActual();

	        // Comprobamos si no es nulo y si no está vacío (esto es más robusto)
	        if (nombreUsuario != null && !nombreUsuario.isEmpty()) {
	            lblNombreUsuario.setText("Bienvenido: " + nombreUsuario.toUpperCase()); // Puedes añadir un prefijo
	        } else {
	            // Opcional: ¿Qué hacer si no hay usuario logueado o es una cadena vacía?
	            // Por ejemplo, resetear el texto o mostrar un mensaje por defecto.
	            lblNombreUsuario.setText("Bienvenido: Invitado");
	        }
	    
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
