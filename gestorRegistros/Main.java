package gestorRegistros;

public class Main {
    public static void main(String[] args) {
	new Main().show();
    }

    public void show() {
	ServicioPedidos sp = new ServicioPedidos();
	ServicioUsuarios su = new ServicioUsuarios();

	sp.registrar();
	su.registrar();

	sp.logger.mostrarLogs();
    }

}
