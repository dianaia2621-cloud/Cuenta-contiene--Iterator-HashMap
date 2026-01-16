package persona;

import java.util.HashMap;

public class Persona {
	private String nombre;
	private int edad;
	private String dni;
	private char sexo;

	public Persona() {

	}

	public Persona(String nombreParam, int edadParam, String dniParam) {
		this.nombre = nombreParam;
		this.edad = edadParam;
		this.dni = dniParam;

	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getDni() {
		return dni;
	}

	public char getSexo() {
		return sexo;
	}

	public void setSexo(char sexo) {
		this.sexo = sexo;

	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + ", dni=" + dni + ", sexo=" + sexo + "]";
	}

	public void sexo(String Persona) {

	}

}
