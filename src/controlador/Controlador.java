//Author: Óscar Mayoral
package controlador;

import java.util.List;

import javax.swing.JFrame;

import modelo.Modelo;
import vista.Vista;
import vista._00_Ayuda;
import vista._03_InicioSesion;
import vista._06_PPSesionUsuario;
import vista._07_MisIncidencias;
import vista._09_Notificaciones;
import vista._11_IncidenciaIndividual;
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
		if (rol != null && !rol.isEmpty()) {
			miVista.actualizar(rol);
			actualizarTablas();
			((_06_PPSesionUsuario) misVistas[6]).mostrarUsuario();
		}else {
			miVista.actualizar("");
		}

	}
public void actualizarTablas(){
	((_06_PPSesionUsuario) misVistas[6]).cargarIncidenciasDesdeBD();
	((_07_MisIncidencias) misVistas[7]).cargarIncidenciasDesdeBD();
	((_09_Notificaciones) misVistas[9]).cargarIncidenciasDesdeBD();
	((_12_PPSesionAdmin) misVistas[12]).cargarIncidenciasDesdeBD();
	((_14_PanelModificacion) misVistas[14]).cargarUsuariosDesdeBD();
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

	public void seleccionarIncidencia(int idIncidencia) {
	    String[] datos = miModelo.obtenerIncidenciaPorID(idIncidencia);
	    ((_11_IncidenciaIndividual) misVistas[11]).mostrarDatosIncidencia(datos);
	    ((_11_IncidenciaIndividual) misVistas[11]).setVisible(true);
	    
	    
	}
	
	  public void eliminarIncidenciaPorUsuario(int idIncidenciaAeliminar) {
	        // Podrías añadir una confirmación al usuario antes de eliminar (en la vista)
	        // Ejemplo: int confirmacion = JOptionPane.showConfirmDialog(null, "¿Está seguro de eliminar esta incidencia?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
	        // if (confirmacion == JOptionPane.YES_OPTION) {

	            boolean eliminada = miModelo.eliminarIncidencia(idIncidenciaAeliminar);

	            if (eliminada) {
	                System.out.println("Incidencia con ID " + idIncidenciaAeliminar + " eliminada exitosamente.");
	                // Aquí, podrías notificar a la vista para que actualice la tabla
	                // por ejemplo: miVistaPrincipal.actualizarTablaIncidencias();
	                // O mostrar un mensaje de éxito
	            } else {
	                System.out.println("No se pudo eliminar la incidencia con ID " + idIncidenciaAeliminar + ".");
	                // Mostrar un mensaje de error en la UI si el ID no existe o hubo un problema
	            }
	        // }
	    }

}
