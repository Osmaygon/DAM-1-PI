//Author: Víctor Fernández
package modelo;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import vista.Vista;
import vista._03_InicioSesion;

public class Modelo {
	private Vista[] misVistas;
	private String user = "root";
	private String pwd = "";
	private String hostname = "localhost";
	private String port = "";
	private String database = "loginregistro";
	private String url = "jdbc:mysql://" + hostname + ":" + port + "/" + database + "?useSSL=false";
	private Connection conexion;

	private String resultado;
	private int fallos;
	private _03_InicioSesion miVista;

	// intento la conexion con la base de datos
	public Modelo() {
		this.fallos = 0;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conexion = DriverManager.getConnection(url, user, pwd);
			System.out.println("-> Conexión con MySQL establecida");
		} catch (ClassNotFoundException e) {
			System.out.println("Driver JDBC No encontrado");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("Error al conectarse a la BD");
			e.printStackTrace();
		} catch (Exception e) {
			System.out.println("Error general de Conexión");
			e.printStackTrace();
		}
	}

	public void setVistas(Vista[] misVistas) {
		this.misVistas = misVistas;
	}

	/**
	 * metodo para comprobar si es posible hacer el login, recoge y compara con la
	 * DB si son existentes y cual es su rol es ese caso si no existe mandara al
	 * metodo actualiar sin enviar nungun rol seleccionado
	 * 
	 * @param USR
	 * @param PWD
	 */
	public void comprobarLogin(String USR, String PWD) {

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

				resultado = "Correcto";
			} else {
				resultado = "Incorrecto";
			}
		} catch (SQLException e) {
			e.printStackTrace();
			resultado = "Error";
		}
		((_03_InicioSesion) misVistas[3]).actualizar(rol);
	}

	/**
	 * metodo que se cejecuta al apretar el boton de registrarse y despues de
	 * haberse comprobado anteriormente si el usuario no existe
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
				return false; // ya existe ese usuario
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
	 * @param texto
	 * @return
	 */
	public static String hashearPwd(String texto) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] hashBytes = md.digest(texto.getBytes());

			StringBuilder sb = new StringBuilder();
			for (byte b : hashBytes) {
				sb.append(String.format("%02x", b)); // convierte a hexadecimal
			}
			return sb.toString();
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException(e);
		}
	}

	public String getResultado() {
		return this.resultado;
	}

	public List<String[]> obtenerIncidenciasSesionUsuario() {
		List<String[]> IncidenciasSinSesion = new ArrayList<>();
		String sql = "SELECT descripcion, fecha, me_gusta, estado FROM incidencias";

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

}
