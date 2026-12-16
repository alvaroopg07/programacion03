package unidad03.ejercicios.repasoExamen;

import java.time.LocalDate;

public class MainReserva {

	public static void main(String[] args) {

Socio s1= new Socio("SOC-15FED", "Carlos Gomez", true, LocalDate.of(2040, 8, 20));
ReservaPista r1 = new ReservaPista("res-2026",s1,LocalDate.now(),2);

r1.completarReserva();
System.out.println(r1);

try {
	r1.setHoras(3);
} catch (IllegalArgumentException ex) {
System.out.println("Error"+ ex.getMessage());
}
	}

}
