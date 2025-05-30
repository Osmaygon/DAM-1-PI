//Author: Víctor Fernández
package modelo;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

import vista.Vista;
import vista._03_InicioSesion;

public class Modelo {
	private Vista[] misVistas;
	private Connection conexion;

	private String usrActual;
	private String resultado;
	private _03_InicioSesion miVista;
	// Ruta del archivo
	private static final String RUTA = "config.ini";

	// intento la conexion con la base de datos
	public Modelo() {
		cargarBD();

	}

	/**
	 * lee el .ini coge los datos internos y mediante ellos se introducen en la
	 * aplicacion automaticamente
	 * 
	 * @return
	 */
	public boolean cargarBD() {
		Map<String, String> config = leerConfiguracion();
		String user = config.get("usr");
		String pwd = config.get("pwd");
		String url = config.get("url");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conexion = DriverManager.getConnection(url, user, pwd);
			System.out.println("-> Conexión con MySQL establecida");
			return true;
		} catch (ClassNotFoundException e) {
			JOptionPane.showMessageDialog(null, "Error: Driver JDBC no encontrado", "Error de Conexión",
					JOptionPane.ERROR_MESSAGE);
			System.out.println("Driver JDBC No encontrado");
			e.printStackTrace();
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null,
					"No se pudo conectar a la base de datos.Revise las credenciales o el estado del servidor.",
					"Error de Conexión", JOptionPane.ERROR_MESSAGE);
			System.out.println("Error al conectarse a la BD");
			e.printStackTrace();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Error general de conexión.", "Error", JOptionPane.ERROR_MESSAGE);
			System.out.println("Error general de Conexión");
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * Se crea el mapa y abre el archivo ubicado en la ruta de la variable RUTA y se
	 * envuelve en un BufferedReader que permite leer bloques más grandes en lugar
	 * de carácter por carácter.
	 * 
	 * @return
	 */
	public static Map<String, String> leerConfiguracion() {
		// Se crea un mapa para almacenar clave y valor de cada apartado
		Map<String, String> config = new HashMap<>();

		try (BufferedReader br = new BufferedReader(new FileReader(RUTA))) {
			String linea;
			// Lee el archivo línea por línea hasta llegar al final
			while ((linea = br.readLine()) != null) {
				// Divide la línea en dos partes usando ":" como separador, máximo en 2 partes
				String[] partes = linea.split(":", 2);
				// Si la línea contiene al menos una clave y un valor separados por ":", entra
				if (partes.length == 2) {
					// Almacena la clave y el valor en el mapa, quitando espacios alrededor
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
			// Se escriben el usuario, la contraseña y la URL en líneas separadas
			bw.write("usr : " + usr);
			bw.newLine();
			bw.write("pwd : " + pwd);
			bw.newLine();
			bw.write("url : " + url);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public String getUsrActual() {
		return usrActual;
	}

	public void setUsrActual(String USRActual) {
		usrActual = USRActual;
	}

	public void setVistas(Vista[] misVistas) {
		this.misVistas = misVistas;
	}

	public void setVistaInicioSesion(_03_InicioSesion vistaInicioSesion) {
		this.miVista = vistaInicioSesion;
	}

	/**
	 * Metodo para recoger el rol de un usuario
	 * 
	 * @return devuelve el rol que recoge de el usuario actual
	 */
	public String getRol() {
		String rol = "";
		String sql = "SELECT ROL FROM USERS WHERE USR = ?";
		try (var stmt = conexion.prepareStatement(sql)) {
			stmt.setString(1, usrActual);
			var rs = stmt.executeQuery();
			if (rs.next()) {
				rol = rs.getString("ROL");
			}
			return rol;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * metodo para comprobar si es posible hacer el login, recoge y compara con la
	 * DB si son existentes y cual es su rol es ese caso si no existe mandara al
	 * metodo actualiar sin enviar nungun rol seleccionado
	 * 
	 * @param USR usuario escrito en el formulario
	 * @param PWD contraseña escrita en el formuario
	 */

	public String comprobarLogin(String USR, String PWD) {
		String rol = "";
		String pwdHash = hashearPwd(PWD);
		String sql = "SELECT * FROM USERS WHERE USR = ? AND PWD = ?";
		try (var stmt = conexion.prepareStatement(sql)) {
			stmt.setString(1, USR);
			stmt.setString(2, pwdHash);
			var rs = stmt.executeQuery();

			// si existe un usuario con esas credenciales entra en el if
			if (rs.next()) {
				rol = rs.getString("ROL");

				usrActual = USR;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return rol;
		}
		return rol;
	}

	/**
	 * metodo que se ejecuta al apretar el boton de registrarse y despues de haberse
	 * comprobado anteriormente si el usuario no existe
	 * 
	 * @param USR
	 * @param PWD
	 * @param ROL
	 * @param pregunta
	 * @param respuesta
	 * @param pregunta2
	 * @param respuesta2
	 * @return
	 */
	public boolean registrarUsuario(String USR, String PWD, String ROL, int pregunta, String respuesta, int pregunta2,
			String respuesta2) {

		// Insertamos nuevo usuario, incluye el rol
		String insertSql = "INSERT INTO USERS (USR, PWD, ROL, nickname) VALUES (?, ?, ?, ?)";
		String insertPreguntasSql = "INSERT INTO rellenar (usuario_correo, preguntas_seguridad_id_pregunta, respuesta) VALUES (?, ?, ?)";
		String insertPreguntas2Sql = "INSERT INTO rellenar (usuario_correo, preguntas_seguridad_id_pregunta, respuesta) VALUES (?, ?, ?)";
		String pwdHash = hashearPwd(PWD);
		try (var insertStmt = conexion.prepareStatement(insertSql);
				var insertPreguntasStmt = conexion.prepareStatement(insertPreguntasSql);
				var insertPreguntas2Stmt = conexion.prepareStatement(insertPreguntas2Sql)) {
			// primer insert
			insertStmt.setString(1, USR);
			insertStmt.setString(2, pwdHash);
			insertStmt.setString(3, ROL);
			insertStmt.setString(4, USR);
			insertStmt.executeUpdate();
			// segundo insert primera pregunta
			insertPreguntasStmt.setString(1, USR);
			insertPreguntasStmt.setInt(2, pregunta);
			insertPreguntasStmt.setString(3, respuesta);
			insertPreguntasStmt.executeUpdate();
			// tercer insert segunda pregunta
			insertPreguntas2Stmt.setString(1, USR);
			insertPreguntas2Stmt.setInt(2, pregunta2);
			insertPreguntas2Stmt.setString(3, respuesta2);
			insertPreguntas2Stmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Metodo que compueba en el registro si el usuario ya existe o no al
	 * registrarte
	 * 
	 * @param USR correo nuevo
	 * @return devuelve una confirmacion
	 */
	public boolean comprobarUsr(String USR) {
		String checkSql = "SELECT USR FROM USERS WHERE USR = ?";
		try (var checkStmt = conexion.prepareStatement(checkSql)) {
			checkStmt.setString(1, USR);
			var rs = checkStmt.executeQuery();
			if (rs.next()) {
				// si existe ese usuario
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	/**
	 * Metodo para hashear la contraseña
	 * 
	 * @param texto que se hashea
	 * @return la contraseñahasheada y en hexadecimal
	 */
	public static String hashearPwd(String texto) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] hashBytes = md.digest(texto.getBytes());

			StringBuilder sb = new StringBuilder();
			for (byte b : hashBytes) {
				// convierte a hexadecimal
				sb.append(String.format("%02x", b));
			}
			return sb.toString();
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 * Metodo para recibir la información de la tabla incidencias de la base de //
	 * datos y utilizarla para la vista sesion usuario, ya que se necesitan mostrar
	 * todas las incidencias
	 * 
	 * @return
	 */
	public List<String[]> obtenerIncidenciasSesionUsuario() {
		List<String[]> IncidenciasSinSesion = new ArrayList<>();
		String sql = "SELECT id_incidencia, descripcion, fecha, me_gusta, estado FROM incidencias";

		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				String[] fila = new String[5];
				fila[0] = rs.getString("id_incidencia");
				fila[1] = rs.getString("descripcion");
				fila[2] = rs.getString("fecha");
				fila[3] = rs.getString("me_gusta");
				fila[4] = rs.getString("estado");
				IncidenciasSinSesion.add(fila);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return IncidenciasSinSesion;
	}

	/**
	 * Metodo para recibir la información de la tabla incidencias de la base de //
	 * datos y utilizarla para la vista sin sesion, ya que solo se deben de mostrar
	 * 10 incidencias
	 * 
	 * @return
	 */
	public List<String[]> obtenerIncidenciasSinSesion() {
		List<String[]> IncidenciasSinSesion = new ArrayList<>();
		String sql = "SELECT descripcion, fecha, me_gusta, estado FROM incidencias LIMIT 10";

		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				String[] fila = new String[4];
				fila[0] = rs.getString("descripcion");
				fila[1] = rs.getString("fecha");
				fila[2] = rs.getString("me_gusta");
				fila[3] = rs.getString("estado");
				IncidenciasSinSesion.add(fila);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return IncidenciasSinSesion;
	}

	/**
	 * Metodo para obtener una lista de usuarios desde la base de datos
	 *
	 * @return Una lista de arrays, donde cada array contiene el nombre de usuario y
	 *         la contraseña.
	 */
	public List<String[]> obtenerUsuarios() {
		List<String[]> usuarios = new ArrayList<>();
		String sql = "SELECT USR, PWD FROM USERS";
		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				String[] fila = new String[2];
				fila[0] = rs.getString("USR");
				fila[1] = rs.getString("PWD");
				usuarios.add(fila);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return usuarios;
	}

	/**
	 * Agrega un nuevo usuario a la base de datos.
	 *
	 * @param usr Nombre de usuario.
	 * @param pwd Contraseña del usuario sin hashear.
	 * @return true si el usuario fue agregado correctamente, false en caso
	 *         contrario.
	 */
	public boolean agregarUsuarios(String usr, String pwd) {
		if (!comprobarUsr(usr))
			return false;

		String sql = "INSERT INTO USERS (USR, PWD, nickname, ROL) VALUES (?, ?, ?, ?)";
		String pwdHash = hashearPwd(pwd);
		try (var ps = conexion.prepareStatement(sql)) {
			ps.setString(1, usr);
			ps.setString(2, pwdHash);
			ps.setString(3, usr);
			ps.setString(4, "U");
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Elimina un usuario de la base de datos.
	 *
	 * @param usr El nombre del usuario a eliminar.
	 * @return true si el usuario fue eliminado correctamente, false en caso
	 *         contrario.
	 */
	public boolean eliminarUsuario(String usr) {
		String sqlEliminarUsr = "DELETE FROM USERS WHERE USR = ?";
		try (var ps = conexion.prepareStatement(sqlEliminarUsr)) {
			ps.setString(1, usr);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Modifica el nombre de un usuario existente.
	 *
	 * @param usr      Nombre actual del usuario.
	 * @param nuevoUsr Nuevo nombre del usuario.
	 * @return true si la modificacion fue exitosa, false en caso contrario.
	 */
	public boolean modificarUsuario(String usr, String nuevoUsr) {
		String sql = "UPDATE USERS SET USR = ? WHERE USR = ?";
		try (var ps = conexion.prepareStatement(sql)) {
			ps.setString(1, nuevoUsr);
			ps.setString(2, usr);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Obtiene todas las incidencias registradas, útil para administradores.
	 *
	 * @return Lista de incidencias donde cada elemento es un array con: usuario,
	 *         descripción, fecha, me gusta y estado.
	 */
	public List<String[]> obtenerIncidenciasAdmin() {
		List<String[]> IncidenciasAdmin = new ArrayList<>();
		String sql = "SELECT ID_INCIDENCIA,USR, DESCRIPCION, FECHA, ME_GUSTA, ESTADO FROM INCIDENCIAS";
		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				String[] fila = new String[6];
				fila[0] = rs.getString("ID_INCIDENCIA");
				fila[1] = rs.getString("USR");
				fila[2] = rs.getString("DESCRIPCION");
				fila[3] = rs.getString("FECHA");
				fila[4] = rs.getString("ME_GUSTA");
				fila[5] = rs.getString("ESTADO");
				IncidenciasAdmin.add(fila);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return IncidenciasAdmin;
	}

	/**
	 * Metodo para obtener la informacion de las incidencias del usuario con el que
	 * se haya iniciado sesion
	 * 
	 * @return Incidencias del usuario
	 */
	public List<String[]> obtenerMisIncidencias() {
		List<String[]> MisIncidencias = new ArrayList<>();
		String sql = "SELECT ID_INCIDENCIA,DESCRIPCION, FECHA, ME_GUSTA, ESTADO FROM INCIDENCIAS WHERE USR = ?";

		try (var stmt = conexion.prepareStatement(sql)) {

			stmt.setString(1, usrActual);
			try (var rs = stmt.executeQuery()) {

				while (rs.next()) {
					String[] fila = new String[5];
					fila[0] = rs.getString("ID_INCIDENCIA");
					fila[1] = rs.getString("DESCRIPCION");
					fila[2] = rs.getString("FECHA");
					fila[3] = rs.getString("ME_GUSTA");
					fila[4] = rs.getString("ESTADO");
					MisIncidencias.add(fila);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return MisIncidencias;
	}

	/**
	 * Metodo para recoger la informacion de la tabla Notificar o de la tabla
	 * favoritos del usuario con el que se haya iniciado sesion y segun la
	 * informacion que reciba por parametro respecto al combobox
	 * 
	 * @param tabla
	 * @return
	 */
	public List<String[]> obtenerIncidenciasNotificaciones(String tabla, String campus, String edificio, String piso,
			String aula, String fecha, String estado) {

		List<String[]> Notificaciones = new ArrayList<>();

		StringBuilder sql = new StringBuilder(
				"SELECT ID_INCIDENCIA,DESCRIPCION, FECHA, ME_GUSTA, ESTADO FROM INCIDENCIAS WHERE ID_INCIDENCIA IN (SELECT INCIDENCIAS_ID_INCIDENCIA FROM "
						+ tabla + " WHERE USUARIO_CORREO = ?)");

		if (!campus.equals("Todos"))
			sql.append(" AND CAMPUS = ?");
		if (!edificio.equals("Todos"))
			sql.append(" AND EDIFICIO = ?");
		if (!piso.equals("Todos"))
			sql.append(" AND PISO = ?");
		if (!aula.equals("Todos"))
			sql.append(" AND AULA = ?");
		if (!fecha.equals("Todos"))
			sql.append(" AND FECHA = ?");
		if (!estado.equals("Todos"))
			sql.append(" AND ESTADO = ?");

		try (var stmt = conexion.prepareStatement(sql.toString())) {

			int paramIndex = 1;
			stmt.setString(paramIndex++, usrActual);

			if (!campus.equals("Todos"))
				stmt.setString(paramIndex++, campus);
			if (!edificio.equals("Todos"))
				stmt.setString(paramIndex++, edificio);
			if (!piso.equals("Todos"))
				stmt.setString(paramIndex++, piso);
			if (!aula.equals("Todos"))
				stmt.setString(paramIndex++, aula);
			if (!fecha.equals("Todos"))
				stmt.setString(paramIndex++, fecha);
			if (!estado.equals("Todos"))
				stmt.setString(paramIndex++, estado);

			try (var rs = stmt.executeQuery()) {
				while (rs.next()) {
					String[] fila = new String[5];
					fila[0] = rs.getString("ID_INCIDENCIA");
					fila[1] = rs.getString("DESCRIPCION");
					fila[2] = rs.getString("FECHA");
					fila[3] = rs.getString("ME_GUSTA");
					fila[4] = rs.getString("ESTADO");
					Notificaciones.add(fila);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return Notificaciones;
	}

	/**
	 * Metodo para recibir la información de la tabla ayuda de la base de datos
	 * 
	 * @return
	 */
	public List<String[]> obtenerAyuda() {
		List<String[]> ObtenerAyuda = new ArrayList<>();
		String sql = "SELECT pregunta, respuesta FROM ayuda";

		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				String[] fila = new String[2];
				fila[0] = rs.getString("pregunta");
				fila[1] = rs.getString("respuesta");
				ObtenerAyuda.add(fila);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ObtenerAyuda;
	}

	/**
	 * Este metodo sirve para obtener la informacion de los campus que hay en la
	 * tabla incidencias
	 * 
	 * @return
	 */
	public String[] getPreguntasSeguridad(String usr) {
		String[] preguntas = new String[2];
		String sql = "SELECT TEXTO_SEGURIDAD FROM PREGUNTAS_SEGURIDAD WHERE ID_PREGUNTA IN (SELECT PREGUNTAS_SEGURIDAD_ID_PREGUNTA FROM RELLENAR WHERE USUARIO_CORREO = ?)";

		try (var stmt = conexion.prepareStatement(sql)) {

			stmt.setString(1, usr);
			try (var rs = stmt.executeQuery()) {
				int i = 0;
				while (rs.next() && i < 2) {
					preguntas[i++] = rs.getString("TEXTO_SEGURIDAD");
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return preguntas;
	}

	/**
	 * metodo para recoger las respuestas de un unico usuario
	 * 
	 * @param usr
	 * @return
	 */
	public String[] getRespuestas(String usr) {
		String[] respuestas = new String[2];
		String sql = "SELECT RESPUESTA FROM RELLENAR WHERE USUARIO_CORREO = ?";

		try (var stmt = conexion.prepareStatement(sql)) {

			stmt.setString(1, usr);
			try (var rs = stmt.executeQuery()) {
				int i = 0;
				while (rs.next() && i < 2) {
					respuestas[i++] = rs.getString("RESPUESTA");
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return respuestas;
	}

	/**
	 * metodo para cambiar la contraseña de un usuario
	 * 
	 * @param pwd
	 */
	public void setNewPwd(String pwd) {
		String sql = "UPDATE USERS SET PWD = ? WHERE USR = ?";
		String pwdHash = hashearPwd(pwd);
		try (var ps = conexion.prepareStatement(sql)) {
			ps.setString(1, pwdHash);
			ps.setString(2, usrActual);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * metodo para recibir todos los datos de una incidencia atraves de un id
	 * 
	 * @param id
	 * @return
	 */
	public String[] obtenerIncidenciaPorID(int id) {
		String[] incidencia = null;
		String sql = "SELECT id_incidencia,descripcion, estado, campus, edificio,piso,aula,usr,foto  FROM incidencias WHERE id_incidencia = ?";

		try (var stmt = conexion.prepareStatement(sql)) {
			stmt.setInt(1, id); // Inserta el ID en el placeholder "?"

			try (var rs = stmt.executeQuery()) {
				if (rs.next()) {
					incidencia = new String[9];
					incidencia[0] = rs.getString("descripcion");
					incidencia[1] = rs.getString("estado");
					incidencia[2] = rs.getString("campus");
					incidencia[3] = rs.getString("edificio");
					incidencia[4] = rs.getString("piso");
					incidencia[5] = rs.getString("aula");
					incidencia[6] = rs.getString("id_incidencia");
					incidencia[7] = rs.getString("usr");
					byte[] imageData = rs.getBytes("foto");
					if (imageData != null) {
						incidencia[8] = Base64.getEncoder().encodeToString(imageData);
					} else {
						incidencia[8] = null;
					}

				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return incidencia;
	}

	/**
	 * metodo para borrar una incidencia atraves de su id
	 * 
	 * @param idIncidencia
	 * @return
	 */
	public boolean eliminarIncidencia(int idIncidencia) {
		String sql = "DELETE FROM incidencias WHERE id_incidencia = ?";

		try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
			stmt.setInt(1, idIncidencia); // Asigna el ID de la incidencia al placeholder

			int filasAfectadas = stmt.executeUpdate(); // Ejecuta la consulta DELETE

			// Si filasAfectadas es 1, significa que se eliminó una fila
			return filasAfectadas > 0; // Devuelve true si se eliminó al menos una fila

		} catch (SQLException e) {
			System.err.println("Error al eliminar la incidencia con ID: " + idIncidencia);
			e.printStackTrace(); // Imprime la traza del error para depuración
			return false; // Devuelve false en caso de error
		}
	}

	/**
	 * metodo que actualizar una incidencia y todos sus datos atraves de el id de la
	 * incidencia
	 * 
	 * @param idIncidencia
	 * @param nuevaDescripcion
	 * @param nuevoEstado
	 * @param nuevoCampus
	 * @param nuevoEdificio
	 * @param nuevoPiso
	 * @param nuevoAula
	 * @return
	 */
	public boolean modificarIncidencia(int idIncidencia, String nuevaDescripcion, String nuevoEstado,
			String nuevoCampus, String nuevoEdificio, String nuevoPiso, String nuevoAula) {
		String sql = "UPDATE INCIDENCIAS SET DESCRIPCION = ?,  estado = ?,  campus = ?,  edificio = ?,  piso = ?,  aula = ? WHERE ID_INCIDENCIA = ?";
		try (var ps = conexion.prepareStatement(sql)) {
			ps.setString(1, nuevaDescripcion);
			ps.setString(2, nuevoEstado);
			ps.setString(3, nuevoCampus);
			ps.setString(4, nuevoEdificio);
			ps.setString(5, nuevoPiso);
			ps.setString(6, nuevoAula);
			ps.setInt(7, idIncidencia);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * metdo para recoger los campus existentes en las incidencias
	 * 
	 * @return
	 */
	public String[] obtenerCampus() {
		List<String> listaCampus = new ArrayList<>();

		String sql = "SELECT DISTINCT campus FROM incidencias";

		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				listaCampus.add(rs.getString("campus"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return listaCampus.toArray(new String[0]);
	}

	/**
	 * Este metodo sirve para obtener la informacion de los edificios que hay en la
	 * tabla incidencias
	 * 
	 * @return
	 */
	public String[] obtenerEdificio() {
		List<String> listaEdificio = new ArrayList<>();

		String sql = "SELECT DISTINCT edificio FROM incidencias";

		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				listaEdificio.add(rs.getString("Edificio"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return listaEdificio.toArray(new String[0]);
	}

	/**
	 * Este metodo sirve para obtener la informacion de los pisos que hay en la
	 * tabla incidencias
	 * 
	 * @return
	 */
	public String[] obtenerPiso() {
		List<String> listaPiso = new ArrayList<>();

		String sql = "SELECT DISTINCT piso FROM incidencias";

		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				listaPiso.add(rs.getString("Piso"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return listaPiso.toArray(new String[0]);
	}

	/**
	 * Este metodo sirve para obtener la informacion de las aulas que hay en la
	 * tabla incidencias
	 * 
	 * @return
	 */
	public String[] obtenerAula() {
		List<String> listaAula = new ArrayList<>();

		String sql = "SELECT DISTINCT aula FROM incidencias";

		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				listaAula.add(rs.getString("Aula"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return listaAula.toArray(new String[0]);
	}

	/**
	 * Este metodo sirve para obtener la informacion de las fechas que hay en la
	 * tabla incidencias
	 * 
	 * @return
	 */
	public String[] obtenerFecha() {
		List<String> listaFecha = new ArrayList<>();

		String sql = "SELECT DISTINCT fecha FROM incidencias";

		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				listaFecha.add(rs.getString("Fecha"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return listaFecha.toArray(new String[0]);
	}

	/**
	 * Este metodo sirve para obtener la informacion de los estados que hay en la
	 * tabla incidencias
	 * 
	 * @return
	 */
	public String[] obtenerEstado() {
		List<String> listaEstado = new ArrayList<>();

		String sql = "SELECT DISTINCT estado FROM incidencias";

		try (var stmt = conexion.prepareStatement(sql); var rs = stmt.executeQuery()) {

			while (rs.next()) {
				listaEstado.add(rs.getString("Estado"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return listaEstado.toArray(new String[0]);
	}

	/**
	 * Este metodo sirve para una vez el usuario elegido los filtros de las
	 * incidencias pueda aplicarlos y obtener solo las incidencias filtradas
	 * 
	 * @param campus
	 * @param edificio
	 * @param piso
	 * @param aula
	 * @param fecha
	 * @param estado
	 * @return
	 */
	public String[][] obtenerIncidenciasFiltradas(String campus, String edificio, String piso, String aula,
			String fecha, String estado) {
		List<String[]> resultados = new ArrayList<>();

		StringBuilder sql = new StringBuilder(
				"SELECT id_incidencia, descripcion, fecha, me_gusta, estado FROM incidencias WHERE 1=1");

		List<String> params = new ArrayList<>();

		if (!"Campus".equals(campus)) {
			sql.append(" AND campus = ?");
			params.add(campus);
		}
		if (!"Edificio".equals(edificio)) {
			sql.append(" AND edificio = ?");
			params.add(edificio);
		}
		if (!"Piso".equals(piso)) {
			sql.append(" AND piso = ?");
			params.add(piso);
		}
		if (!"Aula".equals(aula)) {
			sql.append(" AND aula = ?");
			params.add(aula);
		}
		if (!"Fecha".equals(fecha)) {
			sql.append(" AND fecha = ?");
			params.add(fecha);
		}
		if (!"Estado".equals(estado)) {
			sql.append(" AND estado = ?");
			params.add(estado);
		}

		try (PreparedStatement stmt = conexion.prepareStatement(sql.toString())) {
			for (int i = 0; i < params.size(); i++) {
				stmt.setString(i + 1, params.get(i));
			}

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				resultados.add(new String[] { String.valueOf(rs.getInt("id_incidencia")), rs.getString("descripcion"),
						rs.getString("fecha"), String.valueOf(rs.getInt("me_gusta")), rs.getString("estado") });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return resultados.toArray(new String[0][0]);
	}

	/**
	 * Metodo que sirve para hacer el filtro de misIncidencias
	 * 
	 * @param campus
	 * @param edificio
	 * @param piso
	 * @param aula
	 * @param fecha
	 * @param estado
	 * @return
	 */
	public String[][] misIncidenciasFiltradas(String campus, String edificio, String piso, String aula, String fecha,
			String estado) {
		List<String[]> resultados = new ArrayList<>();

		try {
			String sql = "SELECT id_incidencia, descripcion, fecha, me_gusta, estado FROM incidencias WHERE USR = ?";

			if (!campus.equals("Campus"))
				sql += " AND campus = ?";
			if (!edificio.equals("Edificio"))
				sql += " AND edificio = ?";
			if (!piso.equals("Piso"))
				sql += " AND piso = ?";
			if (!aula.equals("Aula"))
				sql += " AND aula = ?";
			if (!fecha.equals("Fecha"))
				sql += " AND fecha = ?";
			if (!estado.equals("Estado"))
				sql += " AND estado = ?";

			PreparedStatement ps = conexion.prepareStatement(sql);
			int paramIndex = 1;
			ps.setString(paramIndex++, usrActual); // Filtro por usuario

			if (!campus.equals("Campus"))
				ps.setString(paramIndex++, campus);
			if (!edificio.equals("Edificio"))
				ps.setString(paramIndex++, edificio);
			if (!piso.equals("Piso"))
				ps.setString(paramIndex++, piso);
			if (!aula.equals("Aula"))
				ps.setString(paramIndex++, aula);
			if (!fecha.equals("Fecha"))
				ps.setString(paramIndex++, fecha);
			if (!estado.equals("Estado"))
				ps.setString(paramIndex++, estado);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				resultados.add(new String[] { String.valueOf(rs.getInt("id_incidencia")), rs.getString("descripcion"),
						rs.getString("fecha"), rs.getString("me_gusta"), rs.getString("estado") });
			}

			rs.close();
			ps.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return resultados.toArray(new String[0][]);
	}

	/**
	 * metodo usado para recibir los datos de las incidencias con los filtros
	 * activos
	 * 
	 * @param campus
	 * @param edificio
	 * @param piso
	 * @param aula
	 * @param fecha
	 * @param estado
	 * @param tabla
	 * @return
	 */
	public String[][] incidenciasNotificadasFiltradas(String campus, String edificio, String piso, String aula,
			String fecha, String estado, String tabla) {

		List<String[]> resultados = new ArrayList<>();

		try {
			// Determinar tabla base según comboFavoritos
			String tablaBase = tabla.equalsIgnoreCase("favoritos") ? "favoritos" : "notificar";

			String sql = "SELECT i.id_incidencia,i.descripcion, i.fecha, i.me_gusta, i.estado " + "FROM " + tablaBase
					+ " n " + "JOIN incidencias i ON n.incidencias_id_incidencia = i.id_incidencia "
					+ "WHERE n.usuario_correo = ?";

			if (!campus.equals("Campus"))
				sql += " AND i.campus = ?";
			if (!edificio.equals("Edificio"))
				sql += " AND i.edificio = ?";
			if (!piso.equals("Piso"))
				sql += " AND i.piso = ?";
			if (!aula.equals("Aula"))
				sql += " AND i.aula = ?";
			if (!fecha.equals("Fecha"))
				sql += " AND i.fecha = ?";
			if (!estado.equals("Estado"))
				sql += " AND i.estado = ?";

			PreparedStatement ps = conexion.prepareStatement(sql);
			int paramIndex = 1;

			ps.setString(paramIndex++, usrActual); // correo del usuario

			if (!campus.equals("Campus"))
				ps.setString(paramIndex++, campus);
			if (!edificio.equals("Edificio"))
				ps.setString(paramIndex++, edificio);
			if (!piso.equals("Piso"))
				ps.setString(paramIndex++, piso);
			if (!aula.equals("Aula"))
				ps.setString(paramIndex++, aula);
			if (!fecha.equals("Fecha"))
				ps.setString(paramIndex++, fecha);
			if (!estado.equals("Estado"))
				ps.setString(paramIndex++, estado);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				resultados.add(new String[] { String.valueOf(rs.getInt("id_incidencia")), rs.getString("descripcion"),
						rs.getString("fecha"), rs.getString("me_gusta"), rs.getString("estado") });
			}

			rs.close();
			ps.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return resultados.toArray(new String[0][]);
	}

	/**
	 * metodo que crea la incidencia con todos los datos por parametros
	 * 
	 * @param campus
	 * @param edificio
	 * @param piso
	 * @param aula
	 * @param descripcion
	 * @param imagenFile
	 * @return
	 */
	public boolean crearIncidencia(String campus, String edificio, String piso, String aula, String descripcion,
			File imagenFile) {
		// Verificar si se ha seleccionado una imagen
		if (imagenFile == null) {
			System.err.println("ERROR: No se ha seleccionado una imagen.");
			return false;
		}

		String sql = "INSERT INTO incidencias (nombre, estado, edificio, piso, aula, descripcion, fecha, campus, ranking, USR, usuario_correo, me_gusta, foto) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (PreparedStatement ps = conexion.prepareStatement(sql);
				FileInputStream fis = new FileInputStream(imagenFile)) {

			String nombre = "incidencia";
			String estado = "pendiente";
			int ranking = 0;
			int me_gusta = 0;
			String usr = usrActual;
			Date fechaHoy = Date.valueOf(LocalDate.now());

			ps.setString(1, nombre);
			ps.setString(2, estado);
			ps.setString(3, edificio);
			ps.setString(4, piso);
			ps.setString(5, aula);
			ps.setString(6, descripcion);
			ps.setDate(7, fechaHoy);
			ps.setString(8, campus);
			ps.setInt(9, ranking);
			ps.setString(10, usr);
			ps.setString(11, usr);
			ps.setInt(12, me_gusta);
			ps.setBinaryStream(13, fis, (int) imagenFile.length());

			int filasInsertadas = ps.executeUpdate();
			return filasInsertadas > 0;

		} catch (SQLException | IOException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Este método sirve para obtener la imagen del usuario, y sino tiene ponerle
	 * una predeterminada
	 * 
	 * @return
	 */
	public ImageIcon imagenPerfil() {

		String sql = "SELECT imagen_opcio FROM USERS WHERE USR = ?";

		try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
			stmt.setString(1, usrActual);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					byte[] bytes = rs.getBytes("imagen_opcio");
					if (bytes != null) {
						// Leer imagen desde los bytes
						BufferedImage img = ImageIO.read(new ByteArrayInputStream(bytes));
						if (img != null) {
							// Escalarla al tamaño deseado del botón
							int width = 69;
							int height = 60;
							Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
							return new ImageIcon(scaledImg);
						}
					}
				}
			}
		} catch (SQLException | IOException e) {
			e.printStackTrace();
		}

		// Imagen por defecto (también la puedes escalar si hace falta)
		return new ImageIcon(getClass().getResource("/img/imgPerfilUsuGrande.png"));
	}

	/**
	 * Obtiene los datos del perfil del usuario actual: USR, campus y PWD
	 * (hasheado).
	 * 
	 * @return Un array con [USR, CAMPUS, PWD] o null si falla.
	 */
	public String[] obtenerDatosPerfil() {
		String sql = "SELECT USR, CAMPUS FROM USERS WHERE USR = ?";
		try (var stmt = conexion.prepareStatement(sql)) {
			stmt.setString(1, usrActual);
			try (var rs = stmt.executeQuery()) {
				if (rs.next()) {
					String[] datos = new String[2];
					datos[0] = rs.getString("USR");
					datos[1] = rs.getString("CAMPUS");
					if (datos[1] == null)
						datos[1] = "Escriba aquí su campus.";
					return datos;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * Actualiza los datos del perfil del usuario actual.
	 * 
	 * @param nuevoUsr    Nuevo nombre de usuario.
	 * @param nuevoPwd    Nueva contraseña sin hashear.
	 * @param nuevoCampus Nuevo campus.
	 * @return true si la actualización fue exitosa.
	 */
	public boolean actualizarDatosPerfil(String nuevoUsr, String nuevoPwd, String nuevoCampus) {
		String sql = "UPDATE USERS SET USR = ?, PWD = ?, CAMPUS = ? WHERE USR = ?";
		String pwdHash = hashearPwd(nuevoPwd);
		if (obtenerUsuario(nuevoUsr)) {
			JOptionPane.showMessageDialog(null, "Correo electrónico repetido, introduzca un correo distinto.");
			return false;
		}
		if (nuevoCampus.equals("Escriba aquí su campus."))
			nuevoCampus = null;
		if (nuevoPwd.equals("Contraseña - Posibilidad de ser editada")) {
			sql = "UPDATE USERS SET USR = ?, CAMPUS = ? WHERE USR = ?";
			try (var stmt = conexion.prepareStatement(sql)) {
				stmt.setString(1, nuevoUsr);
				stmt.setString(2, nuevoCampus);
				stmt.setString(3, usrActual);

				int filasActualizadas = stmt.executeUpdate();
				if (filasActualizadas > 0) {
					usrActual = nuevoUsr; // actualizamos el usuario actual
					return true;
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return false;
		} else {

			try (var stmt = conexion.prepareStatement(sql)) {
				stmt.setString(1, nuevoUsr);
				stmt.setString(2, pwdHash);
				stmt.setString(3, nuevoCampus);
				stmt.setString(4, usrActual);

				int filasActualizadas = stmt.executeUpdate();
				if (filasActualizadas > 0) {
					usrActual = nuevoUsr; // actualizamos el campo interno
					JOptionPane.showMessageDialog(null, "Perfil actualizado correctamente.");
					return true;
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return false;
		}
	}

	/**
	 * metodo para actualizar las preguntas y las respuestas de la tabla rellenar,
	 * borrando la antigua y creando una nueva para evitar conflictos con las PK y
	 * FK
	 * 
	 * @param idPreguntaAntigua
	 * @param idPreguntaNueva
	 * @param nuevaRespuesta
	 * @return
	 */
	public boolean setPreguntaYRespuesta(int idPreguntaAntigua, int idPreguntaNueva, String nuevaRespuesta) {
		String deleteSql = "DELETE FROM RELLENAR WHERE USUARIO_CORREO = ? AND PREGUNTAS_SEGURIDAD_ID_PREGUNTA = ?";
		String insertSql = "INSERT INTO RELLENAR (USUARIO_CORREO, PREGUNTAS_SEGURIDAD_ID_PREGUNTA, RESPUESTA) VALUES (?, ?, ?)";

		try (var deleteStmt = conexion.prepareStatement(deleteSql);
				var insertStmt = conexion.prepareStatement(insertSql)) {
			// Eliminar la pregunta anterior
			deleteStmt.setString(1, usrActual);
			deleteStmt.setInt(2, idPreguntaAntigua);
			deleteStmt.executeUpdate();

			// Insertar la nueva pregunta y respuesta
			insertStmt.setString(1, usrActual);
			insertStmt.setInt(2, idPreguntaNueva);
			insertStmt.setString(3, nuevaRespuesta);
			insertStmt.executeUpdate();

			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * metodo que se ejecuta solo cuando queremos cambiar las respuesta y no la
	 * pregunta y la respuesta
	 * 
	 * @param pregunta
	 * @param respuesta
	 * @return
	 */
	public boolean setRespuestas(int pregunta, String respuesta) {

		String sql = "UPDATE RELLENAR SET RESPUESTA = ? WHERE USUARIO_CORREO = ? AND PREGUNTAS_SEGURIDAD_ID_PREGUNTA = ?";

		try (var stmt = conexion.prepareStatement(sql)) {
			stmt.setString(1, respuesta);
			stmt.setString(2, usrActual);
			stmt.setInt(3, pregunta);
			stmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * metodo que devuelve el id de la pregunta atraves de su textos
	 * 
	 * @param texto
	 * @return
	 */
	public int getIdPreguntaPorTexto(String texto) {
		String sql = "SELECT ID_PREGUNTA FROM PREGUNTAS_SEGURIDAD WHERE TEXTO_SEGURIDAD = ?";
		try (var stmt = conexion.prepareStatement(sql)) {
			stmt.setString(1, texto);
			try (var rs = stmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("ID_PREGUNTA");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return -1; // no encontrado
	}

	/**
	 * metodo que devuelve todas las preguntas guardadas en la DB
	 * 
	 * @return
	 */
	public String[] getPreguntasAll() {
		String[] preguntas = new String[5];
		String sql = "SELECT texto_seguridad FROM preguntas_seguridad";

		try (var stmt = conexion.prepareStatement(sql)) {

			try (var rs = stmt.executeQuery()) {
				int i = 0;
				while (rs.next() && i < 5) {
					preguntas[i++] = rs.getString("texto_seguridad");
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return preguntas;
	}

	/**
	 * metodo que se usa al recoger la foto de perfil de un usuario para enseñarla
	 * en el perfil
	 * 
	 * @param imagen
	 * @param correo
	 * @return
	 */
	public boolean actualizarFotoPerfil(File imagen, String correo) {
		String sql = "UPDATE USERS SET imagen_opcio = ? WHERE USR = ?";
		try (FileInputStream fis = new FileInputStream(imagen);
				PreparedStatement stmt = conexion.prepareStatement(sql)) {

			stmt.setBinaryStream(1, fis, (int) imagen.length());
			stmt.setString(2, correo);
			stmt.executeUpdate();
			return true;
		} catch (IOException | SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * metodo que recoge la foto de perfil para incluirla en el boton de perfil de
	 * cada ventana
	 * 
	 * @param correo
	 * @return
	 */
	public ImageIcon getFotoPerfil(String correo) {
		String sql = "SELECT imagen_opcio FROM USERS WHERE USR = ?";
		try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
			stmt.setString(1, correo);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					byte[] bytes = rs.getBytes("imagen_opcio");
					if (bytes != null) {
						// Leer imagen desde los bytes
						BufferedImage img = ImageIO.read(new ByteArrayInputStream(bytes));
						if (img != null) {
							// Escalarla al tamaño deseado del botón
							int width = 69;
							int height = 60;
							Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
							return new ImageIcon(scaledImg);
						}
					}
				}
			}
		} catch (SQLException | IOException e) {
			e.printStackTrace();
		}

		// Imagen por defecto (también la puedes escalar si hace falta)
		return new ImageIcon(getClass().getResource("/img/imgPerfilUsuGrande.png"));
	}

	/**
	 * metodo para borrar el usuario activo o actual al cerrar sesion
	 */
	public void cerrarSesion() {
		this.usrActual = null;
	}

	/**
	 * Recoge el usuario de una unica incidencia atraves del id de la incidencia
	 * 
	 * @param idIncidencia
	 * @return
	 */
	public String getUsuarioDeIncidencia(int idIncidencia) {
		String usuarioCreador = null;
		// Asegúrate de que 'NOMBRE_USUARIO' es la columna correcta en tu tabla
		// INCIDENCIAS
		String sql = "SELECT USR FROM INCIDENCIAS WHERE ID_INCIDENCIA = ?";
		try (PreparedStatement ps = conexion.prepareStatement(sql)) {
			ps.setInt(1, idIncidencia);
			try (var rs = ps.executeQuery()) {
				if (rs.next()) {
					usuarioCreador = rs.getString("USR");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			// Considera lanzar una excepción o devolver un mensaje de error más específico
		}
		return usuarioCreador;
	}

	/**
	 * metodo que suma likes a las incidencias
	 * 
	 * @param idIncidencia
	 * @return
	 */
	public boolean sumarLikeAIncidencia(int idIncidencia) {
		String sql = "UPDATE incidencias SET me_gusta = me_gusta + 1 WHERE id_incidencia = ?";

		try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
			stmt.setInt(1, idIncidencia);
			int filasAfectadas = stmt.executeUpdate();
			return filasAfectadas > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * metodo para sumar 1 al ranking
	 * 
	 * @param idIncidencia
	 * @return
	 */
	public boolean sumarRankingIncidencia(int idIncidencia) {
		String sql = "UPDATE incidencias SET ranking = ranking + 1 WHERE id_incidencia = ?";

		try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
			stmt.setInt(1, idIncidencia);
			int filasAfectadas = stmt.executeUpdate();
			return filasAfectadas > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * metodo para marcar en favoritos una incidencia y que se guarde con el usuario
	 * 
	 * @param usrActual2
	 * @param idIncidencia
	 * @return
	 */
	public boolean marcarFavorito(String usrActual2, int idIncidencia) {
		String insertSql = "INSERT INTO favoritos (usuario_correo, incidencias_id_incidencia) VALUES (?, ?)";
		String deleteSql = "DELETE FROM favoritos WHERE usuario_correo = ? AND incidencias_id_incidencia = ?";

		try (PreparedStatement insertStmt = conexion.prepareStatement(insertSql)) {
			insertStmt.setString(1, usrActual2);
			insertStmt.setInt(2, idIncidencia);
			insertStmt.executeUpdate();
			JOptionPane.showMessageDialog(null, "¡Se ha añadido a favoritos correctamente!", "Favorito",
					JOptionPane.INFORMATION_MESSAGE);
			return true;
		} catch (SQLException e) {
			// Código 1062 = entrada duplicada
			if (e.getErrorCode() == 1062) {
				// Mostrar confirmación al usuario
				int respuesta = JOptionPane.showConfirmDialog(null,
						"Esta incidencia ya está en favoritos. ¿Deseas quitarla?", "Confirmar eliminación",
						JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

				if (respuesta == JOptionPane.YES_OPTION) {
					try (PreparedStatement deleteStmt = conexion.prepareStatement(deleteSql)) {
						deleteStmt.setString(1, usrActual2);
						deleteStmt.setInt(2, idIncidencia);
						deleteStmt.executeUpdate();
						return true;
					} catch (SQLException ex) {
						ex.printStackTrace(); // Error al intentar eliminar
					}
				}
			} else {
				e.printStackTrace(); // Otros errores SQL
			}
			return false;
		}
	}

	/**
	 * metodo para añadir a notidicar la incidencia seleccionada
	 * 
	 * @param usrActual2
	 * @param idIncidencia
	 * @return
	 */
	public boolean notificarIncidencia(String usrActual2, int idIncidencia) {
		String insertSql = "INSERT INTO notificar (usuario_correo, incidencias_id_incidencia) VALUES (?, ?)";
		String deleteSql = "DELETE FROM notificar WHERE usuario_correo = ? AND incidencias_id_incidencia = ?";

		try (PreparedStatement insertStmt = conexion.prepareStatement(insertSql)) {
			insertStmt.setString(1, usrActual2);
			insertStmt.setInt(2, idIncidencia);
			insertStmt.executeUpdate();

			JOptionPane.showMessageDialog(null, "¡Incidencia notificada correctamente!", "Notificado",
					JOptionPane.INFORMATION_MESSAGE);
			return true;

		} catch (SQLException e) {
			if (e.getErrorCode() == 1062) {
				int respuesta = JOptionPane.showConfirmDialog(null,
						"Ya notificaste esta incidencia. ¿Deseas quitar la notificación?",
						"Confirmar eliminación de notificación", JOptionPane.YES_NO_OPTION,
						JOptionPane.QUESTION_MESSAGE);

				if (respuesta == JOptionPane.YES_OPTION) {
					try (PreparedStatement deleteStmt = conexion.prepareStatement(deleteSql)) {
						deleteStmt.setString(1, usrActual2);
						deleteStmt.setInt(2, idIncidencia);
						deleteStmt.executeUpdate();

						JOptionPane.showMessageDialog(null,
								"La incidencia se ha eliminado de tu lista de notificaciones correctamente.",
								"Notificación eliminada", JOptionPane.INFORMATION_MESSAGE);
						return true;
					} catch (SQLException ex) {
						ex.printStackTrace();
					}
				}
			} else {
				e.printStackTrace();
			}

			return false;
		}
	}

	/**
	 * metodo que comprueba si el usuario introducido por parametros existe o no
	 * 
	 * @param usr
	 * @return
	 */
	public boolean obtenerUsuario(String usr) {
		boolean existe = false;
		if (!usr.equalsIgnoreCase(usrActual)) {
			String sql = "SELECT USR FROM USERS WHERE USR = ?";

			try (var stmt = conexion.prepareStatement(sql)) {
				stmt.setString(1, usr);
				try (var rs = stmt.executeQuery()) {
					if (rs.next()) {
						existe = true; // Si hay al menos una fila, el usuario existe
					}
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
		return existe;
	}

	/**
	 * metodo que da la informacion de la tabla del administrador con capacidad de
	 * añadir los filtros
	 * 
	 * @param campus
	 * @param edificio
	 * @param piso
	 * @param aula
	 * @param fecha
	 * @param estado
	 * @return
	 */
	public String[][] obtenerIncidenciasFiltradasAdmin(String campus, String edificio, String piso, String aula,
			String fecha, String estado) {
		List<String[]> resultados = new ArrayList<>();

		StringBuilder sql = new StringBuilder(
				"SELECT id_incidencia, USR, descripcion, fecha, me_gusta, estado FROM incidencias WHERE 1=1");

		List<String> params = new ArrayList<>();

		if (!"Campus".equals(campus)) {
			sql.append(" AND campus = ?");
			params.add(campus);
		}
		if (!"Edificio".equals(edificio)) {
			sql.append(" AND edificio = ?");
			params.add(edificio);
		}
		if (!"Piso".equals(piso)) {
			sql.append(" AND piso = ?");
			params.add(piso);
		}
		if (!"Aula".equals(aula)) {
			sql.append(" AND aula = ?");
			params.add(aula);
		}
		if (!"Fecha".equals(fecha)) {
			sql.append(" AND fecha = ?");
			params.add(fecha);
		}
		if (!"Estado".equals(estado)) {
			sql.append(" AND estado = ?");
			params.add(estado);
		}

		try (PreparedStatement stmt = conexion.prepareStatement(sql.toString())) {
			for (int i = 0; i < params.size(); i++) {
				stmt.setString(i + 1, params.get(i));
			}

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {

				resultados.add(new String[] { String.valueOf(rs.getInt("id_incidencia")), rs.getString("USR"),
						rs.getString("descripcion"), rs.getString("fecha"), String.valueOf(rs.getInt("me_gusta")),
						rs.getString("estado") });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return resultados.toArray(new String[0][0]);
	}

}
