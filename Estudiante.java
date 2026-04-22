package Herencia;

public class Estudiante extends Persona {

	int Lejago;
	int Año_Ingreso;
	String Carrera_Cursada;
	int Materias_Aprobadas;
	
	public Estudiante(String nombre, String apellido, String email, int telf, String direccion, int lejago,
					  int año_Ingreso, String carrera_Cursada, int materias_Aprobadas) {
		super(nombre, apellido, email, telf, direccion);
		Lejago = lejago;
		Año_Ingreso = año_Ingreso;
		Carrera_Cursada = carrera_Cursada;
		Materias_Aprobadas = materias_Aprobadas;
	}
	public int getLejago() {
		return Lejago;
	}
	public void setLejago(int lejago) {
		Lejago = lejago;
	}
	public int getAño_Ingreso() {
		return Año_Ingreso;
	}
	public void setAño_Ingreso(int año_Ingreso) {
		Año_Ingreso = año_Ingreso;
	}
	public String getCarrera_Cursada() {
		return Carrera_Cursada;
	}
	public void setCarrera_Cursada(String carrera_Cursada) {
		Carrera_Cursada = carrera_Cursada;
	}
	public int getMaterias_Aprobadas() {
		return Materias_Aprobadas;
	}
	public void setMaterias_Aprobadas(int materias_Aprobadas) {
		Materias_Aprobadas = materias_Aprobadas;
	}

	public void mostrarDatos () {
		System.out.println("Nombre: " + Nombre );
		System.out.println("Apellido: " + Apellido );
		System.out.println("Edad: " + Email );
		System.out.println("Telefono: " + Telf );
		System.out.println("Direccion" + Direccion );
		System.out.println("Lejago: " + Lejago );
		System.out.println("Año de ingreso: " + Año_Ingreso );
		System.out.println("Carrera que cursa: " + Carrera_Cursada );
		System.out.println("Materias aprobadas: " + Materias_Aprobadas );

	}
	
	
	
	
	
}
