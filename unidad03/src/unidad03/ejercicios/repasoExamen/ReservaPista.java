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
		if (codigoReserva== null) {
			throw new IllegalArgumentException("El codigo de reserva no puede ser null");
		}
		String cod= codigoReserva.trim().toUpperCase();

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
		if (socio.) {
			
		}

		this.socio = socio;
	}

	public LocalDate getFechaReserva() {

		return fechaReserva;
	}

	public void setFechaReserva(LocalDate fechaReserva) {

		this.fechaReserva = fechaReserva;
	}

	public Integer getHoras() {

		return horas;
	}

	public void setHoras(Integer horas) {

		this.horas = horas;
	}

	public EstadoReserva getEstado() {

		return estado;
	}

	public void setEstado(String estado) {

		this.estado = EstadoReserva.valueOf(estado);
	}
}
