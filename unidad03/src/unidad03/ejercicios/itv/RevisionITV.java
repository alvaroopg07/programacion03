package unidad03.ejercicios.itv;

import java.time.LocalDate;

public class RevisionITV {
	public static final Double TARIFA_BASE = 45.00;
	public static final Double RECARGO_EMISIONES = 12.00;
	public static final Double DESCUENTO_ELECTRICO = 0.25;
	private String codigoInforme;
	private Vehiculo vehiculo;
	private LocalDate fechaInspeccion;
	private Boolean favorable;

	public RevisionITV() {

	}

	public RevisionITV(String codigoInforme, Vehiculo vehiculo, LocalDate fechaInspeccion, Boolean favorable) {
		setCodigoInforme(codigoInforme);
		setVehiculo(vehiculo);
		setFechaInspeccion(fechaInspeccion);
		setFavorable(favorable);

	}

	public String getCodigoInforme() {
		return codigoInforme;
	}

	public void setCodigoInforme(String codigoInforme) {
		if (codigoInforme == null || codigoInforme.isEmpty()) {
			throw new IllegalArgumentException("No puede ser null ni estar vacio");
		}
		if (codigoInforme.trim().toUpperCase().length() != 9) {
			throw new IllegalArgumentException("El codigo debe tener 9 caracteres");
		}
		if (!codigoInforme.trim().toUpperCase().startsWith("ITV-")
				|| !codigoInforme.trim().toUpperCase().endsWith("-OK")
				|| !codigoInforme.trim().toUpperCase().endsWith("-KO")) {
			throw new IllegalArgumentException("El codigo debe empezar por ITV- y terminar por -OK o -KO");
		}
		this.codigoInforme = codigoInforme;
	}

	public Vehiculo getVehiculo() {
		return vehiculo;
	}

	public void setVehiculo(Vehiculo vehiculo) {
		if (vehiculo == null) {
			throw new IllegalArgumentException("El vehiculo no puede ser null");
		}
		this.vehiculo = vehiculo;
	}

	public LocalDate getFechaInspeccion() {
		return fechaInspeccion;
	}

	public void setFechaInspeccion(LocalDate fechaInspeccion) {
		if (fechaInspeccion == null || fechaInspeccion.isAfter(LocalDate.now())
				|| fechaInspeccion.isBefore(this.getVehiculo().getFechaMatriculacion())) {
			throw new IllegalArgumentException(
					"La fecha de inspecion o puede ser null, no puede ser posterior a hoy ni anterior a la fecha de matriculación del vehículo asociado");
		}
		this.fechaInspeccion = fechaInspeccion;
	}

	public Boolean getFavorable() {
		return favorable;
	}

	public void setFavorable(Boolean favorable) {
		if (favorable == null) {
			throw new IllegalArgumentException("no puede ser null");
		}
		this.favorable = favorable;
	}

	public Double calcularCosteInspeccion() {
		if (this.vehiculo == null) {
			throw new IllegalArgumentException("No se puede calcular el coste sin un vehículo asociado");
		}

		double coste = TARIFA_BASE;
		Combustible combustible = this.vehiculo.getCombustible();

		if (combustible != null) {
			switch (combustible) {
			case DIESEL:
				coste += RECARGO_EMISIONES;
				break;
			case ELECTRICO:
				coste -= TARIFA_BASE * DESCUENTO_ELECTRICO;
				break;
			default:
				break;
			}
		}

		return coste;
	}

	public LocalDate calcularProximaITV() {
		if (this.fechaInspeccion == null || this.favorable == null) {
			throw new IllegalArgumentException("Faltan datos de la inspección para calcular la próxima ITV");
		}

		if (!this.favorable) {
			return this.fechaInspeccion.plusMonths(2);
		}

		if (this.vehiculo == null || this.vehiculo.getFechaMatriculacion() == null) {
			throw new IllegalArgumentException("No se puede calcular la próxima ITV sin la fecha de matriculación del vehículo");
		}

		LocalDate fechaMatriculacion = this.vehiculo.getFechaMatriculacion();
		if (fechaMatriculacion.plusYears(10).isBefore(this.fechaInspeccion)) {
			return this.fechaInspeccion.plusYears(1);
		}

		return this.fechaInspeccion.plusYears(2);
	}

	@Override
	public String toString() {
		return "RevisionITV [codigoInforme=" + codigoInforme + ", vehiculo=" + vehiculo + ", fechaInspeccion="
				+ fechaInspeccion + ", favorable=" + favorable + "]";
	}

}
