package unidad03.ejercicios.repasoExamen;

import java.time.LocalDate;

public class Socio {

	private String numSocio;
	private String nombre;
	private Boolean socioAbonado;
	private LocalDate fechaNacimiento;
	
	public Socio() {
		
	}
	
	public Socio (String numSocio,String nombre, Boolean socioAbonado,LocalDate fechaNacimiento) {
		setNumSocio(numSocio);
		setNombre(nombre);
		setSocioAbonado(socioAbonado);
		setFechaNacimiento(fechaNacimiento);
		
	}
	
	public String getNumSocio() {
		return numSocio;
	}
	public void setNumSocio(String numSocio) {
		
		this.numSocio=numSocio;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Boolean getSocioAbonado() {
		return socioAbonado;
	}

	public void setSocioAbonado(Boolean socioAbonado) {
		this.socioAbonado = socioAbonado;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	
	
	
}
