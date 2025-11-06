//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import com.app.controller.PersonaController;
import com.app.model.PersonaDAO;
import com.app.view.PersonaView;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciar el Modelo y la Vista
        PersonaView vista = new PersonaView();
        PersonaDAO modelo = new PersonaDAO();

        // 2. Instanciar el Controlador
        PersonaController controlador = new PersonaController(vista, modelo);

        // 3. Iniciar la aplicación
        controlador.iniciar();
    }
}