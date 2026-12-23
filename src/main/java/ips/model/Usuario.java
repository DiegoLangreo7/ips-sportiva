package ips.model;

import java.time.LocalDate;

public class Usuario {
	private int id;
	private String dni;
	private String nombre;
	private String apellido;
	private String telefono;
	private LocalDate fechaNacimiento;
	
	public Usuario(int id, String dni, String nombre, String apellido, String telefono, LocalDate fechaNacimiento) {
		super();
		this.id = id;
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
		this.telefono = telefono;
		this.fechaNacimiento = fechaNacimiento;
	}

	public int getId() {
		return id;
	}

	public String getDni() {
		return dni;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public String getTelefono() {
		return telefono;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}
	
	
	
}
