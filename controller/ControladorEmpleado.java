package controller;

import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Empleado;
import model.RegistroEmpleados;
import view.VentanaEmpleado;

public class ControladorEmpleado {

    private final VentanaEmpleado ventanaEmpleado;
    private final RegistroEmpleados registroEmpleados;

    public ControladorEmpleado(VentanaEmpleado ventanaEmpleado, RegistroEmpleados registroEmpleados) {
        this.ventanaEmpleado = ventanaEmpleado;
        this.registroEmpleados = registroEmpleados;

        // Cada botón ejecuta la operación que le corresponde.
        ventanaEmpleado.getBotonAgregar().addActionListener(evento -> agregarRegistro());
        ventanaEmpleado.getBotonConsultar().addActionListener(evento -> consultarRegistro());
        ventanaEmpleado.getBotonModificar().addActionListener(evento -> modificarRegistro());
        ventanaEmpleado.getBotonEliminar().addActionListener(evento -> eliminarRegistro());
        cargarRegistros();
    }

    // Método para agregar un nuevo registro a la base de datos y a la tabla
    public void agregarRegistro() {
        Empleado empleado = leerFormulario();
        if (empleado == null) {
            return;
        }
        try {
            if (!registroEmpleados.agregarEmpleado(empleado)) {
                mostrarAviso("Ya existe un empleado con ese ID.");
                return;
            }
            cargarRegistros();
        } catch (SQLException error) {
            mostrarErrorBaseDeDatos(error);
        }
    }

    // Método para cargar todos los registros de la base de datos en la tabla
    public void cargarRegistros() {
        try {
            actualizarTabla(registroEmpleados.obtenerEmpleados());
        } catch (SQLException error) {
            mostrarErrorBaseDeDatos(error);
        }
    }

    private void actualizarTabla(Iterable<Empleado> empleados) {
        DefaultTableModel modeloTabla = ventanaEmpleado.getModeloTabla();
        modeloTabla.setRowCount(0);
        for (Empleado empleado : empleados) {
            modeloTabla.addRow(new Object[]{
                empleado.getIdEmpleado(), empleado.getNombreEmpleado(),
                empleado.getFechaInicio(), empleado.getFechaTermino(),
                empleado.getTipoContrato(), empleado.isPlanSalud() ? "Sí" : "No",
                empleado.isAfp() ? "Sí" : "No"
            });
        }
    }

    // Método para modificar un registro en la base de datos y en la tabla
    public void modificarRegistro() {
        Empleado empleadoActualizado = leerFormulario();
        if (empleadoActualizado == null) {
            return;
        }
        try {
            if (!registroEmpleados.modificarEmpleado(empleadoActualizado)) {
                mostrarAviso("No existe un empleado con ese ID.");
                return;
            }
            cargarRegistros();
        } catch (SQLException error) {
            mostrarErrorBaseDeDatos(error);
        }
    }

    // Método para eliminar un registro de la base de datos y de la tabla
    public void eliminarRegistro() {
        Integer idEmpleado = leerIdEmpleado();
        if (idEmpleado == null) {
            return;
        }
        try {
            if (!registroEmpleados.eliminarEmpleado(idEmpleado)) {
                mostrarAviso("No existe un empleado con ese ID.");
                return;
            }
            cargarRegistros();
        } catch (SQLException error) {
            mostrarErrorBaseDeDatos(error);
        }
    }

    // Método para consultar un registro
    public void consultarRegistro() {
        Integer idEmpleado = leerIdEmpleado();
        if (idEmpleado == null) {
            return;
        }
        Empleado empleado;
        try {
            empleado = registroEmpleados.buscarEmpleado(idEmpleado);
        } catch (SQLException error) {
            mostrarErrorBaseDeDatos(error);
            return;
        }
        if (empleado == null) {
            mostrarAviso("No existe un empleado con ese ID.");
            return;
        }

        ventanaEmpleado.getCampoNombreEmpleado().setText(empleado.getNombreEmpleado());
        ventanaEmpleado.getCampoFechaInicio().setText(empleado.getFechaInicio().toString());
        ventanaEmpleado.getCampoFechaTermino().setText(empleado.getFechaTermino().toString());
        ventanaEmpleado.getSelectorTipoContrato().setSelectedItem(empleado.getTipoContrato());
        ventanaEmpleado.getCasillaPlanSalud().setSelected(empleado.isPlanSalud());
        ventanaEmpleado.getCasillaAfp().setSelected(empleado.isAfp());
    }

    // Valida los campos obligatorios antes de crear el objeto Empleado.
    private Empleado leerFormulario() {
        Integer idEmpleado = leerIdEmpleado();
        if (idEmpleado == null) {
            return null;
        }
        String nombreEmpleado = ventanaEmpleado.getCampoNombreEmpleado().getText().trim();
        if (nombreEmpleado.isEmpty()) {
            mostrarAviso("Ingresa el nombre del empleado.");
            return null;
        }

        Date fechaInicio = leerFecha(ventanaEmpleado.getCampoFechaInicio().getText(), "Fecha Inicio");
        if (fechaInicio == null) {
            return null;
        }
        Date fechaTermino = leerFecha(ventanaEmpleado.getCampoFechaTermino().getText(), "Fecha Término");
        if (fechaTermino == null) {
            return null;
        }
        if (fechaTermino.before(fechaInicio)) {
            mostrarAviso("La fecha de término debe ser igual o posterior a la de inicio.");
            return null;
        }

        String tipoContrato = (String) ventanaEmpleado.getSelectorTipoContrato().getSelectedItem();
        if (tipoContrato == null || tipoContrato.isEmpty()) {
            mostrarAviso("Selecciona el tipo de contrato.");
            return null;
        }

        // Las casillas son opcionales. Desmarcada equivale a false.
        boolean planSalud = ventanaEmpleado.getCasillaPlanSalud().isSelected();
        boolean afp = ventanaEmpleado.getCasillaAfp().isSelected();
        return new Empleado(idEmpleado, nombreEmpleado, fechaInicio, fechaTermino, tipoContrato, planSalud, afp);
    }

    private Integer leerIdEmpleado() {
        String textoId = ventanaEmpleado.getCampoIdEmpleado().getText().trim();
        if (textoId.isEmpty()) {
            mostrarAviso("Ingresa el ID del empleado.");
            return null;
        }

        int idEmpleado;
        try {
            idEmpleado = Integer.parseInt(textoId);
        } catch (NumberFormatException error) {
            mostrarAviso("El ID debe ser un número entero positivo.");
            return null;
        }
        if (idEmpleado <= 0) {
            mostrarAviso("El ID debe ser un número entero positivo.");
            return null;
        }
        return idEmpleado;
    }

    // LocalDate comprueba que la fecha exista, por ejemplo, que febrero tenga el día indicado.
    private Date leerFecha(String texto, String nombreCampo) {
        String textoFecha = texto.trim();
        if (textoFecha.isEmpty()) {
            mostrarAviso("Completa el campo " + nombreCampo + ".");
            return null;
        }
        if (textoFecha.length() != 10 || textoFecha.startsWith("0000")) {
            mostrarAviso(nombreCampo + " debe usar el formato YYYY-MM-DD.");
            return null;
        }
        try {
            return Date.valueOf(LocalDate.parse(textoFecha));
        } catch (DateTimeParseException error) {
            mostrarAviso(nombreCampo + " debe ser una fecha válida en formato YYYY-MM-DD.");
            return null;
        }
    }

    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(ventanaEmpleado, mensaje, "Revisa los datos",
                JOptionPane.WARNING_MESSAGE);
    }

    private void mostrarErrorBaseDeDatos(SQLException error) {
        JOptionPane.showMessageDialog(ventanaEmpleado, error.getMessage(), "Error de base de datos",
                JOptionPane.ERROR_MESSAGE);
    }
}
