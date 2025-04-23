//@Autor: Gabriel Rus
package vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import java.awt.Font;

public class _01_PPSinSesion extends JFrame implements Vista{

	private Controlador miControlador;
	private Modelo miModelo;
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tableIncidencias;
	private JScrollPane scrollPane;
	private JComboBox comboCampus;
	private JButton btnAplicar;
	private JLabel lblFiltros;
	private JButton btnLike;
	private JButton btnFav;
	private JButton btnNotificar;
	private JButton btnEstado;
	private JComboBox comboEstado;
	private JComboBox comboEdificio;
	private JComboBox comboAula;
	private JComboBox comboFecha;
	private JComboBox comboPiso;
	private JButton btnInicio;

	public static void main(String[] args) {
		_01_PPSinSesion frame = new _01_PPSinSesion();
		frame.setVisible(true);
	}

	public _01_PPSinSesion() {
		setTitle("_01_PaginaPrincipalSinSesion");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		
		btnInicio = new JButton("Inicio");
		btnInicio.setBounds(10, 23, 120, 23);
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3);
			}
		});
		contentPane.setLayout(null);
		contentPane.add(btnInicio);
		
		JButton btnMisIncidencias = new JButton("Mis Incidencias");
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3);
			}
		});
		btnMisIncidencias.setBounds(140, 23, 120, 23);
		contentPane.add(btnMisIncidencias);
		
		JButton btnReportarIncidencia = new JButton("Reportar");
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3);
			}
		});
		btnReportarIncidencia.setBounds(270, 23, 120, 23);
		contentPane.add(btnReportarIncidencia);
		
		JButton btnNotificaciones = new JButton("Notificaciones");
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3);
			}
		});
		btnNotificaciones.setBounds(400, 23, 120, 23);
		contentPane.add(btnNotificaciones);
		
		JButton btnImagen = new JButton("Imagen");
		btnImagen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3);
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
		
		tableIncidencias = new JTable();
		tableIncidencias.setModel(new DefaultTableModel(
			new Object[][] {
				{"Lorem Ipsum", "32/13/1915", "1800","Reportado",""},
				{"Lorem Ipsum", "54/26/2004", "200", "En Proceso"},
				{"Lorem Ipsum", "58/16/2027", "200000", "Solucionada"},
				{"Lorem Ipsum", "12/25/2002", "24", "Sin Solución"},
			},
			new String[] {
				"Descripcion", "Fecha", "Likes", "Estado"
			}
		));
		scrollPane.setViewportView(tableIncidencias);
		
		comboCampus = new JComboBox();
		comboCampus.setModel(new DefaultComboBoxModel(new String[] {"Campus"}));
		comboCampus.setToolTipText("Campus");
		comboCampus.setBounds(165, 60, 87, 21);
		contentPane.add(comboCampus);
		
		comboEdificio = new JComboBox();
		comboEdificio.setModel(new DefaultComboBoxModel(new String[] {"Edificio"}));
		comboEdificio.setToolTipText("Campus");
		comboEdificio.setBounds(165, 91, 87, 21);
		contentPane.add(comboEdificio);
		
		comboPiso = new JComboBox();
		comboPiso.setModel(new DefaultComboBoxModel(new String[] {"Piso"}));
		comboPiso.setToolTipText("Campus");
		comboPiso.setBounds(262, 60, 87, 21);
		contentPane.add(comboPiso);
		
		comboAula = new JComboBox();
		comboAula.setModel(new DefaultComboBoxModel(new String[] {"Aula"}));
		comboAula.setToolTipText("Campus");
		comboAula.setBounds(262, 91, 87, 21);
		contentPane.add(comboAula);
		
		comboFecha = new JComboBox();
		comboFecha.setModel(new DefaultComboBoxModel(new String[] {"Fecha"}));
		comboFecha.setToolTipText("Campus");
		comboFecha.setBounds(359, 60, 87, 21);
		contentPane.add(comboFecha);
		
		comboEstado = new JComboBox();
		comboEstado.setModel(new DefaultComboBoxModel(new String[] {"Estado"}));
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
		
		btnLike = new JButton("Like");
		btnLike.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3);
			}
		});
		btnLike.setBounds(684, 142, 85, 21);
		contentPane.add(btnLike);
		
		btnFav = new JButton("Favoritos");
		btnFav.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3);
			}
		});
		btnFav.setBounds(684, 173, 85, 21);
		contentPane.add(btnFav);
		
		btnNotificar = new JButton("Notificar");
		btnNotificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3);
			}
		});
		btnNotificar.setBounds(684, 204, 85, 21);
		contentPane.add(btnNotificar);
		
		btnEstado = new JButton("Estado");
		btnEstado.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(1, 3);
			}
		});
		btnEstado.setBounds(684, 237, 85, 21);
		contentPane.add(btnEstado);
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
