/**
* Proyecto: swing_c_p02_MartinMolinaIvan
* Paquete: swing_c_p02_MartinMolinaIvan
* Archivo: ValidadorCampos.java
* Autor/a: Iván Martín Molina
* Fecha: 28 nov 2026 12:23:08
*
* Descripción:
* Utilidades para validar DNI, teléfono y fechas del formulario,
* y marcar los campos con borde verde o rojo.
*
* Licencia:
* Uso académico. Proyecto de Interfaces (DAM).
*/
package swing_c_p02_MartinMolinaIvan;

import java.awt.Color;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.border.Border;

public class ValidadorCampos {

	// formato fecha
	public static final SimpleDateFormat FORMATO_FECHA = new SimpleDateFormat("dd/MM/yyyy");

	// borde verde/rojo
	private static final Border BORDE_CORRECTO = BorderFactory.createLineBorder(new Color(0, 128, 0), 2);
	private static final Border BORDE_ERROR = BorderFactory.createLineBorder(Color.RED, 2);
	private static final Border BORDE_NEUTRO = BorderFactory.createLineBorder(Color.GRAY, 1);

	static {
		FORMATO_FECHA.setLenient(false);
	}

	private ValidadorCampos() {
	}

	public static void marcarBorde(JComponent componente, boolean correcto) {
		componente.setBorder(correcto ? BORDE_CORRECTO : BORDE_ERROR);
	}

	public static void bordeNeutro(JComponent componente) {
		componente.setBorder(BORDE_NEUTRO);
	}

	public static boolean validarNoVacio(JTextField campo) {
		boolean correcto = campo.getText() != null && !campo.getText().trim().isEmpty();
		marcarBorde(campo, correcto);
		return correcto;
	}

	public static boolean validarTelefono(JTextField campo) {
		String texto = campo.getText() == null ? "" : campo.getText().trim().replace("_", "");
		boolean correcto = texto.matches("[0-9]{9}");
		marcarBorde(campo, correcto);
		return correcto;
	}

	public static boolean validarDni(JTextField campo) {
		String texto = campo.getText() == null ? "" : campo.getText().trim();
		boolean correcto = texto.matches("\\d{8}[A-Za-z]");
		marcarBorde(campo, correcto);
		return correcto;
	}

	public static boolean validarFechaEntrada(JTextField campo) {
		Date fecha = parsearFecha(campo.getText());
		boolean correcto = false;
		if (fecha != null) {
			Date hoy = truncarDia(new Date());
			correcto = !fecha.before(hoy);
		}
		marcarBorde(campo, correcto);
		return correcto;
	}

	public static boolean validarFechaSalida(JTextField campoSalida, JTextField campoEntrada) {
		Date salida = parsearFecha(campoSalida.getText());
		Date entrada = parsearFecha(campoEntrada.getText());
		boolean correcto = salida != null && entrada != null && salida.after(entrada);
		marcarBorde(campoSalida, correcto);
		return correcto;
	}

	public static boolean validarSpinner(JSpinner spinner, int minimo, int maximo) {
		Object valor = spinner.getValue();
		boolean correcto = false;
		if (valor instanceof Number) {
			int n = ((Number) valor).intValue();
			correcto = n >= minimo && n <= maximo;
		}
		marcarBorde(spinner, correcto);
		return correcto;
	}

	public static int calcularNoches(String textoEntrada, String textoSalida) {
		Date entrada = parsearFecha(textoEntrada);
		Date salida = parsearFecha(textoSalida);
		if (entrada == null || salida == null || !salida.after(entrada)) {
			return -1;
		}
		long milis = salida.getTime() - entrada.getTime();
		return (int) (milis / (1000L * 60L * 60L * 24L));
	}

	public static String fechaHoy() {
		return FORMATO_FECHA.format(new Date());
	}

	public static String fechaManana() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, 1);
		return FORMATO_FECHA.format(cal.getTime());
	}

	public static String extraPorEdad(int edad) {
		if (edad >= 0 && edad <= 3) {
			return "Cuna";
		}
		if (edad >= 4 && edad <= 10) {
			return "Cama supletoria pequeña";
		}
		if (edad >= 11 && edad <= 14) {
			return "Cama supletoria normal";
		}
		return "";
	}

	public static Date parsearFecha(String texto) {
		if (texto == null) {
			return null;
		}
		String limpio = texto.trim().replace('_', ' ').replace(' ', '0');
		if (limpio.isEmpty() || limpio.contains("_")) {
			return null;
		}
		try {
			return FORMATO_FECHA.parse(texto.trim());
		} catch (ParseException e) {
			return null;
		}
	}

	private static Date truncarDia(Date fecha) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(fecha);
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);
		return cal.getTime();
	}

}
