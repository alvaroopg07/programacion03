package unidad03.ejercicios.repasoExamen2;

import java.time.LocalDate;

public class AlquilerCoche {

	public static final Double CUOTA_DIARIA = 45.00;
	public static final Double SEGURO_NOVEL = 15.00;

	private String refContrato;
	private Conductor conductor;
	private LocalDate fechaInicio;
	private Integer diasAlquiler;
	private EstadoAlquiler estado;

	public AlquilerCoche() {
		setEstado("RESERVADO");
	}

	public AlquilerCoche(String refContrato, Conductor conductor, LocalDate fechaInicio, Integer diasAlquiler) {
		setRefContrato(refContrato);
		setConductor(conductor);
		setFechaInicio(fechaInicio);
		setDiasAlquiler(diasAlquiler);
		setEstado("RESERVADO");
	}

	public String getRefContrato() {
		return refContrato;
	}

	public void setRefContrato(String refContrato) {
		if (refContrato == null) {
			throw new IllegalArgumentException("La referencia del contrato no puede ser null");
		}
		String contratoLimpio = refContrato.trim().toUpperCase();

		if (contratoLimpio.length() != 8) {
			throw new IllegalArgumentException("Debe tener exactamente 8 caracteres");
		}
		if (!contratoLimpio.startsWith("ALQ-")) {
			throw new IllegalArgumentException("Debe empezar por ALQ-");
		}
		this.refContrato = contratoLimpio;
	}

	public Conductor getConductor() {
		return conductor;
	}

	public void setConductor(Conductor conductor) {
		if (conductor == null) {
			throw new IllegalArgumentException("El conductor no puede ser null");
		}
		if (conductor.getFechaCarnet() == null || conductor.getFechaCarnet().isAfter(LocalDate.now().minusYears(2))) {
			throw new IllegalArgumentException("El conductor debe tener al menos 2 años de carnet");
		}

		this.conductor = conductor;
	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		if (fechaInicio == null) {
			throw new IllegalArgumentException("La fecha de inicio no puede ser null");
		}
		if (fechaInicio.isBefore(LocalDate.now()) || fechaInicio.isAfter(LocalDate.now().plusMonths(6))) {
			throw new IllegalArgumentException("La fecha de inicio debe estar entre hoy y dentro de 6 meses");
		}

		this.fechaInicio = fechaInicio;
	}

	public Integer getDiasAlquiler() {
		return diasAlquiler;
	}

	public void setDiasAlquiler(Integer diasAlquiler) {
		if (EstadoAlquiler.DEVUELTO.equals(this.estado)) {
			throw new IllegalArgumentException("No se pueden modificar los días de un alquiler ya devuelto");
		}
		if (diasAlquiler == null) {
			throw new IllegalArgumentException("Los días de alquiler no pueden ser null");
		}
		if (diasAlquiler < 1 || diasAlquiler > 15) {
			throw new IllegalArgumentException("Los días de alquiler deben estar entre 1 y 15");
		}

		this.diasAlquiler = diasAlquiler;
	}

	public EstadoAlquiler getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		if (estado == null) {
			throw new IllegalArgumentException("El estado no puede ser null");
		}
		this.estado = EstadoAlquiler.valueOf(estado.trim().toUpperCase());
	}

	public void cerrarAlquiler() {
		if (EstadoAlquiler.DEVUELTO.equals(this.estado)) {
			throw new IllegalArgumentException("El alquiler ya se encuentra en estado DEVUELTO");
		}
		this.estado = EstadoAlquiler.DEVUELTO;
	}

	public Double calcularCosteTotal() {
		Double total = diasAlquiler * CUOTA_DIARIA;

		if (Boolean.TRUE.equals(conductor.getClienteFrecuente())) {
			total = total * 0.80; // 20% de descuento
		}
		if (!conductor.getCodCliente().endsWith("ES")) {
			total = total + SEGURO_NOVEL;
		}

		return total;
	}

	@Override
	public String toString() {
		return "Contrato: " + refContrato + 
			   " | Conductor: " + conductor + 
			   " | Estado: " + estado + 
			   " | Días: " + diasAlquiler + 
			   " | Coste Total: " + calcularCosteTotal() + " €";
	}
}