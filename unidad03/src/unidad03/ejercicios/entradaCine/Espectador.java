package unidad03.ejercicios.entradaCine;

public class Espectador {

	private String alias;
	private String codigoCarnet;
	private Integer edad;
	private Boolean esEstudiante;

	public Espectador() {

	}

	public Espectador(String alias, String codigoCarnet, Integer edad, Boolean esEstudiante) {
		setAlias(alias);
		setCodigoCarnet(codigoCarnet);
		setEdad(edad);
		setEsEstudiante(esEstudiante);
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		if (alias == null || alias.isBlank()) {
			throw new IllegalArgumentException("El alias no puede ser null ni estar en blanco.");
		}
		String limpio = alias.trim();
		if (limpio.length() < 4 || limpio.length() > 15) {
			throw new IllegalArgumentException("El alias debe tener entre 4 y 15 caracteres.");
		}
		this.alias = limpio;
	}

	public String getCodigoCarnet() {
		return codigoCarnet;
	}

	public void setCodigoCarnet(String codigoCarnet) {
		if (codigoCarnet == null || codigoCarnet.isBlank()) {
			this.codigoCarnet = null;
			return;
		}

		String limpio = codigoCarnet.trim().toUpperCase();

		if (limpio.length() != 7) {
			throw new IllegalArgumentException("El código de carnet debe tener exactamente 7 caracteres.");
		}

		if (!limpio.startsWith("JOV-") && !limpio.startsWith("SEN-")) {
			throw new IllegalArgumentException("El código de carnet debe empezar por \"JOV-\" o \"SEN-\".");
		}

		try {
			Integer.parseInt(limpio.substring(4));
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException(
					"Los 3 últimos caracteres del código de carnet deben ser un número entero válido.", e);
		}

		this.codigoCarnet = limpio;
	}

	public Integer getEdad() {
		return edad;
	}

	public void setEdad(Integer edad) {
		if (edad == null || edad < 0 || edad > 120) {
			throw new IllegalArgumentException("La edad debe estar entre 0 y 120.");
		}
		this.edad = edad;
	}

	public Boolean getEsEstudiante() {
		return esEstudiante;
	}

	public void setEsEstudiante(Boolean esEstudiante) {
		if (esEstudiante == null) {
			throw new IllegalArgumentException("Este campo no puede ser null");
		}
		this.esEstudiante = esEstudiante;
	}

}
