//Author: Óscar Mayoral
package controlador;

import modelo.Modelo;
import vista.Vista;
import vista._00_Ayuda;
import vista._01_PPSinSesion;
import vista._02_Registro;
import vista._03_InicioSesion;
import vista._04_PreguntasSeguridad;
import vista._05_NuevaContraseña;
import vista._06_PPSesionUsuario;
import vista._07_MisIncidencias;
import vista._08_CrearIncidencia;
import vista._09_Notificaciones;
import vista._10_PerfilUsuario;
import vista._11_IncidenciaIndividual;
import vista._12_PPSesionAdmin;
import vista._13_Estadisticas;
import vista._14_PanelModificacion;
import vista._15_VentanaConfiguracion;

public class Main {

	public static void main(String[] args) {

		Modelo miModelo = new Modelo();
		Controlador miControlador = new Controlador();
		Vista[] misVistas = new Vista[16];

		misVistas[0] = new _00_Ayuda();
		misVistas[1] = new _01_PPSinSesion();
		misVistas[2] = new _02_Registro();
		misVistas[3] = new _03_InicioSesion();
		misVistas[4] = new _04_PreguntasSeguridad();
		misVistas[5] = new _05_NuevaContraseña();
		misVistas[6] = new _06_PPSesionUsuario();
		misVistas[7] = new _07_MisIncidencias();
		misVistas[8] = new _08_CrearIncidencia();
		misVistas[9] = new _09_Notificaciones();
		misVistas[10] = new _10_PerfilUsuario();
		misVistas[11] = new _11_IncidenciaIndividual();
		misVistas[12] = new _12_PPSesionAdmin();
		misVistas[13] = new _13_Estadisticas();
		misVistas[14] = new _14_PanelModificacion();
		misVistas[15] = new _15_VentanaConfiguracion();

		miModelo.setVistas(misVistas);
		miControlador.setVista(misVistas);
		miControlador.setModelo(miModelo);
		miControlador.setVista((_03_InicioSesion) misVistas[3]);
		miModelo.setVistaInicioSesion((_03_InicioSesion) misVistas[3]);
		for (Vista vista : misVistas) {
			vista.setModelo(miModelo);
			vista.setControlador(miControlador);
		}
// parseo mi vista para que no produzca un error
		((_01_PPSinSesion) misVistas[1]).setVisible(true);
//		((_05_NuevaContraseña) misVistas[5]).setVisible(true);
//		((_07_MisIncidencias) misVistas[7]).setVisible(true);
//		((_03_InicioSesion) misVistas[3]).setVisible(true);
//		((_06_PPSesionUsuario) misVistas[6]).setVisible(true);
//		((_12_PPSesionAdmin) misVistas[12]).setVisible(true);
//		((_06_PPSesionUsuario) misVistas[6]).setVisible(true);
//		((_00_Ayuda) misVistas[00]).setVisible(true);
	}
}
