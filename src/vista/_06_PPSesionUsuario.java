package vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import controlador.Controlador;
import modelo.Modelo;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;

public class _06_PPSesionUsuario extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnLanzadera;
	private JButton btnNomUsr;
	private JTable tableIncidencias;
	private JScrollPane scrollPane;
	private JComboBox comboCampus;
	private JComboBox comboCampus_1;
	private JComboBox comboCampus_2;
	private JComboBox comboCampus_3;
	private JComboBox comboCampus_4;
	private JComboBox comboCampus_5;
	private JButton btnAplicar;
	private JLabel lblFiltros;
	private JButton btnLike;
	private JButton btnFav;
	private JButton btnNotificar;
	private JButton btnEstado;

	public static void main(String[] args) {
		_06_PPSesionUsuario frame = new _06_PPSesionUsuario();
		frame.setVisible(true);
	}

	public _06_PPSesionUsuario() {
		setTitle("PaginaPrincipalSesionUsuario");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnLanzadera = new JButton("Lanzadera");
		btnLanzadera.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(6, 0);
			}
		});
		btnLanzadera.setBounds(10, 11, 142, 23);
		contentPane.add(btnLanzadera);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(44, 101, 650, 452);
		contentPane.add(scrollPane);
		
		tableIncidencias = new JTable();
		tableIncidencias.setModel(new DefaultTableModel(
				new Object[][] { { "Lorem Ipsum", "32/13/1915", "1800", "Reportado" },
						{ "Lorem Ipsum", "54/26/2004", "200", "En Proceso" },
						{ "Lorem Ipsum", "58/16/2027", "200000", "Solucionada" },
						{ "Lorem Ipsum", "12/25/2002", "24", "Sin Solución" }, },
				new String[] { "Descripcion", "Fecha", "Likes", "Estado" }));
		scrollPane.setViewportView(tableIncidencias);

		btnNomUsr = new JButton("Nombre de usuario");
		btnNomUsr.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNomUsr.setBounds(599, 4, 142, 36);
		contentPane.add(btnNomUsr);

		comboCampus = new JComboBox();
		comboCampus.setModel(new DefaultComboBoxModel(new String[] { "Campus" }));
		comboCampus.setToolTipText("Campus");
		comboCampus.setBounds(165, 44, 87, 21);
		contentPane.add(comboCampus);

		comboCampus_1 = new JComboBox();
		comboCampus_1.setModel(new DefaultComboBoxModel(new String[] { "Edificio" }));
		comboCampus_1.setToolTipText("Campus");
		comboCampus_1.setBounds(165, 75, 87, 21);
		contentPane.add(comboCampus_1);

		comboCampus_2 = new JComboBox();
		comboCampus_2.setModel(new DefaultComboBoxModel(new String[] { "Piso" }));
		comboCampus_2.setToolTipText("Campus");
		comboCampus_2.setBounds(262, 44, 87, 21);
		contentPane.add(comboCampus_2);

		comboCampus_3 = new JComboBox();
		comboCampus_3.setModel(new DefaultComboBoxModel(new String[] { "Aula" }));
		comboCampus_3.setToolTipText("Campus");
		comboCampus_3.setBounds(262, 75, 87, 21);
		contentPane.add(comboCampus_3);

		comboCampus_4 = new JComboBox();
		comboCampus_4.setModel(new DefaultComboBoxModel(new String[] { "Fecha" }));
		comboCampus_4.setToolTipText("Campus");
		comboCampus_4.setBounds(359, 44, 87, 21);
		contentPane.add(comboCampus_4);

		comboCampus_5 = new JComboBox();
		comboCampus_5.setModel(new DefaultComboBoxModel(new String[] { "Estado" }));
		comboCampus_5.setToolTipText("Campus");
		comboCampus_5.setBounds(359, 75, 87, 21);
		contentPane.add(comboCampus_5);

		btnAplicar = new JButton("Aplicar");
		btnAplicar.setBounds(467, 75, 85, 21);
		contentPane.add(btnAplicar);

		lblFiltros = new JLabel("Filtros");
		lblFiltros.setFont(new Font("Tahoma", Font.PLAIN, 40));
		lblFiltros.setBounds(46, 44, 106, 48);
		contentPane.add(lblFiltros);
		btnLike = new JButton("Like");
		btnLike.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnLike.setBounds(701, 125, 85, 21);
		contentPane.add(btnLike);

		btnFav = new JButton("Favoritos");
		btnFav.setBounds(701, 156, 85, 21);
		contentPane.add(btnFav);

		btnNotificar = new JButton("Notificar");
		btnNotificar.setBounds(701, 187, 85, 21);
		contentPane.add(btnNotificar);

		btnEstado = new JButton("Estado");
		btnEstado.setBounds(701, 218, 85, 21);
		contentPane.add(btnEstado);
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
