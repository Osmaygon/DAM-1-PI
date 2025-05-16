//Author: Óscar Mayoral
package controlador;

import java.util.List;

import javax.swing.JFrame;

import modelo.Modelo;
import vista.Vista;
import vista._03_InicioSesion;
import vista._07_MisIncidencias;
import vista._09_Notificaciones;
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
	 * @param desde
	 * @param hasta
	 * @param adm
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

	// Metodo que sirve de intermediario entre la vista y el modelo, recoge los
	// datos de entrada, pasa los datos al modelo para que los verifique y se los
	// devuelve a la vista

	public void login(String usr, String pwd) {
		String rol = miModelo.comprobarLogin(usr, pwd);
		miVista.actualizar(rol);
	}

	public void actualizarMisIncidencias() {
		((_07_MisIncidencias) misVistas[7]).cargarIncidenciasDesdeBD();
		((_09_Notificaciones) misVistas[9]).cargarIncidenciasDesdeBD();
		((_14_PanelModificacion) misVistas[14]).cargarUsuariosDesdeBD();

	}

	public void aplicarFiltroNotificaciones(String opcionCombo) {

		String tipoTabla = opcionCombo.equals("Favoritos") ? "FAVORITOS" : "NOTIFICAR";
		List<String[]> resultados = miModelo.obtenerIncidenciasNotificaciones(tipoTabla);
		((_09_Notificaciones) misVistas[9]).actualizarIncidenciasNotificar(resultados);
	}

}
