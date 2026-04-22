package Herencia;

public class Persona {
	
	String Nombre;
	String Apellido;
	String Email;
	int Telf;
	String Direccion;
	
	public Persona(String nombre, String apellido, String email, int telf, String direccion) {
		this.Nombre = nombre;
		this.Apellido = apellido;
		this.Email = email;
		this.Telf = telf;
		this.Direccion = direccion;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String apellido) {
		Apellido = apellido;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public int getTelf() {
		return Telf;
	}

	public void setTelf(int telf) {
		Telf = telf;
	}

	public String getDireccion() {
		return Direccion;
	}

	public void setDireccion(String direccion) {
		Direccion = direccion;
	}
	
	
	
	
	
}
