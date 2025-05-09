//Author: Óscar Mayoral
package controlador;

import javax.swing.JFrame;

import modelo.Modelo;
import vista.Vista;
import vista._03_InicioSesion;

public class Controlador {

	private Modelo miModelo;
	private _03_InicioSesion miVista;
	private Vista[] misVistas;

	public void setVista(Vista[] misVistas) {
		this.misVistas = misVistas;
	}

	public void setModelo(Modelo miModelo) {
		this.miModelo = miModelo;
	}

	public void setVista(_03_InicioSesion miVista) {
		this.miVista = miVista;
	}

	/**
	 * metodo para cambiar de ventanas
	 * 
	 * @param desde la ventana en la que estoy se cierra
	 * @param hasta la ventana a la que voy a abrir
	 */
	public void cambiarVentana(int desde, int hasta) {
		((JFrame) misVistas[desde]).setVisible(false);
		((JFrame) misVistas[hasta]).setVisible(true);
	}

}
