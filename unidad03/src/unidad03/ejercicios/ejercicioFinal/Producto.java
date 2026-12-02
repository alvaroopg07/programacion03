package unidad03.ejercicios.ejercicioFinal;

public class Producto {

	private Long id;
	private String nombre;
	private Double precio;
	private Integer stock;

	public Producto() {

	}

	public Producto(Long id, String nombre, Double precio, Integer stock) {
		setId(id);
		setNombre(nombre);
		setPrecio(precio);
		setStock(stock);
	}

	public Long getId() {

		return id;
	}

	public void setId(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("El id no puede ser null ni menor o igual que 0.");
		}
		this.id = id;
	}

	public String getNombre() {

		return nombre;
	}

	public void setNombre(String nombre) {
		if (nombre == null || nombre.trim().length() < 2) {
			throw new IllegalArgumentException(
					"El nombre no puede ser null, estar vacío ni tener menos de 2 caracteres.");
		}
		this.nombre = nombre;
	}

	public Double getPrecio() {

		return precio;
	}

	public void setPrecio(Double precio) {
		if (precio == null || precio <= 0.0) {
			throw new IllegalArgumentException("El precio no puede ser null ni menor o igual que 0.0.");
		}
		this.precio = precio;
	}

	public Integer getStock() {

		return stock;
	}

	public void setStock(Integer stock) {
		if (stock != null && stock < 0) {
			throw new IllegalArgumentException("El stock no puede ser negativo.");
		}
		this.stock = stock;
	}

	public void aplicarDescuento(Double porcentaje) {
		if (porcentaje == null || porcentaje< 0.1 || porcentaje > 0.9) {
			throw new IllegalArgumentException("El porcentaje debe situarse entre 0.1 y 0.9.");

		}
		this.precio = this.precio*(1-porcentaje);
	}
	public void vender(Integer cantidad) {
		if (cantidad == null || cantidad<= 0 || this.stock == null || cantidad > this.stock) {
			throw new IllegalArgumentException("La cantidad no puede ser nula o negativa, el stock no esta contabilizado o no hay suficiente stock.");

		}
		this.stock -= cantidad;
		
	}

	@Override
	public String toString() {
		return "Producto [id=" + id + ", nombre=" + nombre + ", precio=" + precio +  ", stock=" + stock + "]";
	}
}
