

package ips.util;

import java.lang.reflect.InvocationTargetException;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Utilidades varias con metodos generales de serializacion, conversion a csv y
 * conversion de fechas
 */
public class Util {
	private Util() {
		throw new IllegalStateException("Utility class");
	}

	/**
	 * Imprime por pantalla el resultado de un SELECT contenido en el ResultSet
	 * (para pruebas)
	 * 
	 * @param resultSet
	 * @throws SQLException
	 */
	public static void printResultSet(ResultSet resultSet) throws SQLException {
		ResultSetMetaData metaData = resultSet.getMetaData();
		int columnCount = metaData.getColumnCount();

		for (int i = 1; i <= columnCount; i++) {
			System.out.print(metaData.getColumnName(i) + "\t");
		}
		System.out.println();

		while (resultSet.next()) {
			for (int i = 1; i <= columnCount; i++) {
				System.out.print(resultSet.getObject(i) + "\t");
			}
			System.out.println();
		}
		System.out.println("----------------------");
	}
	
	/**
	 * Retorna true si esta vacio o blanco el string pasado como parámetro
	 * 
	 * @param value String a comprobar
	 * @return true si lo cumple
	 */
	public static boolean vacioOBlanco(String value) {
		return value.isBlank() || value.isEmpty();
	}
	
	/**
	 * Compara la fecha de dos objetos Date (el equals no se puede usar ya que compara tambien los minutos y demás datos)
	 * @param date1
	 * @param date2
	 * @return true si son iguales o false en caso contrario
	 */
	public static boolean compareDates(Date date1, Date date2) {
		if(date1==null || date2==null) return false;
		
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        String formattedDate1 = sdf.format(date1);
        String formattedDate2 = sdf.format(date2);

        return formattedDate1.equals(formattedDate2);
    }
	
	/**
	 * Comprueba si un String se puede convertir en un numero
	 * @param numero
	 * @return true si es numero o false si no
	 */
	public static boolean esNumero(String numero) {
		try {
			Integer.parseInt(numero);
			return true;
		}
		catch(NumberFormatException e) {
			return false;
		}
	}
	
	
	/**
	 * Analiza la fecha pasada como parametro en forma de String y devuelve true si es correcta y
	 * false si no lo es. Ser correcta significa ser del año actual o inferior y que este en el formato yyyy-MM-dd/yyyy
	 * @param fecha Fecha a comprobar
	 * @return true si es correcta o false en caso contrario
	 */
	public static boolean fechaCorrecta(String fecha) {
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        formato.setLenient(false);
        try {
            Date fechaParseada = formato.parse(fecha);

            Calendar calendario = Calendar.getInstance();
            int anioActual = calendario.get(Calendar.YEAR);

            calendario.setTime(fechaParseada);
            int anioFecha = calendario.get(Calendar.YEAR);

            if (anioFecha > anioActual) {
                return false;  
            }

            return true;

        } catch (ParseException e) {
            return false;
        }
    }
	
	/**
	 * Comprueba si una fecha tiene el formato correcto y si es superior a la fecha actual.
	 * @param fecha Fecha a comprobar
	 * @return true si lo cumple o false en caso contrario
	 */
	public static boolean esFechaValida(String fecha) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try {
            LocalDate fechaParseada = LocalDate.parse(fecha, formatter);
            return fechaParseada.isAfter(LocalDate.now());

        } catch (DateTimeParseException e) {
            return false;
        }
    }
	
	/**
	 * Devuelve true si es mayor de edad
	 * @return
	 */
	public static boolean esMayorDeEdad(Date date) {
		Calendar calendarioActual = Calendar.getInstance();
        
        calendarioActual.add(Calendar.YEAR, -18);
        Date fechaMayorDeEdad = calendarioActual.getTime();
        
        Date fechaDeNacimiento = date;
        
        return fechaDeNacimiento.before(fechaMayorDeEdad);
	}
	
	/**
	 * Pasa la fecha pasada como parametro a objeto Date
	 * @param fecha
	 * @return objeto date
	 */
	public static Date deStringAFecha(String date) {
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
		try {
			return formato.parse(date);
		} catch (ParseException e) {
			System.out.println("ERROR - Formato de fecha incorrecto");
			e.printStackTrace(); 
		}
		return null;
	}
	
	/**
	 * Serializa una lista de objetos a formato json insertando saltos de linea
	 * entre cada elemento para facilitar la comparacion de resultados en las
	 * pruebas utilizando jackson-databind (opcionalmente permite obtene una
	 * representacion similar a csv).
	 * 
	 * @param pojoList Lista de objetos a serializar
	 * @param asArray  si es true codifica los diferentes campos del objeto como un
	 *                 array y elimina comillas para facilitar la comparacion, si es
	 *                 false devuelve el json completo
	 * @return el string que representa la lista serializada
	 */
	public static String serializeToJson(Class<?> pojoClass, List<?> pojoList, boolean asArray) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			if (asArray) {
				mapper.configOverride(pojoClass).setFormat(JsonFormat.Value.forShape(JsonFormat.Shape.ARRAY));
				String value = mapper.writeValueAsString(pojoList);
				return value.replace("],", "],\n").replace("\"", ""); 
			} else {
				return mapper.writeValueAsString(pojoList).replaceAll("},", "},\n");
			}
		} catch (JsonProcessingException e) {
			throw new ApplicationException(e);
		}
	}

	/**
	 * Convierte una lista de objetos a formato csv
	 * 
	 * @param pojoList Lista de objetos a serializar
	 * @param fields   campos de cada objeto a incluir en el csv
	 */
	public static String pojosToCsv(List<?> pojoList, String[] fields) {
		return pojosToCsv(pojoList, fields, false, ",", "", "", "");
	}

	/**
	 * Convierte una lista de objetos a formato csv con varios parametros para
	 * personalizar el aspecto
	 * 
	 * @param pojoList  Lista de objetos a serializar
	 * @param fields    campos de cada objeto a incluir en el csv
	 * @param headers   si es true incluye una primera fila con las cabeceras
	 * @param separator caracter que separa cada columna
	 * @param begin     caracter a incluir al principio de cada linea
	 * @param end       caracter a incluir al final de cada linea
	 * @param nullAs    Texto que se incluira cuando el valor es null
	 * @return el string que representa la lista serializada en csv
	 */
	public static String pojosToCsv(List<?> pojoList, String[] fields, boolean headers, String separator, String begin,
			String end, String nullAs) {
		StringBuilder sb = new StringBuilder();
		if (headers)
			addPojoLineToCsv(sb, null, fields, separator, begin, end, nullAs);
		for (int i = 0; i < pojoList.size(); i++) {
			try {
				// utiliza Apache commons BeanUtils para obtener los atributos del objeto en un
				// map
				Map<String, String> objectAsMap = BeanUtils.describe(pojoList.get(i));
				addPojoLineToCsv(sb, objectAsMap, fields, separator, begin, end, nullAs);
			} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
				throw new ApplicationException(e);
			}
		}
		return sb.toString();
	}

	private static void addPojoLineToCsv(StringBuilder sb, Map<String, String> objectAsMap, String[] fields,
			String separator, String begin, String end, String nullAs) {
		sb.append(begin);
		for (int j = 0; j < fields.length; j++) {
			String value;
			if (objectAsMap == null) // nombre del campo si no hay map
				value = fields[j];
			else // valor del campo o el especificado para null
				value = objectAsMap.get(fields[j]) == null ? nullAs : objectAsMap.get(fields[j]);
			sb.append((j == 0 ? "" : separator) + value);
		}
		sb.append(end + "\n");
	}

	/**
	 * Convierte un array bidimensional de strings a csv (usado para comparaciones
	 * del ui con AssertJ Swing)
	 */
	public static String arraysToCsv(String[][] arrays) {
		return arraysToCsv(arrays, null, ",", "", "");
	}

	/**
	 * Convierte un array bidimensional de strings a csv permitiendo parametrizacion
	 * (usado para comparaciones del ui con AssertJ Swing y JBehave)
	 */
	public static String arraysToCsv(String[][] arrays, String[] fields, String separator, String begin, String end) {
		StringBuilder sb = new StringBuilder();
		if (fields != null)
			addArrayLineToCsv(sb, fields, separator, begin, end);
		for (int i = 0; i < arrays.length; i++)
			addArrayLineToCsv(sb, arrays[i], separator, begin, end);
		return sb.toString();
	}

	private static void addArrayLineToCsv(StringBuilder sb, String[] array, String separator, String begin,
			String end) {
		sb.append(begin);
		for (int j = 0; j < array.length; j++)
			sb.append((j == 0 ? "" : separator) + array[j]);
		sb.append(end);
		sb.append("\n");
	}

	/**
	 * Convierte fecha repesentada como un string iso a fecha java (para conversion
	 * de entradas de tipo fecha)
	 */
	public static Date isoStringToDate(String isoDateString) {
		try {
			return new SimpleDateFormat("yyyy-MM-dd").parse(isoDateString);
		} catch (ParseException e) {
			throw new ApplicationException("Formato ISO incorrecto para fecha: " + isoDateString);
		}
	}

	/**
	 * Convierte fecha java a un string formato iso (para display o uso en sql)
	 */
	public static String dateToIsoString(Date javaDate) {
		Format formatter = new SimpleDateFormat("yyyy-MM-dd");
		return formatter.format(javaDate);
	}

	/**
	 * Comprueba que la fecha introducida puede NO tener dni (ha de ser mayor de 14 años)
	 * @return true si es mayor y puede no tener dni o false en caso contrario
	 */
	public static boolean compruebaFechaYDni(String fechaNacimiento) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fechaNac = LocalDate.parse(fechaNacimiento, formatter);
        LocalDate fechaActual = LocalDate.now();
        long edad = ChronoUnit.YEARS.between(fechaNac, fechaActual);
        return edad >= 14;
	}

	/**
	 * Pasamos un objeto Date a String
	 * @param date Fecha
	 * @return fecha en formato yyyy-MM-dd
	 */
	public static String deFechaAString(Date date) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        return formatter.format(date);
	}
	
	/**
	 * A partir de una constante de la clase Calendar, obtenemos el dia de la semana
	 * @param i
	 * @return dia semana
	 */
	public static String getDiaSemana(int i) {
		switch(i) {
		case Calendar.MONDAY:
			return "Lunes";
		case Calendar.TUESDAY:
			return "Martes";
		case Calendar.WEDNESDAY:
			return "Miercoles";
		case Calendar.THURSDAY:
			return "Jueves";
		case Calendar.FRIDAY:
			return "Viernes";
		case Calendar.SATURDAY:
			return "Sabado";
		case Calendar.SUNDAY:
			return "Domingo";
		default:
			return null;
	}
	}
	
	/**
	 * Comprueba que una hora sigue el formato HH:mm
	 * @param hora
	 * @return true si es correcto o false en caso contrario
	 */
	public static boolean esHoraValida(String horaIni, String horaFin) {
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
        try {
            LocalTime.parse(horaIni, formatoHora);
            LocalTime.parse(horaFin, formatoHora);
            return true;
        } catch (DateTimeParseException e) {
        	return vacioOBlanco(horaIni) && vacioOBlanco(horaFin);
        }
    }

	public static boolean esAnterior(String h1, String h2) {
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
        try {
            LocalTime hora1 = LocalTime.parse(h1, formatoHora);
            LocalTime hora2 = LocalTime.parse(h2, formatoHora);
            return hora1.isBefore(hora2);
        } catch (DateTimeParseException e) {
            return (h1.equals("Sin horario") || h2.equals("Sin horario")) || (vacioOBlanco(h1) || vacioOBlanco(h2)) ;
        }
    }



}
