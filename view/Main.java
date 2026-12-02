package view;

import controller.ControladorEmpleado;
import javax.swing.SwingUtilities;
import model.RegistroEmpleados;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Crea una instancia de la ventana principal de la aplicación
            VentanaEmpleado miVentana = new VentanaEmpleado();
            RegistroEmpleados registroEmpleados = new RegistroEmpleados();
            new ControladorEmpleado(miVentana, registroEmpleados);
            miVentana.setVisible(true); // Hace visible la ventana en la interfaz gráfica
        });
    }
}
