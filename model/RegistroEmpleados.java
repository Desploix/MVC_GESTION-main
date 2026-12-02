
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import controller.Conexion;

public class RegistroEmpleados {

    private final Conexion conexion = new Conexion();

    // Devuelve null si ningún empleado tiene el ID buscado.
    public Empleado buscarEmpleado(int idEmpleado) throws SQLException {
        String sql = "SELECT * FROM empleado WHERE IdEmpleado = ?";

        try (Connection con = conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idEmpleado);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Empleado(
                    rs.getInt("IdEmpleado"),
                    rs.getString("nombreEmpleado"),
                    rs.getDate("fechaInicio"),
                    rs.getDate("fechaTermino"),
                    rs.getString("tipoContrato"),
                    rs.getBoolean("planSalud"),
                    rs.getBoolean("afp")
                );
            }

        }

        return null;
    }

    // El ID identifica a cada empleado y debe ser único.
    public boolean agregarEmpleado(Empleado empleado) throws SQLException {
        String sql = "INSERT INTO empleado VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empleado.getIdEmpleado());
            ps.setString(2, empleado.getNombreEmpleado());
            ps.setDate(3, empleado.getFechaInicio());
            ps.setDate(4, empleado.getFechaTermino());
            ps.setString(5, empleado.getTipoContrato());
            ps.setBoolean(6, empleado.isPlanSalud());
            ps.setBoolean(7, empleado.isAfp());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            if (e.getSQLState() != null && e.getSQLState().startsWith("23")) {
                return false;
            }
            throw e;
        }
    }

    // Reemplaza los datos del empleado que tiene el mismo ID.
    public boolean modificarEmpleado(Empleado empleadoActualizado) throws SQLException {
        String sql = "UPDATE empleado SET nombreEmpleado = ?, fechaInicio = ?, "
                   + "fechaTermino = ?, tipoContrato = ?, planSalud = ?, afp = ? "
                   + "WHERE IdEmpleado = ?";

        try (Connection con = conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, empleadoActualizado.getNombreEmpleado());
            ps.setDate(2, empleadoActualizado.getFechaInicio());
            ps.setDate(3, empleadoActualizado.getFechaTermino());
            ps.setString(4, empleadoActualizado.getTipoContrato());
            ps.setBoolean(5, empleadoActualizado.isPlanSalud());
            ps.setBoolean(6, empleadoActualizado.isAfp());
            ps.setInt(7, empleadoActualizado.getIdEmpleado());

            return ps.executeUpdate() > 0;

        }
    }

    // remove devuelve false si el empleado buscado no existe en la base de datos.
    public boolean eliminarEmpleado(int idEmpleado) throws SQLException {
        String sql = "DELETE FROM empleado WHERE IdEmpleado = ?";

        try (Connection con = conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idEmpleado);
            return ps.executeUpdate() > 0;

        }
    }

    // Entrega una lista con todos los empleados registrados en la base de datos.
    public ArrayList<Empleado> obtenerEmpleados() throws SQLException {
        ArrayList<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT * FROM empleado";

        try (Connection con = conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                empleados.add(new Empleado(
                    rs.getInt("IdEmpleado"),
                    rs.getString("nombreEmpleado"),
                    rs.getDate("fechaInicio"),
                    rs.getDate("fechaTermino"),
                    rs.getString("tipoContrato"),
                    rs.getBoolean("planSalud"),
                    rs.getBoolean("afp")
                ));
            }

        }

        return empleados;
    }
}
