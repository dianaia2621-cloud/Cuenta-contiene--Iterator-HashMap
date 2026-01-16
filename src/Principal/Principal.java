package Principal;

import Cuenta.*;

public class Principal {

	public static void main(String[] args) {
		Cuenta cuenta1 = new Cuenta();
		cuenta1.setTitular("Marcela");
		cuenta1.setCantidad(30);

		System.out.println(cuenta1.getTitular());

		Cuenta cuenta2 = new Cuenta("Marcela", 33);
		System.out.println(cuenta2.toString());
		cuenta1.ingresar(50);
		System.out.println(cuenta1.getCantidad());
		cuenta1.retirar(20);
		System.out.print(cuenta1.getCantidad());
	}

}
