//Author: Víctor Fernández
package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import vista.Vista;

public class Modelo {
	private Vista[] misVistas;
	private String user = "root";
	private String pwd = "";
	private String hostname = "localhost";
	private String port = "";
	private String database = "loginregistro";
	private String url = "jdbc:mysql://" + hostname + ":" + port + "/" + database + "?useSSL=false";
	private Connection conexion;
	
	public Modelo() {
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
			System.out.println("Error general de Conexi�n");
			e.printStackTrace();
		}
	}
	
	public void setVistas(Vista[] misVistas) {
		this.misVistas = misVistas;
	}
	
}

