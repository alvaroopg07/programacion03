package unidad03.ejercicios.hotel;

import java.time.LocalDate;

public class MainHotel {

	public static void main(String[] args) {

		System.out.println("=== RESERVA VÁLIDA ===");

		try {

			Huesped huesped = new Huesped("CLI-100PT", "Marta Silva", "GOLD", null);

			LocalDate entrada = LocalDate.now().plusDays(10);

			ReservaHotel reserva = new ReservaHotel("RES-2026", huesped, entrada, 4);

			System.out.println("Localizador: " + reserva.getLocalizador());

			System.out.println("Fecha de entrada: " + reserva.getFechaEntrada());

			System.out.println("Fecha de salida: " + reserva.getFechaSalida());

			System.out.println("Importe total: " + reserva.calcularImporteTotal() + " €");

		} catch (IllegalArgumentException ex) {

			System.out.println("Error inesperado: " + ex.getMessage());

		}

		System.out.println("\n=== CÓDIGO DE CLIENTE INCORRECTO ===");

		try {

			Huesped huespedMalo = new Huesped("ABC-200", "Luis Pérez", "GOLD", null);

			System.out.println("No se lanzó excepción (revisar la clase Huesped): " + huespedMalo);

		} catch (IllegalArgumentException ex) {

			System.out.println("Error controlado: " + ex.getMessage());

		}

		System.out.println("\n=== LOCALIZADOR CON LETRAS ===");

		try {

			Huesped huesped = new Huesped("CLI-101", "Ana López", "PLATINUM", null);

			ReservaHotel r = new ReservaHotel("RES-ABCD", huesped, LocalDate.now().plusDays(10), 3);

			System.out.println("No se lanzó excepción (revisar): " + r.getLocalizador());

		} catch (IllegalArgumentException ex) {

			System.out.println("Error controlado: " + ex.getMessage());

		}

		System.out.println("\n=== FECHA DE ENTRADA PASADA ===");

		try {

			Huesped huesped = new Huesped("CLI-102", "Pedro Ruiz", "GOLD", null);

			ReservaHotel r = new ReservaHotel("RES-2026", huesped, LocalDate.now().minusDays(1), 3);

			System.out.println("No se lanzó excepción (revisar): " + r.getFechaEntrada());

		} catch (IllegalArgumentException ex) {

			System.out.println("Error controlado: " + ex.getMessage());

		}

	}

}