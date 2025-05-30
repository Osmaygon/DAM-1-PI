//Author: Óscar Mayoral
package controlador;

import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import modelo.Modelo;
import vista.Vista;
import vista._00_Ayuda;
import vista._02_Registro;
import vista._03_InicioSesion;
import vista._06_PPSesionUsuario;
import vista._07_MisIncidencias;
import vista._08_CrearIncidencia;
import vista._09_Notificaciones;
import vista._10_PerfilUsuario;
import vista._11_IncidenciaIndividual;
import vista._12_PPSesionAdmin;
import vista._13_Estadisticas;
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
			actualizarTablas();
			cargarPerfil(); // Cambiar

		}
	}

	/**
	 * metodo que es llamdo para cargar los datos de las tablas
	 */
	public void actualizarTablas() {
		((_06_PPSesionUsuario) misVistas[6]).mostrarUsuario();
		((_07_MisIncidencias) misVistas[7]).mostrarUsuario();
		((_08_CrearIncidencia) misVistas[8]).mostrarUsuario();
		((_09_Notificaciones) misVistas[9]).mostrarUsuario();
		((_12_PPSesionAdmin) misVistas[12]).mostrarUsuario();
		((_13_Estadisticas) misVistas[13]).mostrarUsuario();
		((_11_IncidenciaIndividual) misVistas[11]).mostrarUsuario();
		((_06_PPSesionUsuario) misVistas[6]).cargarIncidenciasDesdeBD();
		((_07_MisIncidencias) misVistas[7]).setUsrActual(getUsrActual());
		((_07_MisIncidencias) misVistas[7]).cargarIncidenciasDesdeBD();
		((_09_Notificaciones) misVistas[9]).setUsrActual(getUsrActual());
		((_09_Notificaciones) misVistas[9]).cargarIncidenciasDesdeBD();
		((_12_PPSesionAdmin) misVistas[12]).cargarIncidenciasDesdeBD();
		((_14_PanelModificacion) misVistas[14]).cargarUsuariosDesdeBD();
		((_00_Ayuda) misVistas[0]).cargarAyuda();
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
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[] obtenerCampus() {
		return miModelo.obtenerCampus();
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[] obtenerEdificio() {
		return miModelo.obtenerEdificio();
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[] obtenerPiso() {
		return miModelo.obtenerPiso();
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[] obtenerAula() {
		return miModelo.obtenerAula();
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[] obtenerFecha() {
		return miModelo.obtenerFecha();
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[] obtenerEstado() {
		return miModelo.obtenerEstado();
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[][] obtenerIncidenciasFiltradas(String campus, String edificio, String piso, String aula,
			String fecha, String estado) {
		return miModelo.obtenerIncidenciasFiltradas(campus, edificio, piso, aula, fecha, estado);
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[][] misIncidenciasFiltradas(String campus, String edificio, String piso, String aula, String fecha,
			String estado) {
		return miModelo.misIncidenciasFiltradas(campus, edificio, piso, aula, fecha, estado);
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[][] incidenciasNotificadasFiltradas(String campus, String edificio, String piso, String aula,
			String fecha, String estado, String tabla) {
		return miModelo.incidenciasNotificadasFiltradas(campus, edificio, piso, aula, fecha, estado, tabla);
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public boolean crearIncidencia(String campus, String edificio, String piso, String aula, String descripcion,
			File imagenFile) {
		return miModelo.crearIncidencia(campus, edificio, piso, aula, descripcion, imagenFile);
	}

	/**
	 * metodo para cargar las imagenes de los botones de los perfiles
	 */
	public void getFotoPerfil2() {
		ImageIcon foto = miModelo.imagenPerfil();
		((_06_PPSesionUsuario) misVistas[6]).setFoto(foto);
		((_07_MisIncidencias) misVistas[7]).setFoto(foto);
		((_08_CrearIncidencia) misVistas[8]).setFoto(foto);
		((_09_Notificaciones) misVistas[9]).setFoto(foto);
		((_12_PPSesionAdmin) misVistas[12]).setFoto(foto);
		((_11_IncidenciaIndividual) misVistas[11]).setFoto(foto);
		((_13_Estadisticas) misVistas[13]).setFoto(foto);
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[] getPreguntasSeguridad(String usr) {
		String[] preguntas = new String[2];
		preguntas = miModelo.getPreguntasSeguridad(usr);
		return preguntas;
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public boolean comprobarUsr(String usr) {
		return miModelo.comprobarUsr(usr);
	}

	/**
	 * metodo que comprueba si las respuestas metidas por parametros son iguales a
	 * las guardadas en la BD
	 * 
	 * @param correo
	 * @param respuesta1
	 * @param respuesta2
	 * @return
	 */
	public boolean comprobarRespuestas(String correo, String respuesta1, String respuesta2) {
		String[] respuestas = new String[2];
		respuestas = miModelo.getRespuestas(correo);
		if (respuestas[0].equalsIgnoreCase(respuesta1) && respuestas[1].equalsIgnoreCase(respuesta2)) {
			miModelo.setUsrActual(correo);
			return true;
		}
		return false;
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 */
	public void setNewPwd(String pwd) {
		miModelo.setNewPwd(pwd);
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String getUsrActual() {
		return miModelo.getUsrActual();
	}

	/**
	 * metodo para cargar los datos del perfil actual
	 */
	public void cargarPerfil() {
		((_10_PerfilUsuario) misVistas[10]).cargarPregYResp();
		((_10_PerfilUsuario) misVistas[10]).cargarDatosUsuario();
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[] getPreguntasAll() {
		String[] preguntas = new String[5];
		preguntas = miModelo.getPreguntasAll();
		return preguntas;
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 */
	public void cargarPreguntas() {
		((_02_Registro) misVistas[2]).getPreguntas();
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public int[] getIdPreg() {
		String[] preguntas = new String[2];
		int[] idpreg = new int[2];
		preguntas = getPreguntasSeguridad(getUsrActual());

		idpreg[0] = miModelo.getIdPreguntaPorTexto(preguntas[0]) - 1;
		idpreg[1] = miModelo.getIdPreguntaPorTexto(preguntas[1]) - 1;

		return idpreg;
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 */
	public void actualizarFotoPerfil(File archivoImagen, String correo) {
		miModelo.actualizarFotoPerfil(archivoImagen, correo);
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public ImageIcon getFotoPerfilActual() {
		return miModelo.getFotoPerfil(miModelo.getUsrActual());
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 */
	public void setRespuesta(int id, String resp) {
		miModelo.setRespuestas(id, resp);
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 */
	public void setPregyResp(int idPregAnt, int idPregNew, String newResp) {
		miModelo.setPreguntaYRespuesta(idPregAnt, idPregNew, newResp);
	}

	/**
	 * metodo que se ejecuta para cambiar de vista a la incidencia marcada
	 * 
	 * @param idIncidencia incidencia que se vera individualmente
	 */
	public void seleccionarIncidencia(int idIncidencia) {
		String[] datos = miModelo.obtenerIncidenciaPorID(idIncidencia);
		// Necesitamos obtener el nombre del usuario que creó esta incidencia
		String usuarioCreadorIncidencia = miModelo.getUsuarioDeIncidencia(idIncidencia);
		// Y el rol del usuario actualmente logueado (desde el Modelo)
		String rolUsuarioActual = miModelo.getRol();
		// Y el nombre del usuario actualmente logueado (desde el Modelo)
		String nombreUsuarioActual = miModelo.getUsrActual();

		if (datos != null && usuarioCreadorIncidencia != null && rolUsuarioActual != null
				&& nombreUsuarioActual != null) {
			// Pasa todos los datos necesarios a la vista
			((_11_IncidenciaIndividual) misVistas[11]).mostrarDatosIncidencia(datos, usuarioCreadorIncidencia,
					rolUsuarioActual, nombreUsuarioActual // Pasar el nombre del usuario logueado también
			);
			((_11_IncidenciaIndividual) misVistas[11]).setVisible(true);
		} else {
			JOptionPane.showMessageDialog(null, "No se pudieron cargar los detalles de la incidencia.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * metodo para borrar incidencias del creador de la ella misma o si el rol es
	 * administrador
	 * 
	 * @param idIncidenciaAeliminar
	 */
	public void eliminarIncidenciaPorUsuario(int idIncidenciaAeliminar) {
		String rol = miModelo.getRol();
		boolean eliminada = miModelo.eliminarIncidencia(idIncidenciaAeliminar);

		if (eliminada) {
			System.out.println("Incidencia con ID " + idIncidenciaAeliminar + " eliminada exitosamente.");

			if ("A".equals(rol)) {
				((_12_PPSesionAdmin) misVistas[12]).cargarIncidenciasDesdeBD();
				cambiarVentana(11, 12, 12);
			} else {
				((_06_PPSesionUsuario) misVistas[6]).cargarIncidenciasDesdeBD();
				cambiarVentana(11, 6, -1);
			}
		} else {
			System.out.println("No se pudo eliminar la incidencia con ID " + idIncidenciaAeliminar + ".");
		}
	}

	/**
	 * metodo llamado al haber modificado o presionado el boton de modificar en una
	 * incidencia individual siendo admin o el mismo creador de la incidencia
	 * 
	 * @param datosIncidencia
	 * @return
	 */
	public boolean procesarModificacionIncidencia(String[] datosIncidencia) {
		// Validar que los datos no son nulos y tienen la longitud esperada (7
		// elementos)
		if (datosIncidencia == null || datosIncidencia.length != 7) {
			System.err.println("Error del controlador: Datos de incidencia incompletos o nulos.");
			// Podrías mostrar un JOptionPane.showMessageDialog aquí también
			return false;
		}

		// Extraer y parsear los datos a los tipos correctos
		int idIncidencia;
		String nuevaDescripcion = datosIncidencia[0];
		String nuevoEstado = datosIncidencia[1];
		String nuevoCampus = datosIncidencia[2];
		String nuevoEdificio = datosIncidencia[3];
		String nuevoPiso = datosIncidencia[4];
		String nuevoAula = datosIncidencia[5];

		try {
			idIncidencia = Integer.parseInt(datosIncidencia[6]); // El ID es el último elemento
		} catch (NumberFormatException e) {
			System.err.println("Error del controlador: El ID de la incidencia no es un número válido.");
			JOptionPane.showMessageDialog(null, "Error: El ID de la incidencia no es un número válido.",
					"Error de Datos", JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
			return false;
		}

		// (Opcional) Realizar validaciones de negocio adicionales aquí
		if (nuevaDescripcion.trim().isEmpty()) {
			System.err.println("La descripción de la incidencia no puede estar vacía.");
			JOptionPane.showMessageDialog(null, "La descripción de la incidencia no puede estar vacía.", "Validación",
					JOptionPane.WARNING_MESSAGE);
			return false;
		}

		// Llamar al método del modelo para realizar la actualización en la base de
		// datos
		boolean modificacionExitosa = miModelo.modificarIncidencia(idIncidencia, nuevaDescripcion, nuevoEstado,
				nuevoCampus, nuevoEdificio, nuevoPiso, nuevoAula);

		// Manejar el resultado de la operación del modelo
		if (modificacionExitosa) {
			System.out.println("Controlador: Incidencia " + idIncidencia + " modificada correctamente.");
			// Opcional: Mostrar mensaje de éxito en un JOptionPane
			JOptionPane.showMessageDialog(null, "Incidencia modificada con éxito.", "Modificación Exitosa",
					JOptionPane.INFORMATION_MESSAGE);
			actualizarTablas(); // Si esta función refresca las tablas pertinentes
		} else {
			System.err
					.println("Controlador: Fallo al modificar la incidencia " + idIncidencia + " en la base de datos.");
			JOptionPane.showMessageDialog(null, "Error al modificar la incidencia. Inténtelo de nuevo.",
					"Error de Modificación", JOptionPane.ERROR_MESSAGE);
		}

		return modificacionExitosa;
	}

	/**
	 * metodo que valida si el correo es un correo o no
	 * 
	 * @param correo
	 * @return
	 */
	public boolean esCorreoValido(String correo) {
		String regex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
		return correo.matches(regex);
	}

	/**
	 * metodo que sirve para comunicarse con el modelo desde la vista
	 * 
	 * @return
	 */
	public String[][] obtenerIncidenciasFiltradasAdmin(String campus, String edificio, String piso, String aula,
			String fecha, String estado) {

		return miModelo.obtenerIncidenciasFiltradasAdmin(campus, edificio, piso, aula, fecha, estado);
	}

}
