/**
* Proyecto: swing_c_p02_MartinMolinaIvan
* Paquete: swing_c_p02_MartinMolinaIvan
* Archivo: ModeloReserva.java
* Autor/a: Iván Martín Molina
* Fecha: 28 nov 2026 10:47:15
*
* Descripción:
* Modelo de datos de una reserva: cliente, habitación, fechas,
* extras e importe calculado.
*
* Licencia:
* Uso académico. Proyecto de Interfaces (DAM).
*/
package swing_c_p02_MartinMolinaIvan;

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

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getTipoHabitacion() {
		return tipoHabitacion;
	}

	public void setTipoHabitacion(String tipoHabitacion) {
		this.tipoHabitacion = tipoHabitacion;
	}

	public String getFechaEntrada() {
		return fechaEntrada;
	}

	public void setFechaEntrada(String fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}

	public String getFechaSalida() {
		return fechaSalida;
	}

	public void setFechaSalida(String fechaSalida) {
		this.fechaSalida = fechaSalida;
	}

	public int getNumNoches() {
		return numNoches;
	}

	public void setNumNoches(int numNoches) {
		this.numNoches = numNoches;
	}

	public int getNumHabitaciones() {
		return numHabitaciones;
	}

	public void setNumHabitaciones(int numHabitaciones) {
		this.numHabitaciones = numHabitaciones;
	}

	public boolean isNinos() {
		return ninos;
	}

	public void setNinos(boolean ninos) {
		this.ninos = ninos;
	}

	public int getEdadNinos() {
		return edadNinos;
	}

	public void setEdadNinos(int edadNinos) {
		this.edadNinos = edadNinos;
	}

	public String getExtras() {
		return extras;
	}

	public void setExtras(String extras) {
		this.extras = extras;
	}

	public int getPreferenciaPlanta() {
		return preferenciaPlanta;
	}

	public void setPreferenciaPlanta(int preferenciaPlanta) {
		this.preferenciaPlanta = preferenciaPlanta;
	}

	public double getImporte() {
		return importe;
	}

	public void setImporte(double importe) {
		this.importe = importe;
	}

	public double obtenerTarifa() {
		if ("Doble".equalsIgnoreCase(tipoHabitacion)) {
			return 75.0;
		}
		if ("Suite".equalsIgnoreCase(tipoHabitacion)) {
			return 125.0;
		}
		return 50.0;
	}

	public double calcularImporte() {
		double suplemento = ninos ? 20.0 : 0.0;
		importe = (obtenerTarifa() * numHabitaciones + suplemento) * numNoches;
		return importe;
	}

}
