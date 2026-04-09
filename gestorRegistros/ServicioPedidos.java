package gestorRegistros;

public class ServicioPedidos {
    Logger logger = Logger.getLogger();

    public void registrar() {
	logger.registrar("Pedido Creado");
	logger.registrar("Pedido Enviado");
    }
}
