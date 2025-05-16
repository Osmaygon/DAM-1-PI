//@Authr: Victor Férnandez
package vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import controlador.Controlador;
import modelo.Modelo;

public class _14_PanelModificacion extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JTable table;
	private JPanel contentPane;
	private DefaultTableModel modeloTabla;
	private JButton btnAlta;
	private JButton btnBaja;
	private JButton btnModificar;
	private JButton btnFin;
	private JTextField txtUsr;
	private JTextField txtPwd;
	private JLabel lblTitulo;
	private JScrollPane scrollPane;

	public _14_PanelModificacion() {
		setTitle("Panel de modificación de usuarios");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				table.getSelectionModel().clearSelection();
				limpiarCampos();
			}
		});
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(234, 67, 303, 155);
		contentPane.add(scrollPane);

		modeloTabla = new DefaultTableModel(new String[] { "Usuario", "Contraseña" }, 0);
		table = new JTable(modeloTabla);
		scrollPane.setViewportView(table);

		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				int fila = table.getSelectedRow();
				txtUsr.setText((String) modeloTabla.getValueAt(fila, 0));
				txtPwd.setText((String) modeloTabla.getValueAt(fila, 1));
				updateBaja();
				updateModificar();
			}
		});

		btnAlta = new JButton("Alta");
		btnAlta.setEnabled(false);
		btnAlta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String usr = txtUsr.getText();
				String pwd = txtPwd.getText();
				miModelo.agregarUsuarios(usr, pwd);
				limpiarCampos();
				recargarTablaUsuarios();
			}
		});
		btnAlta.setBounds(171, 327, 89, 23);
		contentPane.add(btnAlta);

		btnBaja = new JButton("Baja");
		btnBaja.setEnabled(false);
		// Se añade un ActionListener que define lo que pasa al hacer clic en el botón
		btnBaja.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Obtener la fila seleccionada en la tabla
				int fila = table.getSelectedRow();
				if (fila != -1) {
					// Obtener el nombre de usuario de la fila seleccionada
					String usr = (String) modeloTabla.getValueAt(fila, 0);
					// Mostrar un cuadro de confirmación para evitar eliminaciones accidentales
					int opcion = JOptionPane.showConfirmDialog(contentPane,
							"¿Estás seguro de que deseas eliminar al usuario \"" + usr + "\"?", "Confirmar eliminación",
							JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
					// Si el usuario confirma la eliminación
					if (opcion == JOptionPane.YES_OPTION) {
						miModelo.eliminarUsuario(usr); // Eliminar el usuario desde el modelo de datos
						limpiarCampos();
						modeloTabla.setRowCount(0); // Vaciar y recargar la tabla de usuarios
						recargarTablaUsuarios();
						JOptionPane.showMessageDialog(contentPane, "Usuario eliminado.");// Mensaje de confirmacion de
																							// eliminacion de usuario
					}
				}
			}
		});
		btnBaja.setBounds(342, 327, 89, 23);
		contentPane.add(btnBaja);

		btnModificar = new JButton("Modificar");
		btnModificar.setEnabled(false);
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = table.getSelectedRow();
				String usr = (String) modeloTabla.getValueAt(fila, 0);
				String pwd = txtPwd.getText();
				String nuevoUsr = txtUsr.getText();
				miModelo.modificarUsuario(usr, nuevoUsr);
				limpiarCampos();
				modeloTabla.setRowCount(0);
				recargarTablaUsuarios();
			}
		});
		btnModificar.setBounds(501, 327, 89, 23);
		contentPane.add(btnModificar);

		btnFin = new JButton("Volver");
		btnFin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(14, 12, -1);
			}
		});
		btnFin.setBounds(10, 11, 89, 23);
		contentPane.add(btnFin);

		txtUsr = new JTextField();
		txtUsr.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				updateAlta();
				updateModificar();
			}

		});
		txtUsr.setBounds(234, 247, 114, 20);
		contentPane.add(txtUsr);
		txtUsr.setColumns(10);

		txtPwd = new JTextField();
		txtPwd.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				updateAlta();
				updateModificar();
			}
		});
		txtPwd.setColumns(10);
		txtPwd.setBounds(423, 247, 114, 20);
		contentPane.add(txtPwd);

		lblTitulo = new JLabel("Panel de Usuarios");
		lblTitulo.setBounds(320, 42, 131, 14);
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(lblTitulo);
	}

	/**
	 * Habilita o deshabilita el botón de alta en función de si los campos de
	 * usuario y contraseña están llenos.
	 * 
	 * Si cualquiera de los dos campos está vacío, se desactiva el botón de alta.
	 */
	private void updateAlta() {
		if (txtUsr.getText().length() == 0 || txtPwd.getText().length() == 0) {
			btnAlta.setEnabled(false);
		} else {
			btnAlta.setEnabled(true);
		}
	}

	/**
	 * Habilita o deshabilita el botón de baja en función de si hay una fila
	 * seleccionada y si los campos de usuario y contraseña están llenos.
	 * 
	 * El botón de baja solo se activa si hay una fila seleccionada en la tabla y
	 * ambos campos de texto están completos.
	 */
	private void updateBaja() {
		if (table.getSelectedRow() == -1 || txtUsr.getText().length() == 0 || txtPwd.getText().length() == 0) {
			btnBaja.setEnabled(false);
		} else {
			btnBaja.setEnabled(true);
		}
	}

	/**
	 * Habilita o deshabilita el botón de modificar según si hay una fila
	 * seleccionada y si los campos de usuario y contraseña están llenos.
	 * 
	 * El botón de modificar solo estará activo si ambos campos esten rellenos
	 * 
	 */
	private void updateModificar() {
		if (txtUsr.getText().length() == 0 || txtPwd.getText().length() == 0 || table.getSelectedRow() == -1) {
			btnModificar.setEnabled(false);
		} else {
			btnModificar.setEnabled(true);
		}
	}

	/**
	 * Limpia los campos de texto del formulario de usuario.
	 * 
	 * Además de limpiar los campos de usuario y contraseña, se actualiza el estado
	 * de los botones (alta, baja, modificar).
	 */
	private void limpiarCampos() {
		txtUsr.setText(null);
		txtPwd.setText(null);
		updateAlta();
		updateBaja();
		updateModificar();
	}

	/**
	 * Carga los usuarios desde la base de datos y los agrega en la tabla.
	 */
	public void cargarUsuariosDesdeBD() {
		for (String[] fila : miModelo.obtenerUsuarios()) {
			modeloTabla.addRow(fila);
		}
		System.out.println("Usuarios cargados");
	}

	/**
	 * Limpia todas las filas del modelo de la tabla y recarga los datos de usuarios
	 * desde la base de datos.
	 * 
	 * Útil cuando se ha hecho una modificación en los datos y se desea refrescar la
	 * vista.
	 */
	private void recargarTablaUsuarios() {
		modeloTabla.setRowCount(0);
		cargarUsuariosDesdeBD();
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
