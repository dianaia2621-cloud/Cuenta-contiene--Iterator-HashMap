package persona;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class PrincipalIterator {

	public static void main(String[] args) {
		// Crear el HashMap
		HashMap<String, Persona> map = new HashMap<>();

		// Añadir personas
		Persona clara = new Persona("Clara", 28, "1234567");
		Persona naia = new Persona("Naia", 21, "98765433S");

		map.put(clara.getDni(), clara);
		map.put(naia.getDni(), naia);

		// --- Iterator para recorrer el HashMap ---
		Iterator<Map.Entry<String, Persona>> it = map.entrySet().iterator();

		while (it.hasNext()) {
			Map.Entry<String, Persona> entry = it.next();
			String key = entry.getKey(); // el DNI
			Persona p = entry.getValue(); // el objeto Persona
			System.out.println(key + p);
		}
	}
}