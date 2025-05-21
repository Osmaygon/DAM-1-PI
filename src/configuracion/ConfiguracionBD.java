package configuracion;

import java.io.*;
import java.util.HashMap;
import java.util.Map;


public class ConfiguracionBD {

    private static final String RUTA = "config.ini";

    /**
     * Lee los parámetros de configuración de la base de datos desde el archivo
     * especificado por {@code RUTA}. Cada línea se interpreta como un par clave-valor,
     * separados por un dos puntos.
     *
     * @return Un {@code Map<String, String>} donde las claves son los nombres
     * de los parámetros (ej. "usr", "pwd", "url") y los valores son
     * sus respectivas configuraciones. Si el archivo no existe o hay
     * un error de lectura, se imprime la traza de la pila y se devuelve
     * un mapa vacío.
     */
    public static Map<String, String> leerConfiguracion() {
        Map<String, String> config = new HashMap<>();
        // Uso de try-with-resources para asegurar que el BufferedReader se cierra automáticamente
        try (BufferedReader br = new BufferedReader(new FileReader(RUTA))) {
            String linea;
            // Lee el archivo línea por línea hasta el final
            while ((linea = br.readLine()) != null) {
                // Divide la línea en dos partes usando el primer ":" como delimitador
                // El límite de 2 asegura que solo se divida en el primer ":", útil si los valores contienen ":"
                String[] partes = linea.split(":", 2);
                // Si la línea se pudo dividir en dos partes (clave y valor)
                if (partes.length == 2) {
                    // Almacena la clave (sin espacios iniciales/finales) y el valor (sin espacios) en el mapa
                    config.put(partes[0].trim(), partes[1].trim());
                }
            }
        } catch (IOException e) {
            // En caso de error de entrada/salida (ej. archivo no encontrado o no se puede leer)
            // se imprime la traza de la pila para depuración.
            e.printStackTrace();
        }
        return config;
    }

    /**
     * Guarda los parámetros de configuración de la base de datos (usuario, contraseña y URL)
     * en el archivo especificado por {@code RUTA}. Sobrescribe el contenido existente del archivo.
     *
     * @param usr El nombre de usuario para la conexión a la base de datos.
     * @param pwd La contraseña para la conexión a la base de datos.
     * @param url La URL de conexión a la base de datos (ej. "jdbc:mysql://localhost:3306/nombre_db").
     * Si hay un error al escribir el archivo, se imprime la traza de la pila.
     */
    public static void guardarConfiguracion(String usr, String pwd, String url) {
        // Uso de try-with-resources para asegurar que el BufferedWriter se cierra automáticamente
        // FileWriter sin el segundo argumento (o con false) sobrescribe el archivo.
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA))) {
            // Escribe el usuario en el formato "usr : valor"
            bw.write("usr : " + usr);
            bw.newLine(); // Añade una nueva línea
            // Escribe la contraseña en el formato "pwd : valor"
            bw.write("pwd : " + pwd);
            bw.newLine(); // Añade una nueva línea
            // Escribe la URL en el formato "url : valor"
            bw.write("url : " + url);
        } catch (IOException e) {
            // En caso de error de entrada/salida (ej. no se puede escribir en el archivo)
            // se imprime la traza de la pila para depuración.
            e.printStackTrace();
        }
    }
}