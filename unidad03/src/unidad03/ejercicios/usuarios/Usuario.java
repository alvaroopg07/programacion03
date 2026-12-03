package unidad03.ejercicios.usuarios;

public class Usuario {

	private String username;
	private String email;
	private String password;
	private RolUsuario rol;
	private Boolean activo;

	public Usuario() {
		setActivo(true);

	}

	public Usuario(String username, String email, String password, String rol) {
		setUsername(username);
		setEmail(email);
		setPassword(password);
		setRol(rol);
		setActivo(true);
	}

	public String getUsername() {
		return this.username;
	}

	public void setUsername(String username) {
		if (username == null || username.contains(" ") || username.length() < 4) {
			throw new IllegalArgumentException(
					"El usuario no puede ser nulo , no puede contener espacios en blanco o tener menos de 4 caracteres");
		}
		this.username = username;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		if (email == null || !email.contains("@") || !email.contains(".")) {
			throw new IllegalArgumentException("El email no puede ser null , debe contener @ y un .");
		}
		this.email = email;
	}

	public String getPassword() {
		return this.password;
	}

	public void setPassword(String password) {
		if (password == null || !validadorPassword(password)) {
			throw new IllegalArgumentException("La contraseña no es valida");
		}
		this.password = password;
	}

	public RolUsuario getRol() {
		return this.rol;
	}

	public void setRol(String rol) {
		this.rol = RolUsuario.valueOf(rol);
	}

	public Boolean getActivo() {
		return this.activo;
	}

	public void setActivo(Boolean activo) {
		if (activo == null) {
			throw new IllegalArgumentException("El campo Activo no puede ser null");

		}
		this.activo = activo;
	}

	public static boolean validadorPassword(String password) {
		boolean valida = false;

		int mayus = 0;
		int minus = 0;
		int numeros = 0;
		int especiales = 0;

		for (int i = 0; i < password.length(); i++) {
			String c = password.substring(i, i + 1);

			if (c.matches("[a-z]")) {
				minus++;
			} else if (c.matches("[A-Z]")) {
				mayus++;
			} else if (c.matches("[0-9]")) {
				numeros++;
			} else if (c.matches("[@#*%&/]")) {
				especiales++;
			}

		}

		if (mayus > 0 && minus > 0 && numeros > 0 && especiales > 0 && password.length() > 7) {
			valida = true;
		}

		return valida;
	}

	public void cambiarPassword(String passwordActual, String passwordNueva) {
		if (!this.password.equals(passwordActual)) {
			throw new IllegalArgumentException("Las contraseñas no coinciden");
		}

		setPassword(passwordNueva);
	}

	private String passwordOculta() {
		String passOculta = "";

		for (int i = 0; i < this.password.length(); i++) {
			passOculta = passOculta + "*";
		}
		return passOculta;
	}

	@Override
	public String toString() {
		return String.format("Usuario [ username = %s , passwordo = %s, email = %s, rol = %s , activo = %b ]", this.username,this.passwordOculta(),this.email,this.rol.toString(),this.activo);
	}

}
