package model;
import java.sql.Date;

// Representa los datos de un empleado.
public class Empleado {
 

    private int idEmpleado;
    private String nombreEmpleado;
    private Date fechaInicio;
    private Date fechaTermino;
    private String tipoContrato;
    private boolean planSalud;
    private boolean afp;


    // Inicializa los datos al crear un empleado.
    public Empleado(int idEmpleado, String nombreEmpleado,
                    Date fechaInicio, Date fechaTermino,
                    String tipoContrato, boolean planSalud,
                    boolean afp) {

        this.idEmpleado = idEmpleado;
        this.nombreEmpleado = nombreEmpleado;
        this.fechaInicio = fechaInicio;
        this.fechaTermino = fechaTermino;
        this.tipoContrato = tipoContrato;
        this.planSalud = planSalud;
        this.afp = afp;
    }

    // Los getters permiten consultar los datos almacenados.
    public int getIdEmpleado() {
        return idEmpleado;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public Date getFechaTermino() {
        return fechaTermino;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public boolean isPlanSalud() {
        return planSalud;
    }

    public boolean isAfp() {
        return afp;
    }


    // Los setters permiten actualizar cada dato.
    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaTermino(Date fechaTermino) {
        this.fechaTermino = fechaTermino;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public void setPlanSalud(boolean planSalud) {
        this.planSalud = planSalud;
    }

    public void setAfp(boolean afp) {
        this.afp = afp;
    }
}


