package swing_c_p02_MartinMolinaIvan;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.ParseException;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.text.MaskFormatter;

/**
 * Panel con los datos de la reserva: habitacion, fechas, ninos e importe.
 *
 * @author Iván Martín Molina
 */
public class PanelDatosReserva extends JPanel {

	private static final long serialVersionUID = 1L;

	private JComboBox<String> cmbTipo;
	private JFormattedTextField txtEntrada;
	private JFormattedTextField txtSalida;
	private JTextField txtNoches;
	private JSpinner spnHabitaciones;
	private JCheckBox chkNinos;
	private JPanel panelExtras;
	private JSpinner spnEdad;
	private JLabel lblExtra;
	private JLabel lblImporte;
	private JSlider sldPlanta;
	private JLabel lblPlanta;
	private JLabel lblImgSimple;
	private JLabel lblImgDoble;
	private JLabel lblImgSuite;

	/**
	 * Construye el panel de datos de la reserva.
	 */
	public PanelDatosReserva() {
		setLayout(new BorderLayout(8, 8));
		setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createTitledBorder(
						BorderFactory.createEtchedBorder(),
						"Datos de la reserva",
						TitledBorder.LEFT,
						TitledBorder.TOP),
				new EmptyBorder(8, 8, 8, 8)));

		add(crearPanelFormulario(), BorderLayout.CENTER);
		add(crearPanelImagenes(), BorderLayout.EAST);

		actualizarNoches();
		actualizarExtras();
		actualizarImporte();
		resaltarImagen();
	}

	/**
	 * Crea el formulario principal de la reserva.
	 *
	 * @return panel del formulario
	 */
	private JPanel crearPanelFormulario() {
		JPanel panel = new JPanel(new GridBagLayout());
		int fila = 0;

		cmbTipo = new JComboBox<String>(new String[] { "Simple", "Doble", "Suite" });
		txtEntrada = crearFecha(ValidadorCampos.fechaHoy());
		txtSalida = crearFecha(ValidadorCampos.fechaManana());
		txtNoches = new JTextField("1", 5);
		txtNoches.setEditable(false);
		txtNoches.setToolTipText("Número de noches calculado automáticamente.");
		spnHabitaciones = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
		chkNinos = new JCheckBox("¿Niños?");
		chkNinos.setMnemonic('I');
		spnEdad = new JSpinner(new SpinnerNumberModel(0, 0, 14, 1));
		lblExtra = new JLabel(" ");
		sldPlanta = new JSlider(JSlider.HORIZONTAL, 1, 5, 1);
		sldPlanta.setMajorTickSpacing(1);
		sldPlanta.setPaintTicks(true);
		sldPlanta.setPaintLabels(true);
		sldPlanta.setSnapToTicks(true);
		lblPlanta = new JLabel("Planta preferida: 1");
		lblImporte = new JLabel("Importe: 50,00 €");
		lblImporte.setFont(new Font("SansSerif", Font.BOLD, 16));
		lblImporte.setForeground(new Color(15, 80, 40));

		agregarFila(panel, "Tipo habitación (&H):", 'H', cmbTipo, fila++);
		agregarFila(panel, "Fecha entrada (&E):", 'E', txtEntrada, fila++);
		agregarFila(panel, "Fecha salida (&S):", 'S', txtSalida, fila++);
		agregarFila(panel, "Nº noches:", (char) 0, txtNoches, fila++);
		agregarFila(panel, "Nº habitaciones (&B):", 'B', spnHabitaciones, fila++);

		GridBagConstraints cChk = new GridBagConstraints();
		cChk.gridx = 1;
		cChk.gridy = fila++;
		cChk.anchor = GridBagConstraints.WEST;
		cChk.insets = new Insets(5, 5, 5, 5);
		panel.add(chkNinos, cChk);

		panelExtras = new JPanel(new GridBagLayout());
		panelExtras.setBorder(BorderFactory.createTitledBorder("Extras niños"));
		JLabel lblEdad = new JLabel("Edad niños (&G):");
		lblEdad.setDisplayedMnemonic('G');
		lblEdad.setLabelFor(spnEdad);
		GridBagConstraints c1 = new GridBagConstraints();
		c1.gridx = 0;
		c1.gridy = 0;
		c1.insets = new Insets(4, 4, 4, 4);
		c1.anchor = GridBagConstraints.WEST;
		panelExtras.add(lblEdad, c1);
		GridBagConstraints c2 = new GridBagConstraints();
		c2.gridx = 1;
		c2.gridy = 0;
		c2.insets = new Insets(4, 4, 4, 4);
		panelExtras.add(spnEdad, c2);
		GridBagConstraints c3 = new GridBagConstraints();
		c3.gridx = 0;
		c3.gridy = 1;
		c3.gridwidth = 2;
		c3.insets = new Insets(4, 4, 4, 4);
		c3.anchor = GridBagConstraints.WEST;
		panelExtras.add(lblExtra, c3);
		panelExtras.setEnabled(false);
		establecerEnabledRecursivo(panelExtras, false);

		GridBagConstraints cExtras = new GridBagConstraints();
		cExtras.gridx = 0;
		cExtras.gridy = fila++;
		cExtras.gridwidth = 2;
		cExtras.fill = GridBagConstraints.HORIZONTAL;
		cExtras.insets = new Insets(5, 5, 5, 5);
		panel.add(panelExtras, cExtras);

		JLabel lblSlider = new JLabel("Preferencia planta (&P):");
		lblSlider.setDisplayedMnemonic('P');
		lblSlider.setLabelFor(sldPlanta);
		GridBagConstraints cSliderLbl = new GridBagConstraints();
		cSliderLbl.gridx = 0;
		cSliderLbl.gridy = fila;
		cSliderLbl.anchor = GridBagConstraints.WEST;
		cSliderLbl.insets = new Insets(5, 5, 5, 5);
		panel.add(lblSlider, cSliderLbl);

		JPanel panelSlider = new JPanel(new BorderLayout(5, 0));
		panelSlider.add(sldPlanta, BorderLayout.CENTER);
		panelSlider.add(lblPlanta, BorderLayout.EAST);
		GridBagConstraints cSlider = new GridBagConstraints();
		cSlider.gridx = 1;
		cSlider.gridy = fila++;
		cSlider.fill = GridBagConstraints.HORIZONTAL;
		cSlider.weightx = 1.0;
		cSlider.insets = new Insets(5, 5, 5, 5);
		panel.add(panelSlider, cSlider);

		GridBagConstraints cImp = new GridBagConstraints();
		cImp.gridx = 0;
		cImp.gridy = fila;
		cImp.gridwidth = 2;
		cImp.anchor = GridBagConstraints.WEST;
		cImp.insets = new Insets(10, 5, 5, 5);
		panel.add(lblImporte, cImp);

		cmbTipo.setToolTipText("Seleccione el tipo de habitación.");
		txtEntrada.setToolTipText("Fecha de entrada (dd/MM/yyyy). Debe ser hoy o posterior.");
		txtSalida.setToolTipText("Fecha de salida (dd/MM/yyyy). Debe ser posterior a la entrada.");
		spnHabitaciones.setToolTipText("Número de habitaciones entre 1 y 50.");
		chkNinos.setToolTipText("Marque si viajan niños para activar extras.");
		spnEdad.setToolTipText("Edad de los niños entre 0 y 14 años.");
		sldPlanta.setToolTipText("Indique la planta preferida del 1 al 5.");
		lblImporte.setToolTipText("Importe total calculado automáticamente.");

		registrarListeners();
		return panel;
	}

	/**
	 * Crea el panel con las tres fotos de habitacion.
	 *
	 * @return panel de imagenes
	 */
	private JPanel crearPanelImagenes() {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
		panel.setBorder(BorderFactory.createTitledBorder("Tipos de habitación"));
		panel.setPreferredSize(new Dimension(210, 420));

		lblImgSimple = crearEtiquetaImagen("Simple");
		lblImgDoble = crearEtiquetaImagen("Doble");
		lblImgSuite = crearEtiquetaImagen("Suite");

		panel.add(lblImgSimple);
		panel.add(lblImgDoble);
		panel.add(lblImgSuite);
		return panel;
	}

	/**
	 * Crea una etiqueta con la imagen de un tipo de habitacion.
	 *
	 * @param tipo tipo de habitacion
	 * @return etiqueta con imagen
	 */
	private JLabel crearEtiquetaImagen(String tipo) {
		ImageIcon icono = GeneradorRecursos.obtenerHabitacion(tipo);
		JLabel etiqueta = new JLabel(tipo, icono, SwingConstants.CENTER);
		etiqueta.setVerticalTextPosition(SwingConstants.BOTTOM);
		etiqueta.setHorizontalTextPosition(SwingConstants.CENTER);
		etiqueta.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
		etiqueta.setToolTipText("Habitación " + tipo);
		return etiqueta;
	}

	/**
	 * Anade una fila etiqueta + componente al formulario.
	 *
	 * @param panel panel destino
	 * @param texto texto etiqueta
	 * @param atajo mnemonic (0 si no aplica)
	 * @param campo componente
	 * @param fila  fila
	 */
	private void agregarFila(JPanel panel, String texto, char atajo, java.awt.Component campo, int fila) {
		JLabel etiqueta = new JLabel(texto);
		if (atajo != 0 && campo instanceof javax.swing.JComponent) {
			etiqueta.setDisplayedMnemonic(atajo);
			etiqueta.setLabelFor((javax.swing.JComponent) campo);
		}

		GridBagConstraints cEtiqueta = new GridBagConstraints();
		cEtiqueta.gridx = 0;
		cEtiqueta.gridy = fila;
		cEtiqueta.anchor = GridBagConstraints.WEST;
		cEtiqueta.insets = new Insets(5, 5, 5, 5);
		panel.add(etiqueta, cEtiqueta);

		GridBagConstraints cCampo = new GridBagConstraints();
		cCampo.gridx = 1;
		cCampo.gridy = fila;
		cCampo.fill = GridBagConstraints.HORIZONTAL;
		cCampo.weightx = 1.0;
		cCampo.insets = new Insets(5, 5, 5, 5);
		panel.add(campo, cCampo);
	}

	/**
	 * Registra listeners de cambio y validacion.
	 */
	private void registrarListeners() {
		txtEntrada.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				if (!e.isTemporary()) {
					ValidadorCampos.validarFechaEntrada(txtEntrada);
					actualizarNoches();
					actualizarImporte();
				}
			}
		});

		txtSalida.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				if (!e.isTemporary()) {
					ValidadorCampos.validarFechaSalida(txtSalida, txtEntrada);
					actualizarNoches();
					actualizarImporte();
				}
			}
		});

		cmbTipo.addItemListener(new ItemListener() {
			@Override
			public void itemStateChanged(ItemEvent e) {
				if (e.getStateChange() == ItemEvent.SELECTED) {
					resaltarImagen();
					actualizarImporte();
				}
			}
		});

		spnHabitaciones.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				ValidadorCampos.validarSpinner(spnHabitaciones, 1, 50);
				actualizarImporte();
			}
		});

		chkNinos.addItemListener(new ItemListener() {
			@Override
			public void itemStateChanged(ItemEvent e) {
				boolean activo = chkNinos.isSelected();
				establecerEnabledRecursivo(panelExtras, activo);
				actualizarExtras();
				actualizarImporte();
			}
		});

		spnEdad.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				ValidadorCampos.validarSpinner(spnEdad, 0, 14);
				actualizarExtras();
			}
		});

		sldPlanta.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				int planta = sldPlanta.getValue();
				lblPlanta.setText("Planta preferida: " + planta);
				sldPlanta.setToolTipText("Planta preferida: " + planta + " (rango 1-5)");
			}
		});
	}

	/**
	 * Recalcula el numero de noches a partir de las fechas.
	 */
	private void actualizarNoches() {
		int noches = ValidadorCampos.calcularNoches(txtEntrada.getText(), txtSalida.getText());
		if (noches > 0) {
			txtNoches.setText(String.valueOf(noches));
		} else {
			txtNoches.setText("0");
		}
	}

	/**
	 * Actualiza el texto de extras segun la edad.
	 */
	private void actualizarExtras() {
		if (chkNinos.isSelected()) {
			int edad = ((Number) spnEdad.getValue()).intValue();
			String extra = ValidadorCampos.extraPorEdad(edad);
			lblExtra.setText("Extra: " + extra);
		} else {
			lblExtra.setText(" ");
		}
	}

	/**
	 * Recalcula e muestra el importe total.
	 */
	private void actualizarImporte() {
		ModeloReserva tmp = construirModeloTemporal();
		double importe = tmp.calcularImporte();
		lblImporte.setText(String.format("Importe: %.2f €", importe));
	}

	/**
	 * Resalta la imagen correspondiente al tipo seleccionado.
	 */
	private void resaltarImagen() {
		String tipo = (String) cmbTipo.getSelectedItem();
		marcarSeleccion(lblImgSimple, "Simple".equals(tipo));
		marcarSeleccion(lblImgDoble, "Doble".equals(tipo));
		marcarSeleccion(lblImgSuite, "Suite".equals(tipo));
	}

	/**
	 * Aplica borde de seleccion a una imagen.
	 *
	 * @param etiqueta etiqueta imagen
	 * @param sel      true si esta seleccionada
	 */
	private void marcarSeleccion(JLabel etiqueta, boolean sel) {
		if (sel) {
			etiqueta.setBorder(BorderFactory.createLineBorder(new Color(0, 100, 180), 3));
		} else {
			etiqueta.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
		}
	}

	/**
	 * Activa o desactiva un contenedor y sus hijos.
	 *
	 * @param panel  panel
	 * @param activo estado
	 */
	private void establecerEnabledRecursivo(JPanel panel, boolean activo) {
		panel.setEnabled(activo);
		for (java.awt.Component c : panel.getComponents()) {
			c.setEnabled(activo);
		}
	}

	/**
	 * Crea un campo de fecha con mascara dd/MM/yyyy.
	 *
	 * @param valorInicial valor inicial
	 * @return campo formateado
	 */
	private JFormattedTextField crearFecha(String valorInicial) {
		try {
			MaskFormatter mascara = new MaskFormatter("##/##/####");
			mascara.setPlaceholderCharacter('_');
			JFormattedTextField campo = new JFormattedTextField(mascara);
			campo.setColumns(10);
			campo.setFocusLostBehavior(JFormattedTextField.PERSIST);
			campo.setText(valorInicial);
			return campo;
		} catch (ParseException e) {
			JFormattedTextField campo = new JFormattedTextField(valorInicial);
			campo.setColumns(10);
			return campo;
		}
	}

	/**
	 * Construye un modelo temporal con los valores actuales del panel.
	 *
	 * @return modelo temporal
	 */
	private ModeloReserva construirModeloTemporal() {
		ModeloReserva modelo = new ModeloReserva();
		modelo.setTipoHabitacion((String) cmbTipo.getSelectedItem());
		modelo.setFechaEntrada(txtEntrada.getText().trim());
		modelo.setFechaSalida(txtSalida.getText().trim());
		int noches = ValidadorCampos.calcularNoches(txtEntrada.getText(), txtSalida.getText());
		modelo.setNumNoches(noches > 0 ? noches : 0);
		modelo.setNumHabitaciones(((Number) spnHabitaciones.getValue()).intValue());
		modelo.setNinos(chkNinos.isSelected());
		modelo.setEdadNinos(((Number) spnEdad.getValue()).intValue());
		modelo.setExtras(chkNinos.isSelected()
				? ValidadorCampos.extraPorEdad(modelo.getEdadNinos())
				: "");
		modelo.setPreferenciaPlanta(sldPlanta.getValue());
		return modelo;
	}

	/**
	 * Valida todos los campos de la reserva.
	 *
	 * @return true si todo es correcto
	 */
	public boolean validarTodo() {
		boolean okEntrada = ValidadorCampos.validarFechaEntrada(txtEntrada);
		boolean okSalida = ValidadorCampos.validarFechaSalida(txtSalida, txtEntrada);
		boolean okHab = ValidadorCampos.validarSpinner(spnHabitaciones, 1, 50);
		boolean okEdad = true;
		if (chkNinos.isSelected()) {
			okEdad = ValidadorCampos.validarSpinner(spnEdad, 0, 14);
		}
		return okEntrada && okSalida && okHab && okEdad;
	}

	/**
	 * Devuelve un mensaje concreto del primer error.
	 *
	 * @return mensaje de error o cadena vacia
	 */
	public String mensajeError() {
		if (!ValidadorCampos.validarFechaEntrada(txtEntrada)) {
			return "La fecha de entrada debe ser hoy o posterior (formato dd/MM/yyyy).";
		}
		if (!ValidadorCampos.validarFechaSalida(txtSalida, txtEntrada)) {
			return "La fecha de salida debe ser posterior a la de entrada.";
		}
		if (!ValidadorCampos.validarSpinner(spnHabitaciones, 1, 50)) {
			return "El número de habitaciones debe estar entre 1 y 50.";
		}
		if (chkNinos.isSelected() && !ValidadorCampos.validarSpinner(spnEdad, 0, 14)) {
			return "La edad de los niños debe estar entre 0 y 14.";
		}
		return "";
	}

	/**
	 * Rellena el modelo con los datos del panel.
	 *
	 * @param modelo modelo destino
	 */
	public void rellenarModelo(ModeloReserva modelo) {
		ModeloReserva tmp = construirModeloTemporal();
		modelo.setTipoHabitacion(tmp.getTipoHabitacion());
		modelo.setFechaEntrada(tmp.getFechaEntrada());
		modelo.setFechaSalida(tmp.getFechaSalida());
		modelo.setNumNoches(tmp.getNumNoches());
		modelo.setNumHabitaciones(tmp.getNumHabitaciones());
		modelo.setNinos(tmp.isNinos());
		modelo.setEdadNinos(tmp.getEdadNinos());
		modelo.setExtras(tmp.getExtras());
		modelo.setPreferenciaPlanta(tmp.getPreferenciaPlanta());
		modelo.calcularImporte();
	}

	/**
	 * Restaura valores por defecto del panel.
	 */
	public void limpiar() {
		cmbTipo.setSelectedIndex(0);
		txtEntrada.setText(ValidadorCampos.fechaHoy());
		txtSalida.setText(ValidadorCampos.fechaManana());
		spnHabitaciones.setValue(Integer.valueOf(1));
		chkNinos.setSelected(false);
		spnEdad.setValue(Integer.valueOf(0));
		sldPlanta.setValue(1);
		establecerEnabledRecursivo(panelExtras, false);
		ValidadorCampos.bordeNeutro(txtEntrada);
		ValidadorCampos.bordeNeutro(txtSalida);
		ValidadorCampos.bordeNeutro(spnHabitaciones);
		ValidadorCampos.bordeNeutro(spnEdad);
		actualizarNoches();
		actualizarExtras();
		actualizarImporte();
		resaltarImagen();
	}

	/**
	 * Desactiva la opcion de ninos (usado al pulsar Nuevo).
	 */
	public void desactivarNinos() {
		chkNinos.setSelected(false);
		establecerEnabledRecursivo(panelExtras, false);
		actualizarExtras();
		actualizarImporte();
	}

}
