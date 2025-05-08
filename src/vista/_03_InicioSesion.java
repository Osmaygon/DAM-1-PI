// @Autor: Oscar Fernandez
package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import modelo.Modelo;
import javax.swing.JPasswordField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class _03_InicioSesion extends JFrame implements Vista {

    private Controlador miControlador;
    private Modelo miModelo;

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JButton btnInicio;
    private JPanel panel;
    private JLabel lblInicioSesion;
    private JLabel lblFoto;
    private JLabel lblOlvidoPwd;
    private Color colorApagado = Color.LIGHT_GRAY;
    private Color colorEncendido = Color.BLUE;
    private JLabel lblRegistro;
    private JButton btnVer;
    private JButton btnVer_1;
    private JTextField txtCorreo;
    private JPasswordField passwordField;
    private String textoInicialCorreo = "Correo Electronico";
    private String textoInicialContraseña = "Contraseña";
    private Color colorTextoNormal = Color.BLACK;
    private JButton btnIniciarSesion;
    private JLabel lblRespuesta;

    public static void main(String[] args) {
        _03_InicioSesion frame = new _03_InicioSesion();
        frame.setVisible(true);
    }

    public _03_InicioSesion() {
        setTitle("InicioSesion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        contentPane = new JPanel();
        contentPane.setForeground(new Color(255, 255, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        btnInicio = new JButton("Inicio");
        btnInicio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                miControlador.cambiarVentana(3, 1);
            }
        });

        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon(_03_InicioSesion.class.getResource("/img/LogoPInoName-removebg-preview (1).png")));
        lblNewLabel.setBounds(316, 0, 169, 110);
        contentPane.add(lblNewLabel);
        btnInicio.setBounds(10, 11, 142, 23);
        contentPane.add(btnInicio);

        panel = new JPanel();
        panel.setBackground(new Color(255, 255, 255));
        panel.setForeground(new Color(128, 128, 128));
        panel.setBounds(136, 110, 499, 400);
        contentPane.add(panel);
        panel.setLayout(null);

        btnVer_1 = new JButton("");
        btnVer_1.setIcon(new ImageIcon(_03_InicioSesion.class.getResource("/img/Ver2.jpg")));
        btnVer_1.setForeground(Color.WHITE);
        btnVer_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnVer_1.setBorderPainted(false);
        btnVer_1.setBackground(Color.WHITE);
        btnVer_1.setBounds(408, 143, 49, 30);
        btnVer_1.setVisible(false); // Inicialmente btnVer_1 oculto

        btnVer = new JButton("");
        btnVer.setVisible(true);
        btnVer.setIcon(new ImageIcon(_03_InicioSesion.class.getResource("/img/Ver3.jpg")));
        btnVer.setBackground(new Color(255, 255, 255));
        btnVer.setForeground(new Color(0, 0, 0)); // Asegúrate de que el foreground sea visible
        btnVer.setOpaque(true);
        btnVer.setBorderPainted(false);
        btnVer.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnVer.setBounds(408, 143, 49, 30);
        panel.add(btnVer);

        btnVer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	passwordField.setEchoChar((char) 0);
                btnVer.setVisible(false);
                btnVer_1.setVisible(true);
            }
        });
        panel.add(btnVer_1);

        btnVer_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	passwordField.setEchoChar('●');
                btnVer_1.setVisible(false);
                btnVer.setVisible(true);
            }
        });

        txtCorreo = new JTextField();
        txtCorreo.addKeyListener(new KeyAdapter() {
        	@Override
        	public void keyReleased(KeyEvent e) {
        		updateInicioSesion();
        	}
        });
      
        txtCorreo.setFont(new Font("Tahoma", Font.PLAIN, 14));
        txtCorreo.setText(textoInicialCorreo);
        txtCorreo.setForeground(colorApagado);
        txtCorreo.setBounds(103, 71, 303, 35);
        panel.add(txtCorreo);
        txtCorreo.setColumns(10);

        txtCorreo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (txtCorreo.getText().equals(textoInicialCorreo)) {
                    txtCorreo.setText("");
                    txtCorreo.setForeground(colorTextoNormal);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (txtCorreo.getText().isEmpty()) {
                    txtCorreo.setText(textoInicialCorreo);
                    txtCorreo.setForeground(colorApagado);
                }
            }
        });

        btnIniciarSesion = new JButton("Iniciar Sesión");
        btnIniciarSesion.setBackground(new Color(255, 128, 128));
        btnIniciarSesion.setOpaque(true);
        btnIniciarSesion.setBorderPainted(false);
        btnIniciarSesion.setForeground(new Color(0, 0, 0));
        btnIniciarSesion.setEnabled(false);
        btnIniciarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	miControlador.login();
            }
        });
        btnIniciarSesion.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnIniciarSesion.setBounds(184, 250, 143, 23);
        panel.add(btnIniciarSesion);

        lblOlvidoPwd = new JLabel("¿Has olvidado tu contraseña?");
        lblOlvidoPwd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                miControlador.cambiarVentana(3, 4);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lblOlvidoPwd.setForeground(colorEncendido);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lblOlvidoPwd.setForeground(colorApagado);
            }
        });
        lblOlvidoPwd.setForeground(new Color(211, 211, 211));
        lblOlvidoPwd.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblOlvidoPwd.setBounds(159, 300, 207, 20);
        panel.add(lblOlvidoPwd);

        lblRegistro = new JLabel("¿Todavia no tienes cuenta?");
        lblRegistro.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                miControlador.cambiarVentana(3, 2);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lblRegistro.setForeground(colorEncendido);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lblRegistro.setForeground(colorApagado);
            }
        });
        lblRegistro.setForeground(new Color(211, 211, 211));
        lblRegistro.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblRegistro.setBounds(165, 335, 207, 20);
        panel.add(lblRegistro);

        lblInicioSesion = new JLabel("Inicio Sesión\r\n");
        lblInicioSesion.setBounds(159, 10, 207, 40);
        panel.add(lblInicioSesion);
        lblInicioSesion.setFont(new Font("Verdana", Font.PLAIN, 30));

        passwordField = new JPasswordField();
        passwordField.addKeyListener(new KeyAdapter() {
        	@Override
        	public void keyReleased(KeyEvent e) {
        		updateInicioSesion();
        	}
        });
      
        passwordField.setText(textoInicialContraseña);
        passwordField.setForeground(colorApagado);
        passwordField.setBounds(103, 138, 305, 35);
        panel.add(passwordField);
        
        lblRespuesta = new JLabel("");
        lblRespuesta.setBounds(133, 194, 233, 30);
        panel.add(lblRespuesta);

        passwordField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).equals(textoInicialContraseña)) {
                    passwordField.setText("");
                    passwordField.setForeground(colorTextoNormal);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (passwordField.getPassword().length == 0) {
                    passwordField.setText(textoInicialContraseña);
                    passwordField.setForeground(colorApagado);
                }
            }
        });

        lblFoto = new JLabel("");
        lblFoto.setIcon(new ImageIcon(_03_InicioSesion.class.getResource("/img/CampusUE.jpg")));
        lblFoto.setBounds(0, 0, 800, 600);
        contentPane.add(lblFoto);
    }
    
    private void updateInicioSesion() {
		if (txtCorreo.getText().length() == 0 || passwordField.getPassword().length == 0) {
			btnIniciarSesion.setEnabled(false);

		} else {
			btnIniciarSesion.setEnabled(true);
		}
    }
	public String getUsr() {

		return txtCorreo.getText();
	}

	public String getPwd() {
		// TODO Auto-generated method stub
		return String.valueOf(passwordField.getPassword());
	}
//	public void actualizar() {
//		String resultado = miModelo.getResultado();
//		if (resultado.equals("Correcto")) {
//			miControlador.cambiarVentana(3, 4);
//		} else if (resultado.equals("Incorrecto")) {
//			lblRespuesta.setText("Usuario o contraseña incorrectos");
//		}
//	}Este tambien hay que modificarlo con el modelo de victor para usar su metodo
    @Override
    public void setModelo(Modelo miModelo) {
        this.miModelo = miModelo;
    }

    @Override
    public void setControlador(Controlador miControlador) {
        this.miControlador = miControlador;
    }
}