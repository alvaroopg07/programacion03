package unidad03.ejercicios.itv;

import java.time.LocalDate;

public class Vehiculo {

	private String matricula;
	private Combustible combustible;
	private LocalDate fechaMatriculacion;
	private Integer kilometros;

	public Vehiculo() {

	}

	public Vehiculo(String matricula, String combustible, LocalDate fechaMatriculacion, Integer kilometros) {
		setMatricula(matricula);
		setCombustible(combustible);
		setFechaMatriculacion(fechaMatriculacion);
		setKilometros(kilometros);
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		if (validarMatricula(matricula)) {
			throw new IllegalArgumentException("La matricula no es valida");
		}
		this.matricula = matricula;
	}

	public Combustible getCombustible() {
		return combustible;
	}

	public void setCombustible(String combustible) {
		this.combustible = Combustible.valueOf(combustible);
	}

	public LocalDate getFechaMatriculacion() {
		return fechaMatriculacion;
	}

	public void setFechaMatriculacion(LocalDate fechaMatriculacion) {
		if (fechaMatriculacion == null || fechaMatriculacion.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("La fecha no puede ser null ni posterior a la fecha actual");

		}
		this.fechaMatriculacion = fechaMatriculacion;
	}

	public Integer getKilometros() {
		return kilometros;
	}

	public void setKilometros(Integer kilometros) {
		if (kilometros == null || kilometros < 0) {
			throw new IllegalArgumentException("Los Kilometros no pueden ser null o menor que 0");
		}
		this.kilometros = kilometros;
	}

	private boolean validarMatricula(String Matricula) {
		if (matricula == null || matricula.isBlank()) {
			throw new IllegalArgumentException("La matrícula no puede ser nula ni tener espacios en blanco. ");
		}
		if (matricula.trim().toUpperCase().length() != 8) {
			throw new IllegalArgumentException("La matrícula debe tener exactamente 8 caracteres.");
		}
		if (!matricula.trim().toUpperCase().substring(4, 5).equals("-")) {
			throw new IllegalArgumentException("La matrícula no lleva guión. ");
		}

		try {
			Integer.parseInt(matricula.trim().toUpperCase().substring(0, 4));
		} catch (NumberFormatException ex) {
			throw new IllegalArgumentException("La matrícula debe empezar por 4 dígitos. ");
		}
		return true;
	}

	@Override
	public String toString() {
		return "Vehiculo [matricula=" + matricula + ", combustible=" + combustible + ", fechaMatriculacion="
				+ fechaMatriculacion + ", kilometros=" + kilometros + "]";
	}

}
