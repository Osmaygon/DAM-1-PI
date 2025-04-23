//@Author Victor Fdez
package vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JList;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.AbstractListModel;

public class _14_Ayuda extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnLanzadera;
	private JTextField txtBuscador;

	public static void main(String[] args) {
		_14_Ayuda frame = new _14_Ayuda();
		frame.setVisible(true);
	}

	public _14_Ayuda() {
		setTitle("Ayuda");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnLanzadera = new JButton("Lanzadera");
		btnLanzadera.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(14, 0);
			}
		});
		btnLanzadera.setBounds(10, 23, 120, 23);
		contentPane.add(btnLanzadera);
		
		JButton btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);
		
		JButton btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);
		
		JButton btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);
		
		JButton btnImagen = new JButton("Imagen");
		btnImagen.setBounds(697, 4, 79, 60);
		contentPane.add(btnImagen);
		
		JLabel lblNewLabel = new JLabel("Nombre de Usuario");
		lblNewLabel.setBounds(569, 25, 104, 18);
		contentPane.add(lblNewLabel);
		
		txtBuscador = new JTextField();
		txtBuscador.setText("Buscador");
		txtBuscador.setBounds(140, 81, 495, 20);
		contentPane.add(txtBuscador);
		txtBuscador.setColumns(10);
		
		JList list = new JList();
		list.setModel(new AbstractListModel() {
			String[] values = new String[] {"Olvido de Contraseña", "Información a dar para entender cómo funciona la ventana 'Olvido de Contraseña'", "", "Registro", "Información a dar para entender cómo funciona la ventana 'Registro'", "", "Reportar Incidencia", "Información a dar para entender cómo funciona la ventana 'Reportar'", "", "Estado de Incidencia", "Información a dar para entender cómo funcionan los estados de las 'Incidencias'", "", "Han borrado mi Incidencia, ¿por qué?", "Información a dar para entender cómo funciona la administración de 'Incidencias'"};
			public int getSize() {
				return values.length;
			}
			public Object getElementAt(int index) {
				return values[index];
			}
		});
		list.setBounds(140, 135, 495, 257);
		contentPane.add(list);
	}

	@Override
	public void setModelo(Modelo miModelo) {
		this.miModelo=miModelo;
	}

	@Override
	public void setControlador(Controlador miControlador) {
		this.miControlador=miControlador;
	}
}
