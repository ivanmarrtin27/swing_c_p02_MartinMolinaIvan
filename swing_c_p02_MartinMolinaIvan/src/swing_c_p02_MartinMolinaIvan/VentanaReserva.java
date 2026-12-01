/**
* Proyecto: swing_c_p02_MartinMolinaIvan
* Paquete: swing_c_p02_MartinMolinaIvan
* Archivo: VentanaReserva.java
* Autor/a: Iván Martín Molina
* Fecha: 30 nov 2026 10:12:44
*
* Descripción:
* Diálogo modal de alta de reserva. Une cabecera, formularios
* y resumen, y controla la validación al guardar.
*
* Licencia:
* Uso académico. Proyecto de Interfaces (DAM).
*/
package swing_c_p02_MartinMolinaIvan;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GraphicsEnvironment;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

public class VentanaReserva extends JDialog {

	private static final long serialVersionUID = 1L;

	private PanelCabecera panelCabecera;
	private PanelDatosCliente panelCliente;
	private PanelDatosReserva panelReserva;
	private PanelResumen panelResumen;
	private ModeloReserva modelo;
	private JButton btnGuardar;

	public VentanaReserva(Frame propietario) {
		super(propietario, "Alta de reserva - Gestión Hotel Mar de Almería - Iván Martín Molina", true);

		modelo = new ModeloReserva();
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setIconImage(GeneradorRecursos.obtenerLogo().getImage());

		construirInterfaz();

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {
				panelCliente.enfocarNombre();
			}
		});

		Rectangle pantalla = GraphicsEnvironment.getLocalGraphicsEnvironment()
				.getMaximumWindowBounds();
		setPreferredSize(new Dimension(pantalla.width, pantalla.height));
		pack();
		setBounds(pantalla);
		getRootPane().setDefaultButton(btnGuardar);
	}

	private void construirInterfaz() {
		JPanel contenido = new JPanel(new BorderLayout(8, 8));
		contenido.setBorder(new EmptyBorder(8, 8, 8, 8));

		panelCabecera = new PanelCabecera();
		panelCliente = new PanelDatosCliente();
		panelReserva = new PanelDatosReserva();
		panelResumen = new PanelResumen();

		JPanel centro = new JPanel(new GridLayout(1, 2, 8, 8));
		JPanel izquierda = new JPanel(new BorderLayout(5, 5));
		izquierda.add(panelCliente, BorderLayout.NORTH);
		izquierda.add(new JScrollPane(panelReserva), BorderLayout.CENTER);

		JPanel derecha = new JPanel(new BorderLayout());
		derecha.add(panelResumen, BorderLayout.CENTER);

		centro.add(izquierda);
		centro.add(derecha);

		contenido.add(panelCabecera, BorderLayout.NORTH);
		contenido.add(centro, BorderLayout.CENTER);
		contenido.add(crearPanelBotones(), BorderLayout.SOUTH);

		setContentPane(contenido);
	}

	private JPanel crearPanelBotones() {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 8));

		JButton btnImprimir = new JButton("Imprimir a Documento",
				GeneradorRecursos.obtenerIcono("imprimir"));
		btnImprimir.setMnemonic(KeyEvent.VK_I);
		btnImprimir.setToolTipText("Valida y vuelca los datos a las pestañas de resumen.");
		btnImprimir.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				accionImprimir();
			}
		});

		JButton btnNuevo = new JButton("Nuevo", GeneradorRecursos.obtenerIcono("nuevo"));
		btnNuevo.setMnemonic(KeyEvent.VK_U);
		btnNuevo.setToolTipText("Limpia el formulario y pone el foco en Nombre.");
		btnNuevo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				accionNuevo();
			}
		});

		btnGuardar = new JButton("Guardar", GeneradorRecursos.obtenerIcono("guardar"));
		btnGuardar.setMnemonic(KeyEvent.VK_G);
		btnGuardar.setToolTipText("Valida y confirma el registro de la reserva.");
		btnGuardar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				accionGuardar();
			}
		});

		panel.add(btnImprimir);
		panel.add(btnNuevo);
		panel.add(btnGuardar);
		return panel;
	}

	private void accionImprimir() {
		if (!validarFormulario()) {
			return;
		}
		actualizarModelo();
		panelResumen.imprimir(modelo);
	}

	private void accionNuevo() {
		panelCliente.limpiar();
		panelReserva.limpiar();
		panelReserva.desactivarNinos();
		panelResumen.limpiar();
		modelo = new ModeloReserva();
		panelCliente.enfocarNombre();
	}

	private void accionGuardar() {
		if (!validarFormulario()) {
			return;
		}
		actualizarModelo();
		panelResumen.imprimir(modelo);
		JOptionPane.showMessageDialog(this,
				"Registro Guardado",
				"Guardar reserva",
				JOptionPane.INFORMATION_MESSAGE);
	}

	private boolean validarFormulario() {
		if (!panelCliente.validarTodo()) {
			JOptionPane.showMessageDialog(this,
					panelCliente.mensajeError(),
					"Error de validación",
					JOptionPane.WARNING_MESSAGE);
			return false;
		}
		if (!panelReserva.validarTodo()) {
			JOptionPane.showMessageDialog(this,
					panelReserva.mensajeError(),
					"Error de validación",
					JOptionPane.WARNING_MESSAGE);
			return false;
		}
		return true;
	}

	private void actualizarModelo() {
		panelCliente.rellenarModelo(modelo);
		panelReserva.rellenarModelo(modelo);
	}

}
