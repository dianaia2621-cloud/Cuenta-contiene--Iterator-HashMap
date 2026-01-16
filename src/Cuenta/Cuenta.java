package Cuenta;

public class Cuenta {
	private String titular;
	private double cantidad;

	public Cuenta() {
		this.titular = "Valor Inicial";
		this.cantidad = 0;

	}

	public Cuenta(String TitularParam, double CantidadParam) {
		this.titular = TitularParam;
		this.cantidad = CantidadParam;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;

	}

	public double getCantidad() {
		return cantidad;
	}

	public void setCantidad(double cantidad) {
		this.cantidad = cantidad;

	}

	@Override
	public String toString() {
		return "Cuenta [Titular:" + titular + ", Cantidad=" + cantidad + "]";
	}

	public void ingresar(double cantidad) {
		if (cantidad > 0) {
			this.cantidad += cantidad;
		}
	}

	public void retirar(double cantidad) {
		if (this.cantidad - cantidad < 0) {
			this.cantidad = 0;
		} else {
			this.cantidad -= cantidad;
		}
	}
}
