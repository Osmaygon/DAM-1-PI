//@Author Victor Fdez
package vista;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import controlador.Controlador;
import modelo.Modelo;

public class _00_Ayuda extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JTextField txtBuscador;
	private JButton btnImagenUsuario;
	private JButton btnNotificaciones;
	private JButton btnReportarIncidencia;
	private JButton btnMisIncidencias;

	private JTable tableAyuda;

	public _00_Ayuda() {
		setTitle("Ayuda");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnInicio = new JButton("Inicio");
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (miControlador.getUsrActual() != null) {
					miControlador.cambiarVentana(0, 6, 12);
				} else {
					miControlador.cambiarVentana(0, 3, -1);
				}
			}
		});
		btnInicio.setBounds(10, 23, 120, 23);
		contentPane.add(btnInicio);

		JButton btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (miControlador.getUsrActual() != null) {
					miControlador.cambiarVentana(0, 7, -1);
				} else {
					miControlador.cambiarVentana(0, 3, -1);
				}
			}
		});
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);

		JButton btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (miControlador.getUsrActual() != null) {
					miControlador.cambiarVentana(0, 8, -1);
				} else {
					miControlador.cambiarVentana(0, 3, -1);
				}
			}
		});
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);

		JButton btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (miControlador.getUsrActual() != null) {
					miControlador.cambiarVentana(0, 9, -1);
				} else {
					miControlador.cambiarVentana(0, 3, -1);
				}
			}
		});
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);

		btnImagenUsuario = new JButton("");
		btnImagenUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (miControlador.getUsrActual() != null) {
					miControlador.cambiarVentana(0, 10, -1);
				} else {
					miControlador.cambiarVentana(0, 3, -1);
				}
			}
		});
		btnImagenUsuario.setIcon(new ImageIcon(_00_Ayuda.class.getResource("/img/istockphoto-1223671392-612x612.png")));
		btnImagenUsuario.setBounds(697, 4, 54, 60);
		contentPane.add(btnImagenUsuario);

		JLabel lblNewLabel = new JLabel("Nombre de Usuario");
		lblNewLabel.setBounds(569, 25, 104, 18);
		contentPane.add(lblNewLabel);

		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setForeground(Color.RED);
		panel.setBackground(Color.RED);
		panel.setBounds(80, 80, 619, 424);
		contentPane.add(panel);

		// creamos una tabla con una sola columna llamada "Ayuda"
		DefaultTableModel modeloTabla = new DefaultTableModel(new String[] { "Ayuda" }, 0);
		tableAyuda = new JTable(modeloTabla) {
			public javax.swing.table.TableCellRenderer getCellRenderer(int row, int column) {
				return new javax.swing.table.DefaultTableCellRenderer() {
					private final JTextArea textArea = new JTextArea();
					{
						textArea.setLineWrap(true);
						textArea.setWrapStyleWord(true);
						textArea.setOpaque(true);
					}

					/*
					 * Este bloque sirve para mostrar texto largo de una celda de una tabla en
					 * JTable y hacer que la altura de la fila se ajuste automáticamente para que
					 * todo el texto se vea completo.
					 */
					public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
							boolean hasFocus, int row, int column) {

						textArea.setText(value == null ? "" : value.toString());
						textArea.setSize(table.getColumnModel().getColumn(column).getWidth(), Short.MAX_VALUE);
						int preferredHeight = textArea.getPreferredSize().height;

						if (table.getRowHeight(row) != preferredHeight) {
							table.setRowHeight(row, preferredHeight);
						}

						if (isSelected) {
							textArea.setBackground(table.getSelectionBackground());
							textArea.setForeground(table.getSelectionForeground());
						} else {
							textArea.setBackground(table.getBackground());
							textArea.setForeground(table.getForeground());
						}

						return textArea;
					}
				};
			}
		};

		txtBuscador = new JTextField();
		txtBuscador.setBounds(58, 33, 495, 20);
		panel.add(txtBuscador);
		txtBuscador.setText("Buscador");
		txtBuscador.setColumns(10);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(58, 122, 495, 255);
		panel.add(scrollPane);
		scrollPane.setViewportView(tableAyuda);

	}

	/*
	 * Metodo que recorre los datos devueltos por el método obtenerAyuda. Luego los
	 * elementos del array se van agregando pregunta, fila y espacio
	 */
	public void cargarAyuda() {
		DefaultTableModel modelo = (DefaultTableModel) tableAyuda.getModel();
		modelo.setRowCount(0);

		for (String[] fila : miModelo.obtenerAyuda()) {
			modelo.addRow(new Object[] { "Pregunta: " + fila[0] });
			modelo.addRow(new Object[] { "Respuesta: " + fila[1] });
			modelo.addRow(new Object[] { "" });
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
