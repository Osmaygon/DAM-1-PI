package vista;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import controlador.Controlador;
import modelo.Modelo;
import javax.swing.JLabel;

public class _14_PanelModificacion extends JFrame implements Vista{
	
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

	public static void main(String[]args) {
		Modelo modelo = new Modelo();                  // Instanciar el modelo
	    Controlador controlador = new Controlador();   // Instanciar el controlador
	    _14_PanelModificacion frame = new _14_PanelModificacion();

	    frame.setModelo(modelo);                       // Inyectar modelo en la vista
	    frame.setControlador(controlador);             // Inyectar controlador en la vista

	    frame.setVisible(true);   
	}
	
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
		
		modeloTabla = new DefaultTableModel(new String[]{"Usuario", "Contraseña"}, 0);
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
		btnBaja.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = table.getSelectedRow();
				String usr = (String) modeloTabla.getValueAt(fila, 0);
				miModelo.eliminarUsuario(usr);
				limpiarCampos();
				modeloTabla.setRowCount(0);
				recargarTablaUsuarios();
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
				miModelo.modificarUsuario(usr, nuevoUsr, pwd);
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
				miControlador.cambiarVentana(14, 13);
			}
		});
		btnFin.setBounds(687, 529, 89, 23);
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
	
	private void updateAlta() {
		if(txtUsr.getText().length()==0 || txtPwd.getText().length()==0) {
			btnAlta.setEnabled(false);
		}else {
			btnAlta.setEnabled(true);
		}
	}
	private void updateBaja() {
		if(table.getSelectedRow() == -1) {
			btnBaja.setEnabled(false);
		}else {
			btnBaja.setEnabled(true);
		}
	}
	private void updateModificar() {
		if(txtUsr.getText().length()==0 || txtPwd.getText().length()==0 || table.getSelectedRow() == -1 ) {
			btnModificar.setEnabled(false);
		}else {
			btnModificar.setEnabled(true);
		}
	}
	private void limpiarCampos() {
		txtUsr.setText(null);
		txtPwd.setText(null);
		updateAlta();
		updateBaja();
		updateModificar();
	}
	
	private void cargarUsuariosDesdeBD() {
	    for (String[] fila : miModelo.obtenerUsuarios()) {
	        modeloTabla.addRow(fila);
	    }
	    System.out.println("Usuarios cargados");
	}
	
	private void recargarTablaUsuarios() {
	    modeloTabla.setRowCount(0); // Limpiar tabla
	    cargarUsuariosDesdeBD();    // Volver a cargar desde la BD (base de datos)
	}
			
	@Override
	public void setModelo(Modelo miModelo) {
		this.miModelo = miModelo;
		if(this.miModelo != null) {
			cargarUsuariosDesdeBD();
		}
	}

	@Override
	public void setControlador(Controlador miControlador) {
		this.miControlador = miControlador;
	}
}
