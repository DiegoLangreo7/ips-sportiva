package ips.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import ips.model.Credenciales;
import ips.model.Empleado;
import ips.model.Equipo;
import ips.model.Jugador;
import ips.model.Merchandising;
import ips.repository.GestionEmpleados;
import ips.repository.GestionEntrenamientos;
import ips.repository.GestionEquipos;
import ips.repository.GestionFranjas;
import ips.repository.GestionInstalaciones;
import ips.repository.GestionLesion;
import ips.repository.GestionMerchandising;
import ips.repository.GestionPartidos;

public class EmpleadosService {

	private GestionEquipos gestEquipos;

	private GestionEntrenamientos gestEntrenamientos;

	private GestionEmpleados gestEmpl;

	private GestionMerchandising gestMerch;

	private GestionFranjas gestFranjas;

	private GestionInstalaciones gestInstalaciones;

	private GestionPartidos gestPartidos;

	private GestionLesion gestLesiones;

	private List<Integer> lesionados;

	public EmpleadosService() {

		this.gestEquipos = new GestionEquipos();

		this.gestEmpl = new GestionEmpleados();

		this.gestMerch = new GestionMerchandising();

		this.gestFranjas = new GestionFranjas();

		this.gestInstalaciones = new GestionInstalaciones();

		this.gestEntrenamientos = new GestionEntrenamientos();

		this.gestPartidos = new GestionPartidos();
		
		this.gestLesiones = new GestionLesion();

	}

	/**
	 * 
	 * Crea un empleado y lo añade a la base de datos directamente.
	 * 
	 * @param service
	 * 
	 * 
	 * 
	 * @param dni
	 * 
	 * @param nombre
	 * 
	 * @param apellido
	 * 
	 * @param telefono
	 * 
	 * @param fecha_nacimiento
	 * 
	 * @param posicion
	 * @param string2
	 * @param string
	 * 
	 * @param salario
	 * 
	 * @param esDeportivo
	 * 
	 * @return
	 * 
	 */

	public boolean crearYAniadirEmpleado(CredencialesService service, String username, String password, String dni,
			String nombre, String apellido, String telefono, String fecha_nacimiento, String posicion, int salario,
			boolean esDeportivo) {

		Credenciales nuevasCredenciales = new Credenciales(username, password, posicion);
		Empleado nuevoEmpleado = crearEmpleado(dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario,
				esDeportivo);
		return this.gestEmpl.aniadirEmpleados(service, nuevasCredenciales, nuevoEmpleado);
	}

	/**
	 * 
	 * Dados unos parametros, crea un empleado y lo devuelve
	 * 
	 * 
	 * 
	 * @param dni
	 * 
	 * @param nombre
	 * 
	 * @param apellido
	 * 
	 * @param telefono
	 * 
	 * @param fecha_nacimiento
	 * 
	 * @param posicion
	 * 
	 * @param salario
	 * 
	 * @param esDeportivo
	 * 
	 * @return Empleado creado
	 * 
	 */

	public Empleado crearEmpleado(String dni, String nombre, String apellido, String telefono, String fecha_nacimiento,

			String posicion, int salario, boolean esDeportivo) {

		return new Empleado(dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, esDeportivo);

	}

	public String[] getPuestosTrabajo(boolean esDeportivo) {

		return this.gestEmpl.puestosDisponibles(esDeportivo);

	}

	public List<Merchandising> getMerchandising() {

		return gestMerch.getMerchandising();

	}

	/**
	 * 
	 * Devuelve una lista con el toString de todos los empleados disponibles
	 * 
	 * 
	 * 
	 * @return
	 * 
	 */

	public List<String[]> getEmpleados() {

		return gestEmpl.getEmpleadosListaString();

	}

	/**
	 * 
	 * Devuelve los horarios de las instalaciones
	 * 
	 * @return
	 * 
	 */

	public List<String[]> getHorariosInstalaciones() {

		return gestInstalaciones.getHorarios();

	}

	public List<String[]> getHorariosInstalacionesMixta(String datosDelDia, String datosInstalaciones) {

		return gestInstalaciones.getHorariosSeleccionMixta(datosDelDia, datosInstalaciones);

	}

	public List<String[]> getHorariosInstalacionesFecha(String datosDelDia) {

		return gestInstalaciones.getHorariosSeleccionFecha(datosDelDia);

	}

	public List<String[]> getHorariosInstalacionesCampo(String datosInstalaciones) {

		return gestInstalaciones.getHorariosSeleccionCampo(datosInstalaciones);

	}

	/**
	 * 
	 * Busca a los entrenadores disponibles.
	 * 
	 * @return
	 * 
	 */

	public List<String[]> getEntrenadores() {

		return gestEquipos.getEntrenadores();

	}

	/**
	 * 
	 * Busca a los equipos registrados.
	 * 
	 * @return
	 * 
	 */

	public List<String[]> getEquipos() {

		return gestEquipos.getEquipos();

	}

	/**
	 * 
	 * Busca a los jugadores dependiendo de la categoria para ser elegidos.
	 * 
	 * @param categoria
	 * 
	 * @return
	 * 
	 */

	public List<String[]> getJugadores(String categoria) {

		switch (categoria) {

		case "Pre-Benjamin":

			return gestEquipos.getJugadores(6, 8);

		case "Benjamin":

			return gestEquipos.getJugadores(9, 10);

		case "Alevin":

			return gestEquipos.getJugadores(11, 12);

		case "Infantil":

			return gestEquipos.getJugadores(13, 14);

		case "Cadete":

			return gestEquipos.getJugadores(15, 16);

		case "Juvenil":

			return gestEquipos.getJugadores(17, 19);

		case "Equipo Filial":

			return gestEquipos.getJugadores(17, 23);

		default: // TANTO FILIAL COMO PRIMER EQUIPO

			return gestEquipos.getJugadores(17, 100);

		}

	}

	/**
	 * 
	 * Devuelve las instalaciones disponibles para la reserva
	 * 
	 * @return
	 * 
	 */

	public List<String> obtenerInstalaciones() {

		return gestInstalaciones.getInstalaciones();

	}

	/**
	 * 
	 * Devuelve las instalaciones disponibles para el entrenamiento
	 * 
	 * @return
	 * 
	 */

	public List<String[]> obtenerInstalacionesTable() {

		return gestInstalaciones.getInstalacionesArray();

	}

	/**
	 * 
	 * Registra el equipo en la base de datos, incluyendo a los jugadores que
	 * participaran en el equipo.
	 * 
	 * @param id
	 * 
	 * @param profesional
	 * 
	 * @param categoria
	 * 
	 * @param nombre
	 * 
	 * @param primero
	 * 
	 * @param segundo
	 * 
	 * @return
	 * 
	 */

	public boolean registrarEquipo(boolean profesional, String categoria, String nombre, String primero,
			String segundo, List<String> datosJugadores) {

		return gestEquipos.registrarEquipoYJugadores(nombre, profesional, categoria, primero, segundo, datosJugadores);

	}

	public boolean registrarHorariorReserva(int instalacionId, String nombreUsuario, int tarjeta, String hInicio,
			String hFin, String fecha) {

		return gestInstalaciones.insertReservaYHorario(instalacionId, nombreUsuario, tarjeta, hInicio, hFin, fecha);

	}

	public boolean comprobarFecha(String date, int horaIni, int minIni, int horaFin, int minFin, String instalacion) {

		return gestInstalaciones.comprobarFecha(date, horaIni, minIni, horaFin, minFin, instalacion);

	}

	/**
	 * 
	 * Retorna los datos basicos de un empleado en un array de String
	 * 
	 * @param id DNI del empleado
	 * 
	 * @return En un array, el nombre, apellido, telefono, fecha de nacimiento y
	 *         salario.
	 * 
	 */

	public String[] obtenerDatosEmpleado(int id) {

		return gestEmpl.obtenerDatosEmpleado(id);

	}

	public void actualizarEmpleado(String[] datos, int id) {

		gestEmpl.actualizarEmpleado(datos, id);

	}

	/**
	 * 
	 * Elimina al empleado con dni pasado como parametro
	 * 
	 * @param dni_empleado dni del empleado a eliminar
	 * 
	 */

	public boolean eliminarEmpleado(int id_empleado) {

		return gestEmpl.eliminarEmpleado(id_empleado);

	}

	public String generarIDEquipo() {

		return UUID.randomUUID().toString();

	}

	/**
	 * 
	 * Comprueba que el DNI no este asociado a ningun empleado más
	 * 
	 * @param dni
	 * 
	 * @return true si no existe el DNI en la base de datos o false en caso
	 *         contrario
	 * 
	 */

	public boolean compruebaDni(String dni) {

		if (dni.isBlank() || dni.isEmpty()) {
			return true;
		}

		return gestEmpl.compruebaDni(dni);

	}

	public List<List<String>> getHorarioSemanal(int id) {

		return gestEmpl.getHorarioSemanal(id);

	}

	public List<List<String>> getHorarioDiario(int id) {

		return gestEmpl.getHorarioDiario(id);

	}

	/**
	 * 
	 * Elimina el horario
	 * 
	 * @param id_horario
	 * 
	 * @param id_empleado
	 * 
	 */

	public boolean eliminarHorario(int id_horario, int id_empleado) {

		return gestEmpl.eliminarHorario(id_horario, id_empleado);

	}

	/**
	 * 
	 * Añade un horario diario a la BD
	 * 
	 * @param h_inicio       Hora de inicio
	 * 
	 * @param h_fin          Hora de fin
	 * 
	 * @param deFechaAString Fecha del dia en concreto
	 * 
	 * @return
	 * 
	 */

	public boolean aniadirHorarioDiario(int id_empleado, String h_inicio, String h_fin, String fecha) {

		return gestEmpl.aniadirHorarioDiario(id_empleado, h_inicio, h_fin, fecha);

	}

	/**
	 * 
	 * Añade un horario semanal a la BD
	 * 
	 * @param h_inicio Hora de inicio
	 * 
	 * @param h_fin    Hora de fin
	 * 
	 */

	public boolean aniadirHorarioSemanal(int id_empleado, String h_inicio, String h_fin, String diaSemana) {

		return gestEmpl.aniadirHorarioSemanal(id_empleado, h_inicio, h_fin, diaSemana);

	}

	public void setSelectedTrainer(String dni, String nombre, String apellido) {

		gestFranjas.setEntrenadorDni(dni);

		gestFranjas.setSelectedEntrenadorNombre(nombre);

		gestFranjas.setSelectedEntrenadorApellido(apellido);

	}

	public String getEntrenadorSeleccionado() {

		return gestFranjas.getSelectedEntrenador();

	}

	public List<String[]> getJugadoresDeEntrenador(String entrenadorDNI) {

		return gestFranjas.getJugadoresDeEntrenador(entrenadorDNI);

	}

	public String getEntrenadorSeleccionadoDni() {

		return gestFranjas.getEntrenadorDni();

	}

	public void setSelectedPlayer(String dni) {

		gestFranjas.setSelectedPlayer(dni);

	}

	public String getCurrentErrorFranjas() {

		return gestFranjas.getCurrentError();

	}

	public boolean checkDataFranjas(Date dia, Date horaInicio, Date horaFinal) {

		return gestFranjas.checkData(dia, horaInicio, horaFinal);

	}

	public void agregarFranjaEntrevistas(Date date, Date value, Date value2) {

		gestFranjas.nuevaFranja(date, value, value2);

	}

	public List<String[]> getEntrevistasNoAsignadas() {

		return gestFranjas.obtenerEntrevistasNoAsignadas();

	}

	public void setEntrevistaCurrent(String dniJugadorEntrevista, String fecha) {
		gestFranjas.setEntrevistaCurrent(dniJugadorEntrevista, fecha);

	}

	public void actualizaEntrevistaAsignada(String medioComunicacion) {
		gestFranjas.asignarEntrevista(medioComunicacion);

	}

	public List<String[]> obtenerInstalacionesParaHorario(String fecha, int horaIni, int minIni, int horaFin,
			int minFin) {
		return gestEntrenamientos.getInstalacionesParaHorario(fecha, horaIni, minIni, horaFin, minFin);
	}

	/**
	 * Registra un nuevo entrenamiento en la base de datos.
	 *
	 * @param idEquipo           Identificador único del equipo que realiza el
	 *                           entrenamiento.
	 * @param idInstalacion      Identificador de la instalación donde se realizará
	 *                           el entrenamiento.
	 * @param fechaEntrenamiento Fecha programada del entrenamiento.
	 * @param horaInicio         Hora de inicio del entrenamiento en formato
	 *                           "HH:mm".
	 * @param horaFinal          Hora de finalización del entrenamiento en formato
	 *                           "HH:mm".
	 * @return true si el registro del entrenamiento fue exitoso; false en caso
	 *         contrario.
	 */
	public boolean registrarEntrenamiento(int idEquipo, int idInstalacion, String fechaEntrenamiento, String horaInicio,
			String horaFinal) {
		return gestEntrenamientos.registrarEntrenamiento(idEquipo, idInstalacion, fechaEntrenamiento, horaInicio,
				horaFinal);
	}

	public boolean registrarPartido(int id_equipo, String nombreEquipoVisitante, String fechaEntrenamiento,
			String horaInicio, String horaFinal, boolean importante) {
		return gestPartidos.registrarPartido(id_equipo, nombreEquipoVisitante, fechaEntrenamiento, horaInicio,
				horaFinal, importante);
	}

	public List<String[]> getJardineros() {
		return gestEmpl.findAllByPosicion("Jardinería");
	}

	public String getHorarioDiario(int id, String fecha) {
		return gestEmpl.findHorarioDiario(id, fecha);
	}

	public String getHorarioSemanal(int id, String dia) {
		return gestEmpl.findHorarioSemanal(id, dia);

	}

	public List<String[]> getInstalacionesDisponiblesJardineros(int jardinero_id, String horaIni, String horaFin) {
		return gestEmpl.findInstalacionesDisponiblesJardineros(jardinero_id, horaIni, horaFin);
	}

	public boolean aniadirTareaAJardinero(int jardinero_id, String h_inicio, String h_fin, int instalacion_id) {
		return gestEmpl.addAsignacionJardinero(jardinero_id, h_inicio, h_fin, instalacion_id);

	}

	public void eliminarHorario(String fecha, int id_empleado) {
		gestEmpl.removeHorario(fecha, id_empleado);
	}

	public List<String[]> findTareasJardinerosById(int jardinero_id) {
		return gestEmpl.findTareasByJardineroId(jardinero_id);
	}

	public Optional<Equipo> findEquipo(int id) {
		return gestEquipos.findEquipoById(id);
	}

	public List<String[]> getJugadoresParaEquipo(String id_equipo) {
		return gestEquipos.getJugadores(id_equipo);
	}

	public boolean venderJugador(String id_jugador) {
		return gestEquipos.venderJugador(id_jugador);

	}

	public List<String[]> getJugadoresALaVenta() {
		return gestEquipos.getJugadoresEnVenta();
	}

	public boolean ficharJugador(String nif, String nombre, String apellido, String fecha_nacimiento, String telefono,
			double precio, String id_equipo, double salario) {
		return gestEquipos.ficharJugador(nif, nombre, apellido, fecha_nacimiento, telefono, precio,
				Integer.parseInt(id_equipo), salario);
	}

	public void showPartidos() {
		gestPartidos.showPartidos();
	}
	
	public List<String[]> getLesionados() {
		this.lesionados = gestLesiones.getLesionados();
		return gestEmpl.getDatosLesionados(lesionados);
	}

	public List<String[]> getInformacionLesion(int filaSeleccionada) {
		List<String[]> informacion = new ArrayList<String[]>();
		String[] infoInicial = gestLesiones.getInfoLesionado(lesionados.get(filaSeleccionada));
		informacion.add(infoInicial);
		informacion.addAll(gestLesiones.getEvolucion(Integer.parseInt(infoInicial[0])));
		return informacion;
	}

	public void insertarEvolucion(int index, int tiempo, String fecha, String explicacion, String tipo) {
		gestLesiones.insertarEvolucion(lesionados.get(index), tiempo, fecha, explicacion, tipo);
	}

	public void removeLesion(int index) {
		gestLesiones.removeLesion(lesionados.get(index));
	}

	public List<Empleado> getEmpleadosObj() {
		return gestEmpl.getEmpleadosLista();
	}

	public List<Jugador> getJugadores() {
		insertarDatos();
		return gestEmpl.getAllPlayers();
	}

	private void insertarDatos() {
		gestPartidos.insertarEvento(1, "Gol", 10);
		gestPartidos.insertarEvento(1, "Asistencia", 13);
		gestPartidos.insertarEvento(1, "Amarilla", 34);
		
	}

	
}
