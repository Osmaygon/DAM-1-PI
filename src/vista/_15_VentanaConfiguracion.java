package vista;

import configuracion.ConfiguracionBD;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Map;

public class _15_VentanaConfiguracion extends JDialog {

    private JTextField txtUsuario;
    private JTextField txtPassword;
    private JTextField txtUrl;
    private JLabel lblUsuario;

    public _15_VentanaConfiguracion(JFrame parent) {
    	setTitle("Configuración de Base de Datos");
        getContentPane().setLayout(null);
        
        lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(41, 1, 124, 32);
        getContentPane().add(lblUsuario);
        txtUsuario = new JTextField();
        txtUsuario.setBounds(150, 1, 187, 32);
        getContentPane().add(txtUsuario);

        JLabel label = new JLabel("Contraseña:");
        label.setBounds(41, 44, 124, 32);
        getContentPane().add(label);
        txtPassword = new JTextField();
        txtPassword.setBounds(150, 44, 187, 32);
        getContentPane().add(txtPassword);

        JLabel label_1 = new JLabel("URL de conexión:");
        label_1.setBounds(41, 87, 134, 32);
        getContentPane().add(label_1);
        txtUrl = new JTextField();
        txtUrl.setBounds(150, 87, 187, 32);
        getContentPane().add(txtUrl);

        // Botón para guardar la configuración
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(10, 127, 167, 32);
        btnGuardar.addActionListener(this::guardarConfiguracion); // Asocia el método guardarConfiguracion
        getContentPane().add(btnGuardar);

        // Botón para cancelar y cerrar la ventana
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(207, 127, 167, 32);
        btnCancelar.addActionListener(e -> dispose()); // Cierra la ventana sin guardar
        getContentPane().add(btnCancelar);

        // Cargar datos actuales del archivo config.ini al iniciar la ventana
        cargarConfiguracion();

        // Configuración del tamaño y posición de la ventana
        setSize(400, 200);
        setLocationRelativeTo(parent); // Centra la ventana con respecto al padre
        setVisible(true); // Hace visible la ventana
    }


    private void cargarConfiguracion() {
        Map<String, String> config = ConfiguracionBD.leerConfiguracion();
        txtUsuario.setText(config.getOrDefault("usr", ""));
        txtPassword.setText(config.getOrDefault("pwd", ""));
        txtUrl.setText(config.getOrDefault("url", ""));
    }

    private void guardarConfiguracion(ActionEvent e) {
        String usr = txtUsuario.getText().trim();
        String pwd = txtPassword.getText().trim();
        String url = txtUrl.getText().trim();

        // Validación básica: el usuario y la URL no pueden estar vacíos
        if (usr.isEmpty() || url.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                                          "El usuario y la URL no pueden estar vacíos.",
                                          "Error",
                                          JOptionPane.ERROR_MESSAGE);
            return; // Sale del método si la validación falla
        }

        // Guarda la configuración usando la clase ConfiguracionBD
        ConfiguracionBD.guardarConfiguracion(usr, pwd, url);

        // Muestra un mensaje de éxito y cierra la ventana
        JOptionPane.showMessageDialog(this,
                                      "Configuración guardada correctamente.",
                                      "Éxito",
                                      JOptionPane.INFORMATION_MESSAGE);
        dispose(); // Cierra la ventana
    }
}