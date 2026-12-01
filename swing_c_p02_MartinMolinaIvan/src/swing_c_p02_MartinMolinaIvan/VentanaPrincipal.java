package swing_c_p02_MartinMolinaIvan;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.KeyStroke;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

/**
 * Ventana principal de la aplicación.
 *
 * @author Iván Martín Molina
 */
public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;

	private JButton btnAlta;
	private JButton btnBaja;

	/** Crea y muestra la ventana principal. */
	public VentanaPrincipal() {
		super("Gestión Hotel Mar de Almería - Iván Martín Molina");

		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		setIconImage(GeneradorRecursos.obtenerLogo().getImage());

		crearMenu();
		crearContenido();

		pack();
		setMinimumSize(getSize());
		setLocationRelativeTo(null);
		getRootPane().setDefaultButton(btnAlta);
		setVisible(true);
	}

	/** Barra de menús Archivo, Registro y Ayuda. */
	private void crearMenu() {
		JMenuBar barra = new JMenuBar();

		JMenu menuArchivo = new JMenu("Archivo");
		menuArchivo.setMnemonic(KeyEvent.VK_A);

		JMenuItem itemAbrir = new JMenuItem("Abrir...");
		itemAbrir.setMnemonic(KeyEvent.VK_B);
		itemAbrir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, KeyEvent.CTRL_DOWN_MASK));
		itemAbrir.setToolTipText("Abrir un archivo.");
		itemAbrir.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirArchivo();
			}
		});

		JMenuItem itemGuardar = new JMenuItem("Guardar...");
		itemGuardar.setMnemonic(KeyEvent.VK_G);
		itemGuardar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK));
		itemGuardar.setToolTipText("Guardar un archivo.");
		itemGuardar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				guardarArchivo();
			}
		});

		JMenuItem itemSalir = new JMenuItem("Salir");
		itemSalir.setMnemonic(KeyEvent.VK_S);
		itemSalir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, KeyEvent.CTRL_DOWN_MASK));
		itemSalir.setToolTipText("Cierra la aplicación.");
		itemSalir.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		menuArchivo.add(itemAbrir);
		menuArchivo.add(itemGuardar);
		menuArchivo.add(new JSeparator());
		menuArchivo.add(itemSalir);

		JMenu menuRegistro = new JMenu("Registro");
		menuRegistro.setMnemonic(KeyEvent.VK_R);

		JMenuItem itemAlta = new JMenuItem("Alta reserva");
		itemAlta.setMnemonic(KeyEvent.VK_L);
		itemAlta.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK));
		itemAlta.setToolTipText("Abre el formulario de alta de reserva.");
		itemAlta.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirAlta();
			}
		});

		JMenuItem itemBaja = new JMenuItem("Baja reserva");
		itemBaja.setMnemonic(KeyEvent.VK_J);
		itemBaja.setToolTipText("Opción de baja (no desarrollada).");
		itemBaja.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				mostrarNoDesarrollada();
			}
		});

		menuRegistro.add(itemAlta);
		menuRegistro.add(itemBaja);

		JMenu menuAyuda = new JMenu("Ayuda");
		menuAyuda.setMnemonic(KeyEvent.VK_Y);

		JMenuItem itemAcerca = new JMenuItem("Acerca de...");
		itemAcerca.setMnemonic(KeyEvent.VK_C);
		itemAcerca.setToolTipText("Información de la aplicación.");
		itemAcerca.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				mostrarAcercaDe();
			}
		});
		menuAyuda.add(itemAcerca);

		barra.add(menuArchivo);
		barra.add(menuRegistro);
		barra.add(menuAyuda);
		setJMenuBar(barra);
	}

	/** Panel central con Alta y Baja. */
	private void crearContenido() {
		JPanel contenido = new JPanel(new BorderLayout());
		contenido.setBorder(new EmptyBorder(20, 30, 20, 30));

		JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

		ImageIcon iconoAlta = GeneradorRecursos.obtenerIcono("nuevo");
		ImageIcon iconoBaja = GeneradorRecursos.obtenerIcono("eliminar");

		btnAlta = new JButton("Alta reserva", iconoAlta);
		btnAlta.setMnemonic(KeyEvent.VK_L);
		btnAlta.setToolTipText("Abre el diálogo de alta de reserva (Ctrl+N).");
		btnAlta.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirAlta();
			}
		});

		btnBaja = new JButton("Baja reserva", iconoBaja);
		btnBaja.setMnemonic(KeyEvent.VK_J);
		btnBaja.setToolTipText("Opción de baja no desarrollada.");
		btnBaja.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				mostrarNoDesarrollada();
			}
		});

		botones.add(btnAlta);
		botones.add(btnBaja);
		contenido.add(botones, BorderLayout.CENTER);
		setContentPane(contenido);
	}

	/** Abre el diálogo de alta. */
	private void abrirAlta() {
		VentanaReserva dialogo = new VentanaReserva(this);
		dialogo.setVisible(true);
	}

	/** Abre el selector de archivos. */
	private void abrirArchivo() {
		JFileChooser selector = new JFileChooser();
		int resultado = selector.showOpenDialog(this);
		if (resultado == JFileChooser.APPROVE_OPTION) {
			JOptionPane.showMessageDialog(this,
					"Archivo seleccionado:\n" + selector.getSelectedFile().getAbsolutePath(),
					"Abrir",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}

	/** Abre el diálogo para guardar. */
	private void guardarArchivo() {
		JFileChooser selector = new JFileChooser();
		int resultado = selector.showSaveDialog(this);
		if (resultado == JFileChooser.APPROVE_OPTION) {
			JOptionPane.showMessageDialog(this,
					"Archivo a guardar:\n" + selector.getSelectedFile().getAbsolutePath(),
					"Guardar",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}

	/** Mensaje de opción no desarrollada. */
	private void mostrarNoDesarrollada() {
		JOptionPane.showMessageDialog(this,
				"Opción no desarrollada.",
				"Baja reserva",
				JOptionPane.INFORMATION_MESSAGE);
	}

	/** Muestra el diálogo Acerca de. */
	private void mostrarAcercaDe() {
		JOptionPane.showMessageDialog(this,
				"Gestión Hotel Mar de Almería - Iván Martín Molina\n"
						+ "Versión 1.0\n"
						+ "Autor: Iván Martín Molina\n"
						+ "Práctica Swing P02",
				"Acerca de",
				JOptionPane.INFORMATION_MESSAGE,
				GeneradorRecursos.obtenerLogo());
	}

}
