package unidad03.ejercicios.tarjetas;

public class TarjetaCredito {
	
	public static final Double INTERES_MENSUAL_APLAZADO = 0.015;
	
	private String numeroTarjeta;
	private String cvv;
	private RedTarjeta red;
	private Double limiteCredito;
	private Double saldoDispuesto;
	private Titular titular;
	
	public TarjetaCredito() {
		setSaldoDispuesto(0.0);
	}
	
	public TarjetaCredito(String numeroTarjeta, String cvv, String red, Double limiteCredito, Titular titular) {
		setSaldoDispuesto(0.0);
		setNumeroTarjeta(numeroTarjeta);
		setCvv(cvv);
		setRed(red);
		setLimiteCredito(limiteCredito);
		setTitular(titular);
	}
	
	public String getNumeroTarjeta() {
		return this.numeroTarjeta;
	}
	
	public void setNumeroTarjeta(String numeroTarjeta) {
		if(numeroTarjeta.length() != 16) {
			throw new IllegalArgumentException("El número de tarjeta debe tener exactamente 16 caracteres. ");
		}
		
		this.numeroTarjeta = numeroTarjeta;
	}

	public String getCvv() {
		return cvv;
	}

	public void setCvv(String cvv) {
		if(cvv.length() != 3) {
			throw new IllegalArgumentException("El CVV debe tener exactamente 3 caracteres. ");
		}
		
		this.cvv = cvv;
	}

	public RedTarjeta getRed() {
		return red;
	}

	public void setRed(String red) {
		this.red = RedTarjeta.valueOf(red);
	}

	public Double getLimiteCredito() {
		return limiteCredito;
	}

	public void setLimiteCredito(Double limiteCredito) {
		if(limiteCredito < 500.0 || limiteCredito > 10000.0) {
			throw new IllegalArgumentException("El límite de crédito debe estar entre 500 y 10.000. ");
		}
		
		this.limiteCredito = limiteCredito;
	}

	public Double getSaldoDispuesto() {
		return saldoDispuesto;
	}

	public void setSaldoDispuesto(Double saldoDispuesto) {
		this.saldoDispuesto = saldoDispuesto;
	}

	public Titular getTitular() {
		return titular;
	}

	public void setTitular(Titular titular) {
		if(titular == null) {
			throw new IllegalArgumentException("El titular no puede ser null. ");
		}
		
		this.titular = titular;
	}
	
	public Double getCreditoDisponible() {
		return this.limiteCredito - this.saldoDispuesto;
	}
	
	public void amortizarDeuda(Double cantidad) {
		if(cantidad == null || cantidad <= 0.0) {
			throw new IllegalArgumentException("La cantidad a amortizar debe ser positiva.");
		}
		if(cantidad > this.saldoDispuesto) {
			throw new IllegalArgumentException("No puedes amortizar más deuda del saldo dispuesto.");
		}
		
		this.saldoDispuesto -= cantidad;
	}
	
	public Double realizarPago(Double importe, Integer cuotas) {
		if(this.getTitular().getBloqueado()) {
			throw new IllegalArgumentException("Operación denegada: El titular está bloqueado.");
		}
		if(importe == null || importe <= 0.0) {
			throw new IllegalArgumentException("El importe debe ser positivo.");
		}
		if(cuotas == null || cuotas < 1 || cuotas > 24) {
			throw new IllegalArgumentException("Las cuotas deben estar entre 1 y 24 meses.");
		}
		
		Double total = importe;
		
		// cuotas 5
		if(cuotas > 1) {
			for(int i=1; i<=cuotas; i++) {				
				total = total + (total*INTERES_MENSUAL_APLAZADO);
			}
		}
		if(total > this.getCreditoDisponible()) {
			throw new IllegalArgumentException("No tienes crédito suficiente.");
		}
		
		this.saldoDispuesto += total;
		
		int puntos = (int) (importe / 10);
		if(puntos > 0) {
			this.getTitular().sumarPuntos(puntos);
		}
		
		return total;
	}

	@Override
	public String toString() {
		return "TarjetaCredito [numeroTarjeta=" + numeroTarjeta + ", cvv=" + cvv + ", red=" + red + ", limiteCredito="
				+ limiteCredito + ", saldoDispuesto=" + saldoDispuesto + ", titular=" + titular + "]";
	}
	

}