//Author: Óscar Mayoral
package controlador;

import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

import modelo.Modelo;
import vista.Vista;
import vista._03_InicioSesion;
import vista._06_PPSesionUsuario;
import vista._07_MisIncidencias;
import vista._08_CrearIncidencia;
import vista._09_Notificaciones;
import vista._12_PPSesionAdmin;
import vista._14_PanelModificacion;

public class Controlador {

	private Modelo miModelo;
	private _03_InicioSesion miVista;
	private Vista[] misVistas;

	public void setVista(_03_InicioSesion miVista) {
		this.miVista = miVista;
	}

	public void setModelo(Modelo miModelo) {
		this.miModelo = miModelo;
	}

	public void setVista(Vista[] misVistas) {
		this.misVistas = misVistas;
	}

	/**
	 * metodo para cambiar de ventanas, si el parametor adm es -1 actua normal si es
	 * distinto de -1 le preguntara cual es el ROL del usuario actual y comprobara
	 * si es admin si es admin tendra que usar el tercer parametro para viajar a esa
	 * ventana
	 * 
	 * @param desde Es la ventana de donde viene el usuario
	 * @param hasta Es la ventana a la que se dirige un usuario
	 * @param adm   Es la ventana optativa a la que se dirige un administrador
	 */

	public void cambiarVentana(int desde, int hasta, int adm) {
		if (adm == -1) {
			((JFrame) misVistas[desde]).setVisible(false);
			((JFrame) misVistas[hasta]).setVisible(true);
		} else {
			if (miModelo.getRol().equals("A")) {
				((JFrame) misVistas[desde]).setVisible(false);
				((JFrame) misVistas[adm]).setVisible(true);
			} else {
				((JFrame) misVistas[desde]).setVisible(false);
				((JFrame) misVistas[hasta]).setVisible(true);
			}
		}
	}

	/**
	 * Metodo que sirve de intermediario entre la vista y el modelo, recoge los
	 * datos de entrada, pasa los datos al modelo para que los verifique y se los
	 * devuelve a la vista
	 *
	 * @param usr
	 * @param pwd
	 */
	public void login(String usr, String pwd) {
		((_06_PPSesionUsuario) misVistas[6]).cargarIncidenciasDesdeBD();
		((_07_MisIncidencias) misVistas[7]).setUsrActual(usr);
		((_07_MisIncidencias) misVistas[7]).cargarIncidenciasDesdeBD();
		((_09_Notificaciones) misVistas[9]).setUsrActual(usr);
		((_09_Notificaciones) misVistas[9]).cargarIncidenciasDesdeBD();
		((_12_PPSesionAdmin) misVistas[12]).cargarIncidenciasDesdeBD();
		((_14_PanelModificacion) misVistas[14]).cargarUsuariosDesdeBD();
		String rol = miModelo.comprobarLogin(usr, pwd);
		if (rol != null && !rol.isEmpty()) {
			miVista.actualizar(rol);
		}

	}

	/**
	 * Aplica un filtro en la vista de notificaciones dependiendo de la opción
	 * seleccionada por el usuario.
	 *
	 * @param opcionCombo La opción seleccionada en el combo box (por ejemplo,
	 *                    "Favoritos" o "Notificaciones"). Si es "Favoritos", se
	 *                    usan datos de la tabla "FAVORITOS" en otro caso, de
	 *                    "NOTIFICAR".
	 */
	public void aplicarFiltroNotificaciones(String opcionCombo) {

		String tipoTabla = opcionCombo.equals("Favoritos") ? "FAVORITOS" : "NOTIFICAR";
		// List<String[]> resultados =
		// miModelo.obtenerIncidenciasNotificaciones(tipoTabla);
		// ((_09_Notificaciones)
		// misVistas[9]).actualizarIncidenciasNotificar(resultados);
	}

	public String[] obtenerCampus() {
		return miModelo.obtenerCampus();
	}
	
	public String[] obtenerEdificio() {
		return miModelo.obtenerEdificio();
	}
	
	public String[] obtenerPiso() {
		return miModelo.obtenerPiso();
	}
	
	public String[] obtenerAula() {
		return miModelo.obtenerAula();
	}
	
	public String[] obtenerFecha() {
		return miModelo.obtenerFecha();
	}
	
	public String[] obtenerEstado() {
		return miModelo.obtenerEstado();
	}
	public String[][] obtenerIncidenciasFiltradas(String campus, String edificio, String piso, String aula, String fecha,
			String estado){
		return miModelo.obtenerIncidenciasFiltradas(campus, edificio, piso, aula, fecha, estado);
	}
	public String[][] misIncidenciasFiltradas(String campus, String edificio, String piso, String aula, String fecha,
			String estado){
		return miModelo.misIncidenciasFiltradas(campus, edificio, piso, aula, fecha, estado);
	}
	public String[][] incidenciasNotificadasFiltradas(String campus, String edificio, String piso, String aula, String fecha,
			String estado,String tabla){
		return miModelo.incidenciasNotificadasFiltradas(campus, edificio, piso, aula, fecha, estado, tabla);
	}
	public boolean crearIncidencia(String campus, String edificio, String piso, String aula, String descripcion, File imagenFile) {
		return miModelo.crearIncidencia(campus, edificio, piso, aula, descripcion, imagenFile);
	}

	public void getFotoPerfil2() {
		ImageIcon foto = miModelo.imagenPerfil();
		((_06_PPSesionUsuario) misVistas[6]).setFoto(foto);
		((_07_MisIncidencias) misVistas[7]).setFoto(foto);
		((_08_CrearIncidencia) misVistas[8]).setFoto(foto);
		((_09_Notificaciones) misVistas[9]).setFoto(foto);
	}
}
