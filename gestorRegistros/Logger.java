package gestorRegistros;

import java.util.ArrayList;
import java.util.List;

public class Logger {
    private static Logger instance;

    public static Logger getLogger() {
	if (instance == null) {
	    instance = new Logger();
	}
	return instance;
    }

    private List<String> logs;

    private Logger() {
	logs = new ArrayList<String>();
    }

    public void registrar(String mensaje) {
	logs.add(mensaje);
    }

    public void mostrarLogs() {
	for (String log : logs) {
	    System.out.println("[INFO] " + log);
	}
    }

}
