//Author: Óscar Mayoral
package controlador;

import javax.swing.JFrame;

import modelo.Modelo;
import vista.Vista;
import vista._03_InicioSesion;

public class Controlador {

	private Modelo miModelo;
	private _03_InicioSesion miVista;
	private Vista [] misVistas;
	
	public void setVista(Vista [] misVistas) {
		this.misVistas = misVistas;
		}
		public void setModelo(Modelo miModelo) {
		this.miModelo = miModelo;
		}
		public void setVista(_03_InicioSesion miVista) {
			this.miVista = miVista;
		}
		public void cambiarVentana(int desde, int hasta) {
		((JFrame) misVistas[desde]).setVisible(false);
		((JFrame) misVistas[hasta]).setVisible(true);
		}
		public void login() {
			String usr = miVista.getUsr();
			String pwd = miVista.getPwd();
			//miModelo.comprobarLogin(usr, pwd); esta hay que juntarlo con  el modelo de victor para la base de datos
			//miVista.actualizar();

		}
}
