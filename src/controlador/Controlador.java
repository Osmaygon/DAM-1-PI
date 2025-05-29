//Author: Óscar Mayoral
package controlador;

import java.io.File;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

import modelo.Modelo;
import vista.Vista;
import vista._02_Registro;
import vista._03_InicioSesion;
import vista._06_PPSesionUsuario;
import vista._07_MisIncidencias;
import vista._09_Notificaciones;
import vista._10_PerfilUsuario;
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
		String rol = miModelo.comprobarLogin(usr, pwd);
		miVista.actualizar(rol);
		if (!rol.isEmpty()) {
			((_06_PPSesionUsuario) misVistas[6]).cargarIncidenciasDesdeBD();
			((_07_MisIncidencias) misVistas[7]).cargarIncidenciasDesdeBD();
			((_09_Notificaciones) misVistas[9]).cargarIncidenciasDesdeBD();
			((_12_PPSesionAdmin) misVistas[12]).cargarIncidenciasDesdeBD();
			((_14_PanelModificacion) misVistas[14]).cargarUsuariosDesdeBD();
			((_10_PerfilUsuario) misVistas[10]).cargarDatosUsuario();
			cargarPerfil(); // Cambiar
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
		List<String[]> resultados = miModelo.obtenerIncidenciasNotificaciones(tipoTabla);
		((_09_Notificaciones) misVistas[9]).actualizarIncidenciasNotificar(resultados);
	}

	public String[] getPreguntasSeguridad(String usr) {
		String[] preguntas = new String[2];
		preguntas = miModelo.getPreguntasSeguridad(usr);
		return preguntas;
	}

	public boolean comprobarUsr(String usr) {
		return miModelo.comprobarUsr(usr);
	}

	public boolean comprobarRespuestas(String correo, String respuesta1, String respuesta2) {
		String[] respuestas = new String[2];
		respuestas = miModelo.getRespuestas(correo);
		if (respuestas[0].equalsIgnoreCase(respuesta1) && respuestas[1].equalsIgnoreCase(respuesta2)) {
			miModelo.setUsrActual(correo);
			return true;
		}
		return false;
	}

	public void setNewPwd(String pwd) {
		miModelo.setNewPwd(pwd);
	}

	public String getUsrActual() {
		return miModelo.getUsrActual();
	}

	public void cargarPerfil() {
		((_10_PerfilUsuario) misVistas[10]).cargarPregYResp();
	}

	public String[] getPreguntasAll() {
		String[] preguntas = new String[5];
		preguntas = miModelo.getPreguntasAll();
		return preguntas;
	}

	public void cargarPreguntas() {
		((_02_Registro) misVistas[2]).getPreguntas();
	}

	public int[] getIdPreg() {
		String[] preguntas = new String[2];
		int[] idpreg = new int[2];
		preguntas = getPreguntasSeguridad(getUsrActual());

		idpreg[0] = miModelo.getIdPreguntaPorTexto(preguntas[0]) - 1;
		idpreg[1] = miModelo.getIdPreguntaPorTexto(preguntas[1]) - 1;

		return idpreg;
	}

	public void actualizarFotoPerfil(File archivoImagen, String correo) {
		miModelo.actualizarFotoPerfil(archivoImagen, correo);
	}

	public ImageIcon getFotoPerfilActual() {
		return miModelo.getFotoPerfil(miModelo.getUsrActual());
	}

	public void setRespuesta(int id, String resp) {
		miModelo.setRespuestas(id, resp);
	}

	public void setPregyResp(int idPregAnt, int idPregNew, String newResp) {
		miModelo.setPreguntaYRespuesta(idPregAnt, idPregNew, newResp);
	}
}
