/**
 * 
 */
package ips.main;

import ips.ui.sesion.SwingInicio;
import ips.util.Database;

/**
 * @author IPS Eq2
 *
 */
public class Main {

	public static void main(String[] args) {
		
		Database db = new Database();

		db.createDatabase(true);

		db.loadDatabase();
		SwingInicio sw = new SwingInicio();
		sw.run();
	
	}
}
