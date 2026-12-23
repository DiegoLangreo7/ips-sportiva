package ips.model;

public class Empleado {
	
	private String id;
	private String nombre;
	private String apellido;
	private String dni;
	private String telefono;
	private String fecha_nacimiento;
	private String posicion;
	private int salario;
	private boolean esDeportivo;

	public Empleado(String id, String dni, String nombre, String apellido, String telefono, String fecha_nacimiento,
			String posicion, int salario, boolean esDeportivo) {
		setId(id);
		setNombre(nombre);
		setApellido(apellido);
		setDni(dni);
		setFechaNacimiento(fecha_nacimiento);
		setPosicion(posicion);
		setSalario(salario);
		setEsDeportivo(esDeportivo);
		setTelefono(telefono);
	}
	
	public Empleado(String dni, String nombre, String apellido, String telefono, String fecha_nacimiento,
			String posicion, int salario, boolean esDeportivo) {
		setNombre(nombre);
		setApellido(apellido);
		setDni(dni);
		setFechaNacimiento(fecha_nacimiento);
		setPosicion(posicion);
		setSalario(salario);
		setEsDeportivo(esDeportivo);
		setTelefono(telefono);
	}
	

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getFechaNacimiento() {
		return fecha_nacimiento;
	}

	public void setFechaNacimiento(String fecha_nacimiento) {
		this.fecha_nacimiento = fecha_nacimiento;
	}

	public String getPosicion() {
		return posicion;
	}

	public void setPosicion(String posicion) {
		this.posicion = posicion;
	}

	public int getSalario() {
		return salario;
	}

	public void setSalario(int salario) {
		this.salario = salario;
	}

	public boolean isDeportivo() {
		return esDeportivo;
	}

	public void setEsDeportivo(boolean esDeportivo) {
		this.esDeportivo = esDeportivo;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	
	public String[] formateaEmpleado() {
		String[] result  = new String[7];
		result[0]=id;
		result[1]=dni;
		result[2]=nombre;
		result[3]=apellido;
		result[4]=telefono;
		result[5]=(fecha_nacimiento);
		result[6]=salario+"";
		return result;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("DNI: "+getDni());
		sb.append("\n");
		sb.append("Nombre: "+getNombre());
		sb.append("\n");
		sb.append("Apellido: "+getApellido());
		sb.append("\n");
		sb.append("Fecha de nacimiento: "+getFechaNacimiento());
		sb.append("\n");
		sb.append("Telefono: "+getTelefono());
		sb.append("\n");
		sb.append("Posicion: "+getPosicion());
		sb.append("\n");
		sb.append("Salario: "+getSalario());
	
		return sb.toString();
	}
}