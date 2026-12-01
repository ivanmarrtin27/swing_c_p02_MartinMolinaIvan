package swing_c_p02_MartinMolinaIvan;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.text.ParseException;

import javax.swing.BorderFactory;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.text.MaskFormatter;

/**
 * Panel con los datos personales del cliente.
 *
 * @author Iván Martín Molina
 */
public class PanelDatosCliente extends JPanel {

	private static final long serialVersionUID = 1L;

	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JTextField txtDni;
	private JFormattedTextField txtTelefono;

	/**
	 * Construye el panel de datos del cliente.
	 */
	public PanelDatosCliente() {
		setLayout(new GridBagLayout());
		setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createTitledBorder(
						BorderFactory.createEtchedBorder(),
						"Datos del cliente",
						TitledBorder.LEFT,
						TitledBorder.TOP),
				new EmptyBorder(8, 8, 8, 8)));

		txtNombre = new JTextField(20);
		txtApellidos = new JTextField(25);
		txtDni = new JTextField(12);
		txtTelefono = crearTelefono();

		int fila = 0;
		agregarCampo("Nombre (&N):", 'N', txtNombre, fila++);
		agregarCampo("Apellidos (&A):", 'A', txtApellidos, fila++);
		agregarCampo("DNI (&D):", 'D', txtDni, fila++);
		agregarCampo("Teléfono (&T):", 'T', txtTelefono, fila);

		txtNombre.setToolTipText("Nombre del cliente. Campo obligatorio.");
		txtApellidos.setToolTipText("Apellidos del cliente. Campo obligatorio.");
		txtDni.setToolTipText("8 dígitos y una letra. Ejemplo: 12345678A");
		txtTelefono.setToolTipText("Exactamente 9 dígitos.");
	}

	/**
	 * Anade una etiqueta y un campo con mnemonic y validacion al perder el foco.
	 *
	 * @param texto texto de la etiqueta
	 * @param atajo mnemonic
	 * @param campo campo asociado
	 * @param fila  fila del GridBag
	 */
	private void agregarCampo(String texto, char atajo, final JTextField campo, int fila) {
		JLabel etiqueta = new JLabel(texto);
		etiqueta.setDisplayedMnemonic(atajo);
		etiqueta.setLabelFor(campo);

		GridBagConstraints cEtiqueta = new GridBagConstraints();
		cEtiqueta.gridx = 0;
		cEtiqueta.gridy = fila;
		cEtiqueta.anchor = GridBagConstraints.WEST;
		cEtiqueta.insets = new Insets(5, 5, 5, 5);
		add(etiqueta, cEtiqueta);

		GridBagConstraints cCampo = new GridBagConstraints();
		cCampo.gridx = 1;
		cCampo.gridy = fila;
		cCampo.fill = GridBagConstraints.HORIZONTAL;
		cCampo.weightx = 1.0;
		cCampo.insets = new Insets(5, 5, 5, 5);
		add(campo, cCampo);

		campo.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				if (!e.isTemporary()) {
					validarCampo(campo);
				}
			}
		});
	}

	/**
	 * Valida el campo concreto y marca el borde.
	 *
	 * @param campo campo a validar
	 * @return true si es correcto
	 */
	private boolean validarCampo(JTextField campo) {
		if (campo == txtTelefono) {
			return ValidadorCampos.validarTelefono(campo);
		}
		if (campo == txtDni) {
			return ValidadorCampos.validarDni(campo);
		}
		return ValidadorCampos.validarNoVacio(campo);
	}

	/**
	 * Valida todos los campos del cliente.
	 *
	 * @return true si todos son correctos
	 */
	public boolean validarTodo() {
		boolean okNombre = ValidadorCampos.validarNoVacio(txtNombre);
		boolean okApellidos = ValidadorCampos.validarNoVacio(txtApellidos);
		boolean okDni = ValidadorCampos.validarDni(txtDni);
		boolean okTelefono = ValidadorCampos.validarTelefono(txtTelefono);
		return okNombre && okApellidos && okDni && okTelefono;
	}

	/**
	 * Devuelve un mensaje concreto del primer error encontrado.
	 *
	 * @return mensaje de error o cadena vacia
	 */
	public String mensajeError() {
		if (!ValidadorCampos.validarNoVacio(txtNombre)) {
			return "El nombre no puede estar vacío.";
		}
		if (!ValidadorCampos.validarNoVacio(txtApellidos)) {
			return "Los apellidos no pueden estar vacíos.";
		}
		if (!ValidadorCampos.validarDni(txtDni)) {
			return "El DNI debe tener 8 números y una letra.";
		}
		if (!ValidadorCampos.validarTelefono(txtTelefono)) {
			return "El teléfono debe tener exactamente 9 dígitos.";
		}
		return "";
	}

	/**
	 * Rellena el modelo con los datos del panel.
	 *
	 * @param modelo modelo de reserva
	 */
	public void rellenarModelo(ModeloReserva modelo) {
		modelo.setNombre(txtNombre.getText().trim());
		modelo.setApellidos(txtApellidos.getText().trim());
		modelo.setDni(txtDni.getText().trim());
		modelo.setTelefono(txtTelefono.getText().trim().replace("_", ""));
	}

	/**
	 * Limpia todos los campos y restaura bordes.
	 */
	public void limpiar() {
		txtNombre.setText("");
		txtApellidos.setText("");
		txtDni.setText("");
		txtTelefono.setValue(null);
		txtTelefono.setText("");
		ValidadorCampos.bordeNeutro(txtNombre);
		ValidadorCampos.bordeNeutro(txtApellidos);
		ValidadorCampos.bordeNeutro(txtDni);
		ValidadorCampos.bordeNeutro(txtTelefono);
	}

	/**
	 * Coloca el foco en el campo nombre.
	 */
	public void enfocarNombre() {
		txtNombre.requestFocusInWindow();
	}

	/**
	 * Crea el campo de telefono con mascara de 9 digitos.
	 *
	 * @return campo formateado
	 */
	private JFormattedTextField crearTelefono() {
		try {
			MaskFormatter mascara = new MaskFormatter("#########");
			mascara.setPlaceholderCharacter('_');
			JFormattedTextField campo = new JFormattedTextField(mascara);
			campo.setColumns(12);
			campo.setFocusLostBehavior(JFormattedTextField.PERSIST);
			return campo;
		} catch (ParseException e) {
			return new JFormattedTextField();
		}
	}

}
