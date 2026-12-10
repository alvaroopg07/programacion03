package unidad03.ejercicios.itv;

import java.time.LocalDate;

public class Main {

	public static void main(String[] args) {

	LocalDate fecha = LocalDate.now();
		
		Vehiculo v1 = new Vehiculo("1234-ABC", "DIESEL", fecha.minusYears(12), 600000);
		
		RevisionITV itv1 = new RevisionITV("ITV-23-OK", v1, fecha, true);
		
		System.out.printf("El coste de la ITV es %.2f € \n", itv1.calcularCosteInspeccion());
		System.out.printf("La próxima ITV es %s \n", itv1.calcularProximaITV().toString());
		
		try {
			v1.setMatricula("1234*ABC");
		}
		catch(IllegalArgumentException ex) {
			System.out.println("Error: " + ex.getMessage());
		}
		
		try {
			itv1.setFechaInspeccion(fecha.minusYears(13));
		}
		catch(IllegalArgumentException ex) {
			System.out.println("Error: " + ex.getMessage());
		}
		
		try {
			itv1.setCodigoInforme("fjhdskjfhkjsdfhjk");
		}
		catch(IllegalArgumentException ex) {
			System.out.println("Error: " + ex.getMessage());
		}
		
	}

}
