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
		if (!validarDni(dni)) {
			throw new IllegalArgumentException("El dni introducido no es valido");
		}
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
	
	private boolean validarDni (String dni) {
		
		if (dni.length() != 9 ) {
			throw new IllegalArgumentException("El dni debe tener 9 caracteres");
		}
		
		Boolean	valido= false;
		Integer dniInt = Integer.valueOf(dni.substring(0,8));
		String letra = dni.substring(8,9);

		switch (dniInt % 23) {
		case 0 -> valido = letra.equalsIgnoreCase("T");
		case 1 -> valido = letra.equalsIgnoreCase("R");
		case 2 -> valido = letra.equalsIgnoreCase("W");
		case 3 -> valido = letra.equalsIgnoreCase("A");
		case 4 -> valido = letra.equalsIgnoreCase("G");
		case 5 -> valido = letra.equalsIgnoreCase("M");
		case 6 -> valido = letra.equalsIgnoreCase("Y");
		case 7 -> valido = letra.equalsIgnoreCase("F");
		case 8 -> valido = letra.equalsIgnoreCase("P");
		case 9 -> valido = letra.equalsIgnoreCase("D");
		case 10 -> valido = letra.equalsIgnoreCase("X");
		case 11 -> valido = letra.equalsIgnoreCase("B");
		case 12 -> valido = letra.equalsIgnoreCase("N");
		case 13 -> valido = letra.equalsIgnoreCase("J");
		case 14 -> valido = letra.equalsIgnoreCase("Z");
		case 15 -> valido = letra.equalsIgnoreCase("S");
		case 16 -> valido = letra.equalsIgnoreCase("U");
		case 17 -> valido = letra.equalsIgnoreCase("V");
		case 18 -> valido = letra.equalsIgnoreCase("H");
		case 19 -> valido = letra.equalsIgnoreCase("L");
		case 20 -> valido = letra.equalsIgnoreCase("C");
		case 21 -> valido = letra.equalsIgnoreCase("K");
		case 22 -> valido = letra.equalsIgnoreCase("E");
		default -> System.out.println("Error. Esto no puede pasar en la vida. ");
	}
	return valido;
	
	}

	@Override
	public String toString() {
		return "Titular [dni=" + dni + ", nombreCompleto=" + nombreCompleto + ", puntosFidelidad=" + puntosFidelidad
				+ ", bloqueado=" + bloqueado + "]";
	}
	
	
}
