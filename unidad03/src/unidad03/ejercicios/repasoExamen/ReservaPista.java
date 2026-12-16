package unidad03.ejercicios.repasoExamen;

import java.time.LocalDate;

public class ReservaPista {

	public static final Double TARIFA_HORA = 12.00;
	public static final Double SUPLEMENTO_LUZ = 4.00;

	private String codigoReserva;
	private Socio socio;
	private LocalDate fechaReserva;
	private Integer horas;
	private EstadoReserva estado;

	public ReservaPista() {
		setEstado("PENDIENTE");

	}

	public ReservaPista(String codigoReserva, Socio socio, LocalDate fechaReserva, Integer horas) {
		setCodigoReserva(codigoReserva);
		setSocio(socio);
		setFechaReserva(fechaReserva);
		setHoras(horas);
		setEstado("PENDIENTE");
	}

	public String getCodigoReserva() {

		return codigoReserva;
	}

	public void setCodigoReserva(String codigoReserva) {
		if (codigoReserva == null) {
			throw new IllegalArgumentException("El codigo de reserva no puede ser null");
		}
		String cod = codigoReserva.trim().toUpperCase();

		if (cod.length() != 8) {
			throw new IllegalArgumentException("Debe contener 8 caracteres");
		}
		if (!cod.startsWith("RES-")) {
			throw new IllegalArgumentException("Debe empezar por RES-");
		}

		this.codigoReserva = cod;
	}

	public Socio getSocio() {

		return socio;
	}

	public void setSocio(Socio socio) {
		if (socio == null) {
			throw new IllegalArgumentException("El socio no puede ser null");
		}
		if (socio.getFechaNacimiento().isAfter(LocalDate.now().minusYears(18))) {
			throw new IllegalArgumentException("El socio debe tener al menos 18 años cumplidos hoy");
		}

		this.socio = socio;
	}

	public LocalDate getFechaReserva() {

		return fechaReserva;
	}

	public void setFechaReserva(LocalDate fechaReserva) {
		if (fechaReserva == null) {
			throw new IllegalArgumentException("La fecha reserva no puede ser null");
		}
		if (!fechaReserva.isBefore(LocalDate.now())) {
			throw new IllegalArgumentException("La fecha no puede ser anterior a la fecha actual");
		}
		this.fechaReserva = fechaReserva;
	}

	public Integer getHoras() {

		return horas;
	}

	public void setHoras(Integer horas) {
		if (EstadoReserva.COMPLETADA.equals(estado)) {
			throw new IllegalArgumentException("No se puede modificar las horas");
		}
		if (horas == null) {
			throw new IllegalArgumentException("Las horas no pueden ser null");

		}
		if (horas < 1 || horas > 4) {
			throw new IllegalArgumentException("Las horas deben de estar entre 1 y 4");

		}

		this.horas = horas;
	}

	public EstadoReserva getEstado() {

		return estado;
	}

	public void setEstado(String estado) {

		this.estado = EstadoReserva.valueOf(estado);
	}

	public void completarReserva() {
		if (EstadoReserva.COMPLETADA.equals(estado)) {
			throw new IllegalArgumentException("La reserva ya se encontraba completada.");

		}
		estado = EstadoReserva.COMPLETADA;
	}

	public Double calcularImporte() {
		Double importe = horas * TARIFA_HORA;

		if (socio.getSocioAbonado() == true) {
			importe = importe * 0.75;
		}
		if (!socio.getNumSocio().endsWith("FED")) {
			importe = importe + SUPLEMENTO_LUZ;
		}

		return importe;
	}

	public String toString() {

		return String.format("ReservaPista [ codigo %s ,socio %s , estado %s, horas %d, importeFinal=%.2f€]",
				codigoReserva, socio.getNumSocio(), estado, horas, calcularImporte());
	}
}
