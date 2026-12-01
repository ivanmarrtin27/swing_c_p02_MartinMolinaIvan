package swing_c_p02_MartinMolinaIvan;

/**
 * Modelo de datos de una reserva de hotel.
 *
 * @author Iván Martín Molina
 */
public class ModeloReserva {

	private String nombre;
	private String apellidos;
	private String dni;
	private String telefono;
	private String tipoHabitacion;
	private String fechaEntrada;
	private String fechaSalida;
	private int numNoches;
	private int numHabitaciones;
	private boolean ninos;
	private int edadNinos;
	private String extras;
	private int preferenciaPlanta;
	private double importe;

	/**
	 * Crea un modelo vacio con valores por defecto.
	 */
	public ModeloReserva() {
		nombre = "";
		apellidos = "";
		dni = "";
		telefono = "";
		tipoHabitacion = "Simple";
		fechaEntrada = "";
		fechaSalida = "";
		numNoches = 1;
		numHabitaciones = 1;
		ninos = false;
		edadNinos = 0;
		extras = "";
		preferenciaPlanta = 1;
		importe = 0.0;
	}

	/**
	 * @return nombre del cliente
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @param nombre nombre del cliente
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * @return apellidos del cliente
	 */
	public String getApellidos() {
		return apellidos;
	}

	/**
	 * @param apellidos apellidos del cliente
	 */
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	/**
	 * @return DNI del cliente
	 */
	public String getDni() {
		return dni;
	}

	/**
	 * @param dni DNI del cliente
	 */
	public void setDni(String dni) {
		this.dni = dni;
	}

	/**
	 * @return telefono del cliente
	 */
	public String getTelefono() {
		return telefono;
	}

	/**
	 * @param telefono telefono del cliente
	 */
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	/**
	 * @return tipo de habitacion
	 */
	public String getTipoHabitacion() {
		return tipoHabitacion;
	}

	/**
	 * @param tipoHabitacion tipo de habitacion
	 */
	public void setTipoHabitacion(String tipoHabitacion) {
		this.tipoHabitacion = tipoHabitacion;
	}

	/**
	 * @return fecha de entrada
	 */
	public String getFechaEntrada() {
		return fechaEntrada;
	}

	/**
	 * @param fechaEntrada fecha de entrada
	 */
	public void setFechaEntrada(String fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}

	/**
	 * @return fecha de salida
	 */
	public String getFechaSalida() {
		return fechaSalida;
	}

	/**
	 * @param fechaSalida fecha de salida
	 */
	public void setFechaSalida(String fechaSalida) {
		this.fechaSalida = fechaSalida;
	}

	/**
	 * @return numero de noches
	 */
	public int getNumNoches() {
		return numNoches;
	}

	/**
	 * @param numNoches numero de noches
	 */
	public void setNumNoches(int numNoches) {
		this.numNoches = numNoches;
	}

	/**
	 * @return numero de habitaciones
	 */
	public int getNumHabitaciones() {
		return numHabitaciones;
	}

	/**
	 * @param numHabitaciones numero de habitaciones
	 */
	public void setNumHabitaciones(int numHabitaciones) {
		this.numHabitaciones = numHabitaciones;
	}

	/**
	 * @return true si viajan ninos
	 */
	public boolean isNinos() {
		return ninos;
	}

	/**
	 * @param ninos true si viajan ninos
	 */
	public void setNinos(boolean ninos) {
		this.ninos = ninos;
	}

	/**
	 * @return edad de los ninos
	 */
	public int getEdadNinos() {
		return edadNinos;
	}

	/**
	 * @param edadNinos edad de los ninos
	 */
	public void setEdadNinos(int edadNinos) {
		this.edadNinos = edadNinos;
	}

	/**
	 * @return descripcion de extras
	 */
	public String getExtras() {
		return extras;
	}

	/**
	 * @param extras descripcion de extras
	 */
	public void setExtras(String extras) {
		this.extras = extras;
	}

	/**
	 * @return preferencia de planta
	 */
	public int getPreferenciaPlanta() {
		return preferenciaPlanta;
	}

	/**
	 * @param preferenciaPlanta preferencia de planta
	 */
	public void setPreferenciaPlanta(int preferenciaPlanta) {
		this.preferenciaPlanta = preferenciaPlanta;
	}

	/**
	 * @return importe total de la reserva
	 */
	public double getImporte() {
		return importe;
	}

	/**
	 * @param importe importe total de la reserva
	 */
	public void setImporte(double importe) {
		this.importe = importe;
	}

	/**
	 * Devuelve la tarifa diaria segun el tipo de habitacion.
	 *
	 * @return tarifa en euros
	 */
	public double obtenerTarifa() {
		if ("Doble".equalsIgnoreCase(tipoHabitacion)) {
			return 75.0;
		}
		if ("Suite".equalsIgnoreCase(tipoHabitacion)) {
			return 125.0;
		}
		return 50.0;
	}

	/**
	 * Calcula el importe total: (tarifa * nHabitaciones + suplemento) * nNoches.
	 * El suplemento por ninos es de 20 euros por noche cuando hay ninos.
	 *
	 * @return importe calculado
	 */
	public double calcularImporte() {
		double suplemento = ninos ? 20.0 : 0.0;
		importe = (obtenerTarifa() * numHabitaciones + suplemento) * numNoches;
		return importe;
	}

}
