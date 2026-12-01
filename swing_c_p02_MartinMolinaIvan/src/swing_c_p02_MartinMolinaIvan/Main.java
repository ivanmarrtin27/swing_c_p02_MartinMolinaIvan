/**
* Proyecto: swing_c_p02_MartinMolinaIvan
* Paquete: swing_c_p02_MartinMolinaIvan
* Archivo: Main.java
* Autor/a: Iván Martín Molina
* Fecha: 28 nov 2026 09:18:42
*
* Descripción:
* Punto de entrada de la aplicación. Arranca la ventana principal
* en el hilo de eventos de Swing.
*
* Licencia:
* Uso académico. Proyecto de Interfaces (DAM).
*/
package swing_c_p02_MartinMolinaIvan;

import javax.swing.SwingUtilities;

public class Main {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new VentanaPrincipal();
			}
		});
	}

}
