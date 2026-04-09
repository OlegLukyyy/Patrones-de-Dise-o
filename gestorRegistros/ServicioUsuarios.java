package gestorRegistros;

public class ServicioUsuarios {
    Logger logger = Logger.getLogger();

    public void registrar() {
	logger.registrar("Usuario Creado");
	logger.registrar("Usuario Eliminado");
    }

}
