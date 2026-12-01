/**
* Proyecto: swing_c_p02_MartinMolinaIvan
* Paquete: swing_c_p02_MartinMolinaIvan
* Archivo: PanelCabecera.java
* Autor/a: Iván Martín Molina
* Fecha: 29 nov 2026 09:41:27
*
* Descripción:
* Cabecera visual de la reserva con logo, título del hotel
* y subtítulo de alta.
*
* Licencia:
* Uso académico. Proyecto de Interfaces (DAM).
*/
package swing_c_p02_MartinMolinaIvan;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class PanelCabecera extends JPanel {

	private static final long serialVersionUID = 1L;

	public PanelCabecera() {
		setLayout(new BorderLayout(10, 5));
		setBackground(new Color(15, 55, 95));
		setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(new Color(5, 30, 60), 2),
				new EmptyBorder(10, 15, 10, 15)));

		ImageIcon logo = GeneradorRecursos.obtenerLogo();
		Image img = logo.getImage().getScaledInstance(56, 56, Image.SCALE_SMOOTH);
		JLabel lblLogo = new JLabel(new ImageIcon(img));
		lblLogo.setBorder(new EmptyBorder(0, 0, 0, 10));

		JLabel titulo = new JLabel("Gestión Hotel Mar de Almería - Iván Martín Molina");
		titulo.setForeground(Color.WHITE);
		titulo.setFont(new Font("Serif", Font.BOLD, 26));
		titulo.setHorizontalAlignment(SwingConstants.CENTER);

		JLabel subtitulo = new JLabel("Alta de reserva");
		subtitulo.setForeground(new Color(180, 210, 240));
		subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
		subtitulo.setHorizontalAlignment(SwingConstants.CENTER);

		JPanel textos = new JPanel(new BorderLayout());
		textos.setOpaque(false);
		textos.add(titulo, BorderLayout.CENTER);
		textos.add(subtitulo, BorderLayout.SOUTH);

		add(lblLogo, BorderLayout.WEST);
		add(textos, BorderLayout.CENTER);
	}

}
