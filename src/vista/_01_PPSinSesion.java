//@Autor: Gabriel Rus
package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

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
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import controlador.Controlador;
import modelo.Modelo;

public class _01_PPSinSesion extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tableIncidencias;
	private JScrollPane scrollPane;
	private JComboBox comboCampus;
	private JButton btnAplicar;
	private JLabel lblFiltros;
	private JComboBox comboEstado;
	private JComboBox comboEdificio;
	private JComboBox comboAula;
	private JComboBox comboFecha;
	private JComboBox comboPiso;
	private JButton btnInicio;

	public _01_PPSinSesion() {
		setTitle("_01_PaginaPrincipalSinSesion");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);

		// Crear el JPanel con imagen de fondo directamente
		contentPane = new JPanel() {
		    private Image fondo = new ImageIcon(getClass().getResource("/img/fondo1.png")).getImage();

		    @Override
		    protected void paintComponent(Graphics g) {
		        super.paintComponent(g);
		        g.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);
		    }
		};

		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);

		setContentPane(contentPane);

		btnInicio = new JButton("");
		btnInicio.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Inicio1.png")));
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3, -1);
			}
		});
		btnInicio.setBounds(10, 19, 69, 21);
		contentPane.add(btnInicio);

		JButton btnMisIncidencias = new JButton("");
		btnMisIncidencias.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/MisIncidencia.png")));
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3, -1);
			}
		});
		btnMisIncidencias.setBounds(99, 19, 153, 21);
		contentPane.add(btnMisIncidencias);;

		JButton btnReportarIncidencia = new JButton("");
		btnReportarIncidencia.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/reportar1.png")));
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3, -1);
			}
		});
		btnReportarIncidencia.setBounds(262, 19, 112, 21);
		contentPane.add(btnReportarIncidencia);;

		JButton btnNotificaciones = new JButton("");
		btnNotificaciones.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Notificaciones1.png")));
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3, -1);
			}
		});
		btnNotificaciones.setBounds(391, 19, 162, 21);
		contentPane.add(btnNotificaciones);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 134, 650, 427);
		contentPane.add(scrollPane);

		/*
		 * Creamos un JTable que define cuatro columnas. Esta tabla se asigna a un
		 * scroll, lo que permite desplazarse para ver toda la información. Finalmente
		 * se muestran los datos de la tabla incidencias de la base de datos
		 */
		DefaultTableModel modeloTabla = new DefaultTableModel(
			    new String[] { "Descripcion", "Fecha", "Likes", "Estado" }, 0) {
			    @Override
			    public boolean isCellEditable(int row, int column) {
			        return false; // Ninguna celda editable
			    }
			};

			tableIncidencias = new JTable(modeloTabla);

			// Fondo general transparente (solo detrás de la tabla)
			tableIncidencias.setOpaque(false);
			tableIncidencias.setBackground(new Color(0, 0, 0, 0));
			tableIncidencias.getTableHeader().setOpaque(false);
			scrollPane.setOpaque(false);
			scrollPane.getViewport().setOpaque(false);

			// 🔽 Renderer personalizado para que las filas tengan fondo blanco
			DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
			renderer.setOpaque(true); 
			renderer.setBackground(Color.WHITE);

			for (int i = 0; i < tableIncidencias.getColumnCount(); i++) {
			    tableIncidencias.getColumnModel().getColumn(i).setCellRenderer(renderer);
			}

			// Listener de doble clic
			tableIncidencias.addMouseListener(new MouseAdapter() {
			    @Override
			    public void mouseClicked(MouseEvent e) {
			        miControlador.cambiarVentana(1, 3, -1);
			    }
			});

			scrollPane.setViewportView(tableIncidencias);

		comboCampus = new JComboBox();
		comboCampus.setModel(new DefaultComboBoxModel(new String[] { "Campus" }));
		comboCampus.setToolTipText("Campus");
		comboCampus.setBounds(140, 70, 87, 21);
		contentPane.add(comboCampus);

		comboEdificio = new JComboBox();
		comboEdificio.setModel(new DefaultComboBoxModel(new String[] { "Edificio" }));
		comboEdificio.setToolTipText("Campus");
		comboEdificio.setBounds(140, 102, 87, 21);
		contentPane.add(comboEdificio);

		comboPiso = new JComboBox();
		comboPiso.setModel(new DefaultComboBoxModel(new String[] { "Piso" }));
		comboPiso.setToolTipText("Campus");
		comboPiso.setBounds(270, 70, 87, 21);
		contentPane.add(comboPiso);

		comboAula = new JComboBox();
		comboAula.setModel(new DefaultComboBoxModel(new String[] { "Aula" }));
		comboAula.setToolTipText("Campus");
		comboAula.setBounds(270, 102, 87, 21);
		contentPane.add(comboAula);

		comboFecha = new JComboBox();
		comboFecha.setModel(new DefaultComboBoxModel(new String[] { "Fecha" }));
		comboFecha.setToolTipText("Campus");
		comboFecha.setBounds(400, 70, 87, 21);
		contentPane.add(comboFecha);

		comboEstado = new JComboBox();
		comboEstado.setModel(new DefaultComboBoxModel(new String[] { "Estado" }));
		comboEstado.setToolTipText("Campus");
		comboEstado.setBounds(400, 102, 87, 21);
		contentPane.add(comboEstado);

		btnAplicar = new JButton("Aplicar");
		btnAplicar.setBounds(518, 76, 104, 41);
		contentPane.add(btnAplicar);

		lblFiltros = new JLabel("Filtros");
		lblFiltros.setFont(new Font("Tahoma", Font.PLAIN, 40));
		lblFiltros.setBounds(10, 70, 106, 48);
		contentPane.add(lblFiltros);
		
		
	} 

	// Método que carga las incidencias desde la base de datos
	private void cargarIncidenciasDesdeBD() {
		DefaultTableModel modelo = (DefaultTableModel) tableIncidencias.getModel();
		for (String[] fila : miModelo.obtenerIncidenciasSinSesion()) {
			modelo.addRow(fila);
		}
	}

	@Override
	public void setModelo(Modelo miModelo) {
		this.miModelo = miModelo;
		cargarIncidenciasDesdeBD();
	}

	@Override
	public void setControlador(Controlador miControlador) {
		this.miControlador = miControlador;
	}
}
