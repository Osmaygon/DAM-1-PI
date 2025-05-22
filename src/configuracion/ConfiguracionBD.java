//@Author: Gabriel Rus
package configuracion;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class ConfiguracionBD {
	/**
	 * Se crea un String para la ruta donde se va a guardar los las credenciales
	 * para acceder a la base de datos y se pone como final para que no se pueda
	 * cambiar una vez establecido e iniciado
	 */
	private static final String RUTA = "config.ini";

	public static Map<String, String> leerConfiguracion() {
		Map<String, String> config = new HashMap<>();// Se crea un mapa para almacenar la clave y el valor de cada
														// apartado
		/**
		 * Se crea un fileReader que abre el archivo que esta en la ruta de la variable
		 * RUTA y se envuelve en un bufferReader que lee bloques mas grandes en vez de
		 * caracter por caracter
		 */
		try (BufferedReader br = new BufferedReader(new FileReader(RUTA))) {
			String linea;
			// Lee el archivo línea por línea hasta el final
			while ((linea = br.readLine()) != null) {
				// Divide la línea en dos partes usando el primer ":" como separador y el 2 para
				// establecer el limite, a partir del segundo : ya no se dividira
				String[] partes = linea.split(":", 2);
				// Si la línea se puede dividir en dos partes entra en el if
				if (partes.length == 2) {
					// Almacena la clave (sin espacios iniciales/finales) y el valor (sin espacios)
					// en el mapa
					config.put(partes[0].trim(), partes[1].trim());
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return config;
	}

	/**
	 * Guarda las credenciales de configuración de la base de datos en el archivo
	 * config.ini. Sobrescribe el contenido existente del archivo.
	 *
	 * @param usr El nombre de usuario para la conexión a la base de datos.
	 * @param pwd La contraseña para la conexión a la base de datos.
	 * @param url La URL de conexión a la base de datos
	 *            ("jdbc:mysql://localhost:3306/loginregistro")
	 */
	public static void guardarConfiguracion(String usr, String pwd, String url) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA))) {
			// Se escriben el usuario la contraseña y la url añadiendolo en una nueva linea
			// cada dato
			bw.write("usr : " + usr);
			bw.newLine();
			bw.write("pwd : " + pwd);
			bw.newLine();
			bw.write("url : " + url);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}