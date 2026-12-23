
package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ips.util.Database;
import ips.util.LoggerUtil;
import ips.util.Util;

public class GestionFranjas {
	private static final String JUGADORES_DE_UN_ENTRENADOR = "SELECT e.dni, e.nombre, e.apellido, e.fecha_nacimiento, e.salario FROM Empleados e JOIN Es_Jugador ej ON e.dni = ej.id_jugador JOIN Equipos eq ON ej.id_equipo = eq.id_equipo WHERE eq.id_primer_entrenador = ? OR eq.id_segundo_entrenador = ?";

	private static final String ASIGNAR_NUEVA_FRANJA = "INSERT INTO Asignacion_empleados(empleado_id,horario_id,tipo_reserva) values (?,?,'ENTREVISTA')";

	private static final String TABLA_MOSTRAR = "SELECT * FROM HORARIOs";

	private static final String TABLA_MOSTRAR2 = "SELECT * FROM ENTREVISTAS";


	private static Database db = new Database();
	SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat formatHora = new SimpleDateFormat("HH:mm");


	private String selectedEntrenadorDni;
	private String selectedEntrenadorNombre;
	private String selectedEntrenadorApellido;

	private String currentError;

	private String selectedJugadorDni;

	private String currentDniEntrevista;
	private String currentFechaEntrevista;

	public void setEntrenadorDni(String dni) {
		selectedEntrenadorDni = dni;
	}

	public String getEntrenadorDni() {
		return selectedEntrenadorDni;
	}

	public String getSelectedEntrenador() {
		return selectedEntrenadorNombre + " " + selectedEntrenadorApellido + " - " + selectedEntrenadorDni;

	}

	public String getSelectedEntrenadorNombre() {
		return selectedEntrenadorNombre;
	}

	public void setSelectedEntrenadorNombre(String selectedEntrenadorNombre) {
		this.selectedEntrenadorNombre = selectedEntrenadorNombre;
		//mostrarTabla();
	}

	public String getSelectedEntrenadorApellido() {
		return selectedEntrenadorDni;
	}

	public void setSelectedEntrenadorApellido(String selectedEntrenadorApellido) {
		this.selectedEntrenadorApellido = selectedEntrenadorApellido;
	}



	public void setSelectedPlayer(String dni) {
		selectedJugadorDni = dni;

	}

	public String getCurrentError() {
		return currentError;
	}

	public boolean checkData(Date dia, Date horaInicio, Date horaFinal) {
		if(selectedEntrenadorDni == null) {
			currentError = "Entrenador no seleccionado";
			return false;
		}
		if(selectedJugadorDni == null) {
			currentError = "Jugador no seleccionado";
			return false;
		}
		if(dia == null) {
			currentError = "Dia seleccionado invalido";
			return false;
		}
		if(horaInicio == null) {
			currentError = "Hora de inicio seleccionada invalida";
			return false;
		}
		if(horaFinal == null) {
			currentError = "Hora de final seleccionada invalida";
			return false;
		}
		return (comprobarEntrenamientosyPartidos(dia,horaInicio,horaFinal) && comprobarFranjas(dia));
	}

	private boolean comprobarEntrenamientosyPartidos(Date dia, Date horaInicio, Date horaFinal) {
		String[] horarioOcupado = getHorarioDeJugadorPorFecha(selectedJugadorDni, dia);
		String[] horarioFranja = new String[] {formatHora.format(horaInicio),formatHora.format(horaFinal)};
		if(horarioOcupado[0] == null || horarioOcupado[1] == null) {
			return true; // El horario de ese dia esta vacio
		}

		if(horariosSolapados(horarioOcupado, horarioFranja)) {
			currentError = "Horario coincidente con entrenamiento o partido";
			return false;
		}


		return true;
	}

	public boolean horariosSolapados(String[] horario1, String[] horario2) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
		LocalTime inicio1 = LocalTime.parse(horario1[0], formatter);
		LocalTime fin1 = LocalTime.parse(horario1[1], formatter);
		LocalTime inicio2 = LocalTime.parse(horario2[0], formatter);
		LocalTime fin2 = LocalTime.parse(horario2[1], formatter);

		return !(fin1.isBefore(inicio2) || fin2.isBefore(inicio1));
	}

	private boolean comprobarFranjas(Date dia) {
		if(!estaDiaLibre(dia)) {
			currentError = "Horario coincidente con otra franja de entrevista";
			return false;
		}
		return true;
	}



	private boolean estaDiaLibre(Date dia) {
		String[] fechasOcupadasFranjas = obtenerFechasEntrevistas(selectedJugadorDni);
		for (String fecha : fechasOcupadasFranjas) {
			if(fecha.equals(formatHora.format(dia))) {
				return false;
			}
		}
		return true;
	}

	public String[] obtenerFechasEntrevistas(String dni_empleado) {
		List<String> fechas = new ArrayList<>();

		try (Connection con = db.getConnection()) {
			PreparedStatement pstEmpleado = con.prepareStatement("SELECT id FROM Empleados WHERE dni = ?");
			pstEmpleado.setString(1, dni_empleado);
			ResultSet rsEmpleado = pstEmpleado.executeQuery();
			LoggerUtil.getInstance().logLectura("Empleados", "Recupera empleado con dni "+dni_empleado);
			int empleadoId = 0;

			if (rsEmpleado.next()) {
				empleadoId = rsEmpleado.getInt("id");
			} else {
				System.out.println("No se encontró un empleado con el DNI proporcionado.");
				return new String[0]; 
			}


			PreparedStatement pst = con.prepareStatement(
					"SELECT DISTINCT h.fecha FROM Horarios h " +
							"JOIN Asignacion_Empleados ae ON h.id = ae.horario_id " +
							"JOIN Entrevistas e ON ae.horario_id = e.horario_id " +
							"WHERE ae.empleado_id = ? AND ae.tipo_reserva = 'ENTREVISTA'"
					);

			pst.setInt(1, empleadoId);
			ResultSet rs = pst.executeQuery();
			LoggerUtil.getInstance().logLectura("Horarios", "Recupera entrevistas para el empleado con dni "+dni_empleado);
			
			while (rs.next()) {
				String fecha = rs.getString("fecha");
				fechas.add(fecha);
			}

		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}

		return fechas.toArray(new String[0]);
	}


	public List<String[]> getJugadoresDeEntrenador(String entrenadorDNI) {

		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(JUGADORES_DE_UN_ENTRENADOR);) {
			pst.setString(1, entrenadorDNI);
			pst.setString(2, entrenadorDNI);
			ResultSet rs = pst.executeQuery();
			List<String[]> result = new ArrayList<>();
			while (rs.next()) {
				String dni = rs.getString(1);
				String nombre = rs.getString(2);
				String apellido = rs.getString(3);
				String fecha_nacimiento = rs.getString(4);
				int salario = rs.getInt(5);
				// ---------------------------------------
				String[] item = new String[5];
				item[0] = dni;
				item[1] = nombre;
				item[2] = apellido;
				item[3] = fecha_nacimiento;
				item[4] = String.valueOf(salario);
				result.add(item);
			}
			LoggerUtil.getInstance().logLectura("Empleados", "Recupera jugadores de un entrenador con dni "+entrenadorDNI);
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return null;
	}

	public String[] getHorarioDeJugadorPorFecha(String jugadordni, Date fecha) {
		String[] result = new String[2];
		String fechaFormateada = formatter.format(fecha);

		try (Connection con = db.getConnection()) {
			String obtenerIdEmpleado = "SELECT id FROM Empleados WHERE dni = ?";
			PreparedStatement pstEmpleado = con.prepareStatement(obtenerIdEmpleado);
			pstEmpleado.setString(1, jugadordni);
			ResultSet rsEmpleado = pstEmpleado.executeQuery();
			LoggerUtil.getInstance().logLectura("Empleados", "Recupera empleado con dni "+jugadordni);
			if (rsEmpleado.next()) {
				int empleadoId = rsEmpleado.getInt(1);


				String obtenerHorarioId = "SELECT horario_id FROM Asignacion_Empleados ae "
						+ "JOIN Horarios h ON ae.horario_id = h.id "
						+ "WHERE ae.empleado_id = ? AND h.fecha = ?";
				PreparedStatement pstHorario = con.prepareStatement(obtenerHorarioId);
				pstHorario.setInt(1, empleadoId);
				pstHorario.setString(2, fechaFormateada);
				ResultSet rsHorario = pstHorario.executeQuery();

				if (rsHorario.next()) {
					int horarioId = rsHorario.getInt(1);
					LoggerUtil.getInstance().logLectura("Asignacion_Empleados", "Recupera horario de empleado con id de horario "+horarioId);


					String obtenerHoras = "SELECT h_inicio, h_fin FROM Horarios WHERE id = ?";
					PreparedStatement pstHoras = con.prepareStatement(obtenerHoras);
					pstHoras.setInt(1, horarioId);
					ResultSet rsHoras = pstHoras.executeQuery();

					if (rsHoras.next()) {
						LoggerUtil.getInstance().logLectura("Horarios", "Recupera hora de inicio y hora de fin de horario con id "+horarioId);
						result[0] = rsHoras.getString(1); 
						result[1] = rsHoras.getString(2); 
					}
				}
			}
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return result;
	}

	public void nuevaFranja(Date fecha, Date hora_inicio, Date hora_fin) { 
		try (Connection con = db.getConnection()) {


			String fechaF = formatter.format(fecha);
			String h_inicio = formatHora.format(hora_inicio);	
			String h_fin = formatHora.format(hora_fin);


			PreparedStatement pst = con.prepareStatement("INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS); 
			// 
			pst.setString(1, h_inicio);
			pst.setString(2, h_fin);
			pst.setString(3, fechaF);
			pst.executeUpdate();
			
			LoggerUtil.getInstance().logEscritura("Horarios", "Inserta nuevo horario con hora de inicio "+h_inicio+", hora de fin "+h_fin+" y fecha "+fecha);

			ResultSet rs = pst.getGeneratedKeys();
			int horarioId = 0;
			if (rs.next()) {
				horarioId = rs.getInt(1);
			}


			PreparedStatement pstEmpleado = con.prepareStatement("SELECT id FROM Empleados WHERE dni = ?");
			pstEmpleado.setString(1, selectedJugadorDni);
			ResultSet rsEmpleado = pstEmpleado.executeQuery();
			int empleadoId = 0;
			LoggerUtil.getInstance().logLectura("Empleados", "Recupera empleado con dni "+selectedJugadorDni);
			if (rsEmpleado.next()) {
				empleadoId = rsEmpleado.getInt("id");
			}


			PreparedStatement pstAsignacion = con.prepareStatement(ASIGNAR_NUEVA_FRANJA);

			pstAsignacion.setInt(1, empleadoId);
			pstAsignacion.setInt(2, horarioId);
			pstAsignacion.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Asignacion_Empleados", "Asigna nueva franja al empleado con id "+empleadoId+" y le añade el horario con id "+horarioId);

			PreparedStatement pstEntrevista = con.prepareStatement("INSERT INTO Entrevistas (empleado_id, horario_id) VALUES (?, ?)");
			pstEntrevista.setInt(1, empleadoId);
			pstEntrevista.setInt(2, horarioId);
			pstEntrevista.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Entrevistas", "Asigna nueva entrevista al empleado con id "+empleadoId+" y le añade el horario con id "+horarioId);

		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
	}
	public void mostrarTabla() {
		try(Connection con = db.getConnection()){
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(TABLA_MOSTRAR2);
			LoggerUtil.getInstance().logLectura("Entrevistas", "Recupera todas las entrevistas");
			Util.printResultSet(rs);

		} catch (SQLException e) {
			e.printStackTrace();
		}

		try(Connection con = db.getConnection()){
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(TABLA_MOSTRAR);
			LoggerUtil.getInstance().logLectura("Entrevistas", "Recupera todos los horarios");
			Util.printResultSet(rs);


		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public List<String[]> obtenerEntrevistasNoAsignadas() {
		List<String[]> entrevistasList = new ArrayList<>();

		try (Connection con = db.getConnection()) {
			String query = "SELECT e.dni, e.nombre, e.apellido, h.fecha, h.h_inicio, h.h_fin " +
					"FROM Entrevistas ent " +
					"JOIN Empleados e ON ent.empleado_id = e.id " +
					"JOIN Horarios h ON ent.horario_id = h.id " +
					"WHERE ent.asignada = 0";

			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();
			LoggerUtil.getInstance().logLectura("Entrevistas", "Recupera todas las entrevistas");

			
			while (rs.next()) {
				String dni = rs.getString("dni");
				String nombre = rs.getString("nombre");
				String apellido = rs.getString("apellido");
				String fecha = rs.getString("fecha");
				String horaInicio = rs.getString("h_inicio");
				String horaFin = rs.getString("h_fin");

				
				String[] entrevistaInfo = {dni, nombre, apellido, fecha, horaInicio, horaFin};
				entrevistasList.add(entrevistaInfo);
			}

		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}

		return entrevistasList;
	}

	public void setEntrevistaCurrent(String dniJugadorEntrevista, String fecha) {
		currentDniEntrevista = dniJugadorEntrevista;
		currentFechaEntrevista = fecha;

	}

	public void asignarEntrevista(String nuevoMedio) {
	    String empleadoId;
	    int horarioId;

	    
	    try (Connection con = db.getConnection()) {
	        String empleadoQuery = "SELECT id FROM Empleados WHERE dni = ?";
	        
	        PreparedStatement empleadoPst = con.prepareStatement(empleadoQuery);
	        empleadoPst.setString(1, currentDniEntrevista);  
	        ResultSet empleadoRs = empleadoPst.executeQuery();
			LoggerUtil.getInstance().logLectura("Empleados", "Recupera empleado con dni "+currentDniEntrevista);
	        if (empleadoRs.next()) {
	            empleadoId = String.valueOf(empleadoRs.getInt("id"));
	        } else {
	            System.out.println("No se encontró el empleado con el DNI especificado.");
	            return;  
	        }

	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos al obtener el id del empleado");
	        e.printStackTrace();
	        return;  
	    }

	   
	    try (Connection con = db.getConnection()) {
	        String horarioQuery = "SELECT h.id FROM Horarios h " +
	                              "JOIN Asignacion_Empleados ae ON h.id = ae.horario_id " +
	                              "WHERE ae.empleado_id = ? AND h.fecha = ?";

	        PreparedStatement horarioPst = con.prepareStatement(horarioQuery);
	        horarioPst.setString(1, empleadoId);  
	        horarioPst.setString(2, currentFechaEntrevista); 
	        ResultSet horarioRs = horarioPst.executeQuery();
			LoggerUtil.getInstance().logLectura("Horarios", "Recupera horario de empleado con id "+empleadoId+" y con fecha "+currentFechaEntrevista);

	        if (horarioRs.next()) {
	            horarioId = horarioRs.getInt("id");
	        } else {
	            System.out.println("No se encontró un horario asignado para el empleado en la fecha especificada.");
	            return;  
	        }

	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos al obtener el horario");
	        e.printStackTrace();
	        return; 
	    }

	   
	    try (Connection con = db.getConnection()) {
	        String updateQuery = "UPDATE Entrevistas " +
	                             "SET asignada = 1, medio_de_comunicacion = ? " +
	                             "WHERE empleado_id = ? AND horario_id = ?";
	        
	        PreparedStatement updatePst = con.prepareStatement(updateQuery);
	        updatePst.setString(1, nuevoMedio);  
	        updatePst.setString(2, empleadoId);
	        updatePst.setInt(3, horarioId);  
	        updatePst.executeUpdate();
	        LoggerUtil.getInstance().logEscritura("Entrevistas", "Actualiza entrevistas de un empleado con id "+empleadoId+", y con horario id "+horarioId+" cambiando el medio de comunicación a "+nuevoMedio);

	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos al actualizar la entrevista");
	        e.printStackTrace();
	    }
	}
}
