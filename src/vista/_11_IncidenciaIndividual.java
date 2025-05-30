// @Autor: Oscar Mayoral 
package vista;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.Base64;

import javax.imageio.ImageIO;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;
import javax.swing.JTextField;
import javax.swing.SwingConstants;


public class _11_IncidenciaIndividual extends JFrame implements Vista {

	private Controlador miControlador;
	private Modelo miModelo;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnInicio;
	private JPanel panel_1;
	private JLabel lblIMG;
	private JTextArea txtDescripcion;
	private JLabel lblAula;
	private JPanel panel_2;
	private JLabel lblEstado;
	private JPanel panel;
	private JButton btnMisIncidencias;
	private JButton btnReportarIncidencia;
	private JButton btnNotificaciones;
	private JLabel lblPiso;
	private JTextField txtCampus;
	private JTextField txtEdificio;
	private JTextField txtPiso;
	private JTextField txtAula;
	
	 private int idIncidenciaActual;
	 private JLabel lblIDincidencia;
	 private JComboBox comboEstado;
	 private JButton btnEliminar;
	 private JButton btnModificar;
	 private JButton btnImagen;
	 private JLabel lblNombreUsuario;

	public _11_IncidenciaIndividual() {
		setTitle("IncidenciaIndividual");
		 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		    setBounds(100, 100, 800, 600);

		    // Carga la imagen de fondo
		    ImageIcon fondoIcon = new ImageIcon(getClass().getResource("/img/fondo1.png")); // cambia la ruta
		    Image imagenFondo = fondoIcon.getImage();

		    // JPanel anónimo con imagen de fondo
		    JPanel contentPane = new JPanel() {
		        @Override
		        protected void paintComponent(Graphics g) {
		            super.paintComponent(g);
		            g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
		        }
		    };

		    contentPane.setLayout(null);
		    contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		    setContentPane(contentPane);
		    
		btnInicio = new JButton("");
		btnInicio.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Inicio1.png")));
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(11, 6, 12);
			}
		});
		btnInicio.setBounds(10, 19, 69, 21);
		contentPane.add(btnInicio);

		panel = new JPanel();
		panel.setForeground(new Color(0, 0, 0));
		panel.setBackground(new Color(192, 192, 192));
		panel.setBounds(100, 80, 600, 418);
		contentPane.add(panel);
		panel.setLayout(null);
		
				txtDescripcion = new JTextArea();
				txtDescripcion.setBackground(new Color(255, 255, 255));
				
						txtDescripcion.setBounds(0, 315, 600, 138);
						panel.add(txtDescripcion);

		panel_1 = new JPanel();
		panel_1.setBounds(0, 0, 459, 30);
		panel.add(panel_1);
		panel_1.setLayout(null);

		lblPiso = new JLabel("Piso");
		lblPiso.setBounds(229, 5, 34, 14);
		panel_1.add(lblPiso);

		lblAula = new JLabel("Aula");
		lblAula.setBounds(327, 5, 37, 14);
		panel_1.add(lblAula);
		
		txtCampus = new JTextField();
		txtCampus.setBounds(30, 2, 98, 20);
		panel_1.add(txtCampus);
		txtCampus.setColumns(10);
		
		txtEdificio = new JTextField();
		txtEdificio.setBounds(138, 2, 81, 20);
		panel_1.add(txtEdificio);
		txtEdificio.setColumns(10);
		
		txtPiso = new JTextField();
		txtPiso.setBounds(259, 2, 44, 20);
		panel_1.add(txtPiso);
		txtPiso.setColumns(10);
		
		txtAula = new JTextField();
		txtAula.setBounds(357, 2, 38, 20);
		panel_1.add(txtAula);
		txtAula.setColumns(10);
		
		lblIDincidencia = new JLabel("");
		lblIDincidencia.setBounds(405, 5, 46, 14);
		panel_1.add(lblIDincidencia);

		lblIMG = new JLabel("");
		lblIMG.setIcon(null);
		lblIMG.setIcon(new ImageIcon(_11_IncidenciaIndividual.class.getResource("")));
		lblIMG.setBounds(93, 31, 395, 284);
		panel.add(lblIMG);

		panel_2 = new JPanel();
		panel_2.setBounds(459, 0, 141, 30);
		panel.add(panel_2);

		lblEstado = new JLabel("Estado");
		panel_2.add(lblEstado);

		comboEstado = new JComboBox<>();
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("Tipos de estado"); // Este será el placeholder inicial y no seleccionable
        model.addElement("Abierta");
        model.addElement("Cerrada");
        model.addElement("Finalizada");
        comboEstado.setModel(model);
        comboEstado.setBounds(100, 509, 142, 22);
        contentPane.add(comboEstado);
        
        comboEstado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	 String selectedState = (String) comboEstado.getSelectedItem();
            	 lblEstado.setText(selectedState);
                // Comprueba si la opción seleccionada es la primera ("Tipos de estado")
                if (comboEstado.getSelectedIndex() == 0) {
                    // Si es la primera opción, muestra un mensaje (opcional)
                    JOptionPane.showMessageDialog(_11_IncidenciaIndividual.this, "Por favor, selecciona un estado válido.", "Selección Inválida", JOptionPane.WARNING_MESSAGE);
                    // Y vuelve a seleccionar la opción que estaba antes o no hagas nada
                    // (Aquí no hacemos nada para que la selección se quede en "Tipos de estado"
                    // hasta que el usuario elija algo diferente, pero la validación se hace al enviar)
                }
            }
        });

		btnModificar = new JButton("Confirmar cambios");
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 String[] datosParaEnviar = obtenerDatosParaModificarIncidencia();

	                if (datosParaEnviar != null) { // Asegurarse de que se obtuvieron datos válidos
	                    //  Llamar al método del controlador para procesar la modificación
	                    miControlador.procesarModificacionIncidencia(datosParaEnviar);

	                    // El controlador ya se encarga de mostrar los JOptionPane de éxito/error
	                    // y de actualizar las tablas si es necesario.
	                    // Si quieres hacer algo específico en la vista después (ej. cerrar la ventana),
	                    // puedes hacerlo aquí.
	                } else {
	                    // El método obtenerDatosParaModificarIncidencia ya imprime un error si idIncidenciaActual es 0
	                    // Podrías añadir un JOptionPane aquí si quieres que el usuario vea un mensaje visual.
	                    JOptionPane.showMessageDialog(_11_IncidenciaIndividual.this, "No se pudo obtener el ID de la incidencia para modificar.", "Error de Datos", JOptionPane.WARNING_MESSAGE);
	                }
	            }
	        });
			
		
		btnModificar.setBounds(524, 509, 176, 23);
		contentPane.add(btnModificar);

		JButton btnMisIncidencias = new JButton("");
		btnMisIncidencias.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/MisIncidencia.png")));
		btnMisIncidencias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(11, 7, -1);
			}
		});
		btnMisIncidencias.setBounds(99, 19, 153, 21);
		contentPane.add(btnMisIncidencias);
		
		JButton btnReportarIncidencia = new JButton("");
		btnReportarIncidencia.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/reportar1.png")));
		btnReportarIncidencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(11, 8, -1);
			}
		});
		btnReportarIncidencia.setBounds(269, 19, 112, 21);
		contentPane.add(btnReportarIncidencia);
		
		JButton btnNotificaciones = new JButton("");
		btnNotificaciones.setIcon(new ImageIcon(_06_PPSesionUsuario.class.getResource("/img/Notificaciones1.png")));
		btnNotificaciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(11, 9, -1);
			}
		});
		btnNotificaciones.setBounds(401, 19, 162, 21);
		contentPane.add(btnNotificaciones);

		lblNombreUsuario = new JLabel("");
		lblNombreUsuario.setBounds(563, 25, 140, 18);
		lblNombreUsuario.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(lblNombreUsuario);

		btnImagen = new JButton("");
		btnImagen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miControlador.cambiarVentana(11, 10, -1);
			
			}
		});
		btnImagen.setBounds(707, 4, 69, 60);
		contentPane.add(btnImagen);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				int confirmacion = JOptionPane.showConfirmDialog(
						_11_IncidenciaIndividual.this, // Componente padre para el diálogo (null para centrarlo)
	                    "¿Está seguro de que desea eliminar la incidencia con ID: " + idIncidenciaActual + "?",
	                    "Confirmar Eliminación",
	                    JOptionPane.YES_NO_OPTION,
	                    JOptionPane.WARNING_MESSAGE // Ícono de advertencia
	                );

	                // Si el usuario confirma (hace clic en "Sí")
	                if (confirmacion == JOptionPane.YES_OPTION) {
	                    // 2. Llamar al método del controlador para eliminar la incidencia
	                    // Es el controlador quien tiene la lógica para comunicarse con el Modelo.
	                    miControlador.eliminarIncidenciaPorUsuario(idIncidenciaActual);
	                   
	                   

	                    // 3. Después de solicitar la eliminación, cerrar esta ventana de detalle
	                    // Esto asume que la eliminación fue exitosa (el controlador se encargará de esto)
	                     // Cierra esta ventana (_11_IncidenciaIndividual)
	                }
	            }
	        });
		
		btnEliminar.setBounds(340, 509, 89, 22);
		contentPane.add(btnEliminar);
	}

		
	
	
	public String[] obtenerDatosParaModificarIncidencia() {
	    // Es crucial tener el ID de la incidencia que estamos modificando.
	    // Si no tenemos un ID válido, no podemos modificar.
	    if (idIncidenciaActual == 0) { // O cualquier otro valor que indique que no hay una incidencia cargada
	        System.err.println("Error: No hay una incidencia cargada para modificar (idIncidenciaActual es 0 o inválido).");
	        return null; // O lanza una excepción, dependiendo de tu manejo de errores
	    }

	    String[] datosModificados = new String[7]; // Asumiendo 7 campos para modificar (ID, Descripción, Estado, Campus, Edificio, Piso, Aula)

	    // Recopila los datos de los componentes de la UI
	    datosModificados[0] = txtDescripcion.getText();  // Nueva Descripción
	    datosModificados[1] = lblEstado.getText();       // Nuevo Estado (si es modificable por el usuario, si no, se omitiría o se manejaría diferente)
	    datosModificados[2] = txtCampus.getText();       // Nuevo Campus
	    datosModificados[3] = txtEdificio.getText();     // Nuevo Edificio
	    datosModificados[4] = txtPiso.getText();         // Nuevo Piso
	    datosModificados[5] = txtAula.getText();         // Nueva Aula
	    datosModificados[6] = String.valueOf(idIncidenciaActual); // El ID de la incidencia que se está modificando

	    return datosModificados;
	}
	
	 public void mostrarDatosIncidencia(String[] datos, String usuarioCreadorIncidencia, String rolUsuarioActual, String nombreUsuarioActual) {
	        System.out.println("Mostrando incidencia...");
	        System.out.println(miModelo.getRol());
	        txtDescripcion.setText(datos[0]);
	        String estadoActual = datos[1];
	        lblEstado.setText(estadoActual);

	        
	      
	        try {
		        if (datos[8] != null && !datos[8].isEmpty()) {
		            byte[] imageBytes = Base64.getDecoder().decode(datos[8]);
		            ByteArrayInputStream bais = new ByteArrayInputStream(imageBytes);
		            BufferedImage bufferedImage = ImageIO.read(bais);

		            // Escalado opcional (para ajustar la imagen al JLabel)
		            Image scaledImage = bufferedImage.getScaledInstance(lblIMG.getWidth(), lblIMG.getHeight(), Image.SCALE_SMOOTH);
		            lblIMG.setIcon(new ImageIcon(scaledImage));
		        } else {
		            lblIMG.setIcon(null); // Limpia si no hay imagen
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		        lblIMG.setIcon(null); // En caso de error, limpiar el icono
		    }
	        
	

	        txtCampus.setText(datos[2]);
	        txtEdificio.setText(datos[3]);
	        txtPiso.setText(datos[4]);
	        txtAula.setText(datos[5]);
	        lblIDincidencia.setText(datos[6]);
	        idIncidenciaActual = Integer.parseInt(datos[6]);

	        boolean esAdmin = "A".equalsIgnoreCase(rolUsuarioActual);
	        boolean esCreador = usuarioCreadorIncidencia.equals(nombreUsuarioActual);

	        boolean puedeModificarEliminar = esAdmin || esCreador;
	        boolean modificarEstado = esAdmin;

	        btnModificar.setEnabled(puedeModificarEliminar);
	        btnEliminar.setEnabled(puedeModificarEliminar);
	        comboEstado.setEnabled(modificarEstado);
	        txtDescripcion.setEditable(puedeModificarEliminar);
	        txtCampus.setEditable(puedeModificarEliminar);
	        txtEdificio.setEditable(puedeModificarEliminar);
	        txtPiso.setEditable(puedeModificarEliminar);
	        txtAula.setEditable(puedeModificarEliminar);
	        lblIDincidencia.setEnabled(false);
	        lblEstado.setEnabled(false);
	    }
		public void mostrarUsuario() {
		    // Es crucial ejecutar las actualizaciones de la UI en el EDT
		   
		        // Obtenemos el nombre de usuario del modelo
		        String nombreUsuario = miModelo.getUsrActual();

		        // Comprobamos si no es nulo y si no está vacío (esto es más robusto)
		        if (nombreUsuario != null && !nombreUsuario.isEmpty()) {
		            lblNombreUsuario.setText(nombreUsuario); // Puedes añadir un prefijo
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




	public void setFoto(ImageIcon foto) {
		// TODO Auto-generated method stub
		
	}
}
