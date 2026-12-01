package swing_c_p02_MartinMolinaIvan;

import javax.swing.SwingUtilities;

/**
 * Main de Gestión Hotel Mar de Almería - Iván Martín Molina.
 *
 * @author Iván Martín Molina
 */
public class Main {

	/**
	 * Arranca la interfaz en el hilo de Swing.
	 *
	 * @param args no se usan
	 */
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new VentanaPrincipal();
			}
		});
	}

}
