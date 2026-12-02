package unidad03.ejercicios.ejercicioFinal;

public class Main {

	public static void main(String[] args) {

		Producto p1= new Producto(12L,"Coca-Cola", 1.00,30);
		p1.aplicarDescuento(0.2);
		p1.vender(1);
		System.out.println(p1);
		
		try {
			p1.setPrecio(-1.0);
		} catch (IllegalArgumentException ex) {
System.out.println(ex.getMessage());
		}
		
	
		
	}

}
