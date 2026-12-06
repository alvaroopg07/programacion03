package unidad03.ejercicios.tarjetas;

public class Titular {

	private String dni;
	private String nombreCompleto;
	private Integer puntosFidelidad;
	private Boolean bloqueado;

	public Titular() {
		setPuntosFidelidad(0);
		setBloqueado(false);
	}

	public Titular(String dni, String nombreCompleto) {
		setDni(dni);
		setNombreCompleto(nombreCompleto);
		setPuntosFidelidad(0);
		setBloqueado(false);
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		if (nombreCompleto== null || nombreCompleto.length()<5 || !nombreCompleto.contains(" ")) {
			throw new IllegalArgumentException("El nombre no puede ser null, tiene que tener al menos 5 caracteres y contener al menos 1 espacios");
		}
		this.nombreCompleto = nombreCompleto;
	}

	public Integer getPuntosFidelidad() {
		return puntosFidelidad;
	}

	public void setPuntosFidelidad(Integer puntosFidelidad) {
		this.puntosFidelidad = puntosFidelidad;
	}

	public Boolean getBloqueado() {
		return bloqueado;
	}

	public void setBloqueado(Boolean bloqueado) {
		this.bloqueado = bloqueado;
	}
	
	public void sumarPuntos (Integer puntos) {
		if (puntos != null && puntos > 0 && this.bloqueado != null && !this.bloqueado) {
			this.puntosFidelidad += puntos;
		}
	}
	
	public void canjearPuntos(Integer puntos) {
		if (puntos == null || puntos <= 0) {
			throw new IllegalArgumentException("Los puntos a canjear deben ser mayores que 0");
		}
		if (this.puntosFidelidad < puntos) {
			throw new IllegalArgumentException("No tienes puntos suficientes");
		}
		if (this.bloqueado != null && !this.bloqueado) {
			this.puntosFidelidad -= puntos;
		}
	}
	
	
}
