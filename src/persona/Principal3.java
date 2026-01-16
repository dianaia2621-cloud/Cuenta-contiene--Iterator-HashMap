package persona;

import java.util.HashMap;

import persona.*;

public class Principal3 {
	public static void main(String[] args) {
		// Se crea el HashMap, referenciando a persona
		HashMap<String, Persona> personas = new HashMap<>();

		Persona clara = new Persona();
		clara.setNombre("Clara");
		System.out.println(clara.getNombre());
		clara.setEdad(28);
		System.out.println(clara.getEdad());
		clara.setDni("1234567");
		System.out.println(clara.getDni());
		// clara.setSexo("m");

		System.out.println(clara.getSexo());

		System.out.println(clara.toString());

		Persona naia = new Persona("Naia", 21, "98765433S");
		System.out.println(naia.toString());

		for (String dni : personas.keySet()) {
			System.out.println("DNI: " + dni + personas.get(dni));

		}
	}

}
