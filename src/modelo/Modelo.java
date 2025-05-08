//Author: Víctor Fernández
package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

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

	public boolean comprobarLogin(String USR, String PWD, String ROL) {

		/*if (this.usr.equals(USR) && this.pwdd.equals(PWD)) {
			resultado = "Correcto";
			fallos = 0;
			((_03_InicioSesion) misVistas[3]).actualizar(ROL);
		} else {
			fallos++;
			if (fallos == 3) {
				resultado = "Cerrar";
				System.exit(0);
			} else {
				resultado = "Incorrecto";
			}
		}*/

		String sql = "SELECT * FROM USERS WHERE USR = ? AND PWD = ?";
		try (var stmt = conexion.prepareStatement(sql)) {
			stmt.setString(1, USR);
			stmt.setString(2, PWD);
			var rs = stmt.executeQuery();
			return rs.next(); // true si existe un usuario con esas credenciales
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean registrarUsuario(String USR, String PWD, String ROL) {
		// Insertamos nuevo usuario, incluye el rol
		String insertSql = "INSERT INTO USERS (USR, PWD, ROL, nickname) VALUES (?, ?, ?, ?)";
		try (var insertStmt = conexion.prepareStatement(insertSql)) {
			insertStmt.setString(1, USR);
			insertStmt.setString(2, PWD);
			insertStmt.setString(3, ROL);
			insertStmt.setString(4, USR);
			insertStmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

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

	public String getResultado() {
		return this.resultado;
	}

}
