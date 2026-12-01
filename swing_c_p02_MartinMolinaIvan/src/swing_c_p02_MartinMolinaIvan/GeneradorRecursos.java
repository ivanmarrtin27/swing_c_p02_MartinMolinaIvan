package swing_c_p02_MartinMolinaIvan;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.net.URL;

import javax.swing.ImageIcon;

/**
 * Carga los PNG de la carpeta recursos. Si falta alguno,
 * lo dibuja con BufferedImage para que no falle la app.
 *
 * @author Iván Martín Molina
 */
public class GeneradorRecursos {

	private GeneradorRecursos() {
	}

	/**
	 * Logo del instituto / hotel.
	 *
	 * @return icono del logo
	 */
	public static ImageIcon obtenerLogo() {
		ImageIcon icono = cargar("/recursos/logo.png");
		if (icono != null) {
			return icono;
		}
		return new ImageIcon(dibujarLogo(64, 64));
	}

	/**
	 * Icono de botón (nuevo, eliminar, guardar, imprimir).
	 *
	 * @param nombre nombre del icono
	 * @return icono
	 */
	public static ImageIcon obtenerIcono(String nombre) {
		String ruta = "/recursos/" + nombre + ".png";
		ImageIcon icono = cargar(ruta);
		if (icono != null) {
			return icono;
		}
		return new ImageIcon(dibujarIconoAccion(nombre, 24, 24));
	}

	/**
	 * Imagen de habitación (Simple, Doble o Suite).
	 *
	 * @param tipo tipo de habitación
	 * @return imagen
	 */
	public static ImageIcon obtenerHabitacion(String tipo) {
		String clave = tipo == null ? "simple" : tipo.toLowerCase();
		ImageIcon icono = cargar("/recursos/hab_" + clave + ".png");
		if (icono != null) {
			return icono;
		}
		return new ImageIcon(dibujarHabitacion(tipo, 180, 120));
	}

	/**
	 * Intenta cargar un PNG del classpath.
	 *
	 * @param ruta ruta del recurso
	 * @return ImageIcon o null
	 */
	private static ImageIcon cargar(String ruta) {
		URL url = GeneradorRecursos.class.getResource(ruta);
		if (url != null) {
			return new ImageIcon(url);
		}
		return null;
	}

	/** Dibujo de respaldo del logo. */
	private static BufferedImage dibujarLogo(int ancho, int alto) {
		BufferedImage imagen = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = imagen.createGraphics();
		aplicarAntialias(g);

		g.setColor(new Color(10, 55, 100));
		g.fillOval(0, 0, ancho - 1, alto - 1);
		g.setColor(new Color(70, 170, 220));
		g.fillOval(8, 30, 48, 22);
		g.setColor(Color.WHITE);
		g.setFont(new Font("SansSerif", Font.BOLD, 11));
		g.drawString("HMA", 18, 28);

		g.dispose();
		return imagen;
	}

	/** Dibujo de respaldo de un icono de acción. */
	private static BufferedImage dibujarIconoAccion(String nombre, int ancho, int alto) {
		BufferedImage imagen = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = imagen.createGraphics();
		aplicarAntialias(g);

		String clave = nombre == null ? "" : nombre.toLowerCase();
		if ("nuevo".equals(clave)) {
			g.setColor(new Color(40, 140, 70));
			g.fillRoundRect(1, 1, ancho - 2, alto - 2, 6, 6);
			g.setColor(Color.WHITE);
			g.setStroke(new BasicStroke(2.5f));
			g.drawLine(ancho / 2, 5, ancho / 2, alto - 5);
			g.drawLine(5, alto / 2, ancho - 5, alto / 2);
		} else if ("eliminar".equals(clave) || "baja".equals(clave)) {
			g.setColor(new Color(180, 45, 45));
			g.fillRoundRect(1, 1, ancho - 2, alto - 2, 6, 6);
			g.setColor(Color.WHITE);
			g.setStroke(new BasicStroke(2.5f));
			g.drawLine(6, 6, ancho - 6, alto - 6);
			g.drawLine(ancho - 6, 6, 6, alto - 6);
		} else if ("guardar".equals(clave)) {
			g.setColor(new Color(50, 90, 160));
			g.fillRoundRect(1, 1, ancho - 2, alto - 2, 4, 4);
			g.setColor(new Color(220, 220, 230));
			g.fillRect(6, 2, 12, 8);
			g.setColor(Color.WHITE);
			g.fillRect(5, 12, 14, 9);
		} else if ("imprimir".equals(clave)) {
			g.setColor(new Color(90, 90, 90));
			g.fillRect(4, 10, 16, 10);
			g.setColor(new Color(220, 220, 220));
			g.fillRect(6, 3, 12, 8);
			g.fillRect(6, 16, 12, 5);
			g.setColor(Color.DARK_GRAY);
			g.fillOval(14, 12, 3, 3);
		} else {
			g.setColor(Color.GRAY);
			g.fillRect(2, 2, ancho - 4, alto - 4);
		}

		g.dispose();
		return imagen;
	}

	/** Dibujo de respaldo de habitación (rectángulos + texto). */
	private static BufferedImage dibujarHabitacion(String tipo, int ancho, int alto) {
		BufferedImage imagen = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = imagen.createGraphics();
		aplicarAntialias(g);

		Color fondo;
		Color acento;
		String titulo;
		String clave = tipo == null ? "simple" : tipo.toLowerCase();

		if ("doble".equals(clave)) {
			fondo = new Color(210, 230, 245);
			acento = new Color(40, 100, 150);
			titulo = "Doble";
		} else if ("suite".equals(clave)) {
			fondo = new Color(235, 220, 190);
			acento = new Color(140, 100, 40);
			titulo = "Suite";
		} else {
			fondo = new Color(220, 235, 220);
			acento = new Color(50, 120, 70);
			titulo = "Simple";
		}

		g.setColor(fondo);
		g.fillRect(0, 0, ancho, alto);
		g.setColor(acento);
		g.drawRect(1, 1, ancho - 3, alto - 3);

		g.fillRect(25, alto / 2 - 5, ancho - 50, 30);
		g.setColor(Color.WHITE);
		g.fillRect(30, alto / 2 - 15, 25, 12);
		if ("doble".equals(clave) || "suite".equals(clave)) {
			g.fillRect(ancho - 55, alto / 2 - 15, 25, 12);
		}

		g.setColor(acento.darker());
		g.setFont(new Font("SansSerif", Font.BOLD, 16));
		g.drawString(titulo, 20, 28);

		g.dispose();
		return imagen;
	}

	private static void aplicarAntialias(Graphics2D g) {
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
	}

}
