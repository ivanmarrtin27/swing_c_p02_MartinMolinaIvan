package swing_c_p02_MartinMolinaIvan;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

/**
 * Panel de resumen con pestanas Cliente y Reserva.
 *
 * @author Iván Martín Molina
 */
public class PanelResumen extends JPanel {

	private static final long serialVersionUID = 1L;

	private JTabbedPane pestanas;
	private JTextArea areaCliente;
	private JTextArea areaReserva;

	/**
	 * Construye el panel de resumen.
	 */
	public PanelResumen() {
		setLayout(new BorderLayout());
		setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createTitledBorder(
						BorderFactory.createEtchedBorder(),
						"Documento / Resumen",
						TitledBorder.LEFT,
						TitledBorder.TOP),
				new EmptyBorder(5, 5, 5, 5)));

		areaCliente = crearArea();
		areaReserva = crearArea();

		pestanas = new JTabbedPane();
		pestanas.addTab("Cliente", null, new JScrollPane(areaCliente), "Datos del cliente");
		pestanas.setMnemonicAt(0, 'C');
		pestanas.addTab("Reserva", null, new JScrollPane(areaReserva), "Datos de la reserva");
		pestanas.setMnemonicAt(1, 'R');

		add(pestanas, BorderLayout.CENTER);
	}

	/**
	 * Crea un area de texto de solo lectura.
	 *
	 * @return area configurada
	 */
	private JTextArea crearArea() {
		JTextArea area = new JTextArea(8, 40);
		area.setEditable(false);
		area.setLineWrap(true);
		area.setWrapStyleWord(true);
		area.setFont(new Font("Monospaced", Font.PLAIN, 13));
		area.setToolTipText("Resumen al pulsar Imprimir a Documento.");
		return area;
	}

	/**
	 * Rellena las pestanas con los datos del modelo.
	 *
	 * @param modelo modelo de reserva
	 */
	public void imprimir(ModeloReserva modelo) {
		StringBuilder cliente = new StringBuilder();
		cliente.append("DATOS DEL CLIENTE\n");
		cliente.append("-----------------\n");
		cliente.append("Nombre: ").append(modelo.getNombre()).append("\n");
		cliente.append("Apellidos: ").append(modelo.getApellidos()).append("\n");
		cliente.append("DNI: ").append(modelo.getDni()).append("\n");
		cliente.append("Teléfono: ").append(modelo.getTelefono()).append("\n");
		areaCliente.setText(cliente.toString());

		StringBuilder reserva = new StringBuilder();
		reserva.append("DATOS DE LA RESERVA\n");
		reserva.append("------------------\n");
		reserva.append("Tipo habitación: ").append(modelo.getTipoHabitacion()).append("\n");
		reserva.append("Fecha entrada: ").append(modelo.getFechaEntrada()).append("\n");
		reserva.append("Fecha salida: ").append(modelo.getFechaSalida()).append("\n");
		reserva.append("Nº noches: ").append(modelo.getNumNoches()).append("\n");
		reserva.append("Nº habitaciones: ").append(modelo.getNumHabitaciones()).append("\n");
		reserva.append("¿Niños?: ").append(modelo.isNinos() ? "Sí" : "No").append("\n");
		if (modelo.isNinos()) {
			reserva.append("Edad niños: ").append(modelo.getEdadNinos()).append("\n");
			reserva.append("Extras: ").append(modelo.getExtras()).append("\n");
		}
		reserva.append("Preferencia planta: ").append(modelo.getPreferenciaPlanta()).append("\n");
		reserva.append(String.format("Importe total: %.2f €%n", modelo.getImporte()));
		areaReserva.setText(reserva.toString());

		pestanas.setSelectedIndex(0);
	}

	/**
	 * Limpia el contenido de las pestanas.
	 */
	public void limpiar() {
		areaCliente.setText("");
		areaReserva.setText("");
	}

}
