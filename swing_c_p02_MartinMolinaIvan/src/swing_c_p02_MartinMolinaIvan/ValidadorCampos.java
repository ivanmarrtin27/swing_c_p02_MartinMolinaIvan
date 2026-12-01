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

/**
 * Utilidades de validacion de campos del formulario de reserva.
 *
 * @author Iván Martín Molina
 */
public class ValidadorCampos {

	/** Formato de fecha dd/MM/yyyy. */
	public static final SimpleDateFormat FORMATO_FECHA = new SimpleDateFormat("dd/MM/yyyy");

	private static final Border BORDE_CORRECTO = BorderFactory.createLineBorder(new Color(0, 128, 0), 2);
	private static final Border BORDE_ERROR = BorderFactory.createLineBorder(Color.RED, 2);
	private static final Border BORDE_NEUTRO = BorderFactory.createLineBorder(Color.GRAY, 1);

	static {
		FORMATO_FECHA.setLenient(false);
	}

	private ValidadorCampos() {
	}

	/**
	 * Aplica borde verde o rojo segun el resultado de la validacion.
	 *
	 * @param componente componente a marcar
	 * @param correcto   true si es valido
	 */
	public static void marcarBorde(JComponent componente, boolean correcto) {
		componente.setBorder(correcto ? BORDE_CORRECTO : BORDE_ERROR);
	}

	/**
	 * Restaura el borde neutro del componente.
	 *
	 * @param componente componente a restaurar
	 */
	public static void bordeNeutro(JComponent componente) {
		componente.setBorder(BORDE_NEUTRO);
	}

	/**
	 * Valida que el texto no este vacio.
	 *
	 * @param campo campo de texto
	 * @return true si no esta vacio
	 */
	public static boolean validarNoVacio(JTextField campo) {
		boolean correcto = campo.getText() != null && !campo.getText().trim().isEmpty();
		marcarBorde(campo, correcto);
		return correcto;
	}

	/**
	 * Valida un telefono de exactamente 9 digitos.
	 *
	 * @param campo campo de telefono
	 * @return true si es correcto
	 */
	public static boolean validarTelefono(JTextField campo) {
		String texto = campo.getText() == null ? "" : campo.getText().trim().replace("_", "");
		boolean correcto = texto.matches("[0-9]{9}");
		marcarBorde(campo, correcto);
		return correcto;
	}

	/**
	 * Valida un DNI con 8 digitos y una letra.
	 *
	 * @param campo campo de DNI
	 * @return true si es correcto
	 */
	public static boolean validarDni(JTextField campo) {
		String texto = campo.getText() == null ? "" : campo.getText().trim();
		boolean correcto = texto.matches("\\d{8}[A-Za-z]");
		marcarBorde(campo, correcto);
		return correcto;
	}

	/**
	 * Valida la fecha de entrada: formato correcto y mayor o igual que hoy.
	 *
	 * @param campo campo de fecha de entrada
	 * @return true si es correcta
	 */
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

	/**
	 * Valida la fecha de salida: formato correcto y estrictamente posterior a la entrada.
	 *
	 * @param campoSalida  campo de fecha de salida
	 * @param campoEntrada campo de fecha de entrada
	 * @return true si es correcta
	 */
	public static boolean validarFechaSalida(JTextField campoSalida, JTextField campoEntrada) {
		Date salida = parsearFecha(campoSalida.getText());
		Date entrada = parsearFecha(campoEntrada.getText());
		boolean correcto = salida != null && entrada != null && salida.after(entrada);
		marcarBorde(campoSalida, correcto);
		return correcto;
	}

	/**
	 * Valida que el valor del spinner este entre minimo y maximo inclusive.
	 *
	 * @param spinner spinner a validar
	 * @param minimo  valor minimo
	 * @param maximo  valor maximo
	 * @return true si esta en rango
	 */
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

	/**
	 * Calcula el numero de noches entre dos fechas en formato dd/MM/yyyy.
	 *
	 * @param textoEntrada fecha de entrada
	 * @param textoSalida  fecha de salida
	 * @return noches o -1 si no se pueden calcular
	 */
	public static int calcularNoches(String textoEntrada, String textoSalida) {
		Date entrada = parsearFecha(textoEntrada);
		Date salida = parsearFecha(textoSalida);
		if (entrada == null || salida == null || !salida.after(entrada)) {
			return -1;
		}
		long milis = salida.getTime() - entrada.getTime();
		return (int) (milis / (1000L * 60L * 60L * 24L));
	}

	/**
	 * Devuelve la fecha de hoy formateada.
	 *
	 * @return fecha actual dd/MM/yyyy
	 */
	public static String fechaHoy() {
		return FORMATO_FECHA.format(new Date());
	}

	/**
	 * Devuelve la fecha de manana formateada.
	 *
	 * @return fecha de manana dd/MM/yyyy
	 */
	public static String fechaManana() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, 1);
		return FORMATO_FECHA.format(cal.getTime());
	}

	/**
	 * Devuelve el texto del extra segun la edad del nino.
	 *
	 * @param edad edad entre 0 y 14
	 * @return descripcion del extra
	 */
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

	/**
	 * Interpreta una fecha en formato dd/MM/yyyy.
	 *
	 * @param texto texto de la fecha
	 * @return Date o null si no es valida
	 */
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

	/**
	 * Trunca una fecha al dia (sin hora).
	 *
	 * @param fecha fecha original
	 * @return fecha truncada
	 */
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
