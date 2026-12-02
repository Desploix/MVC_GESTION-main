package view;

//Librerias de Java AWT y Swing
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaEmpleado extends Frame {

    // Componentes de la interfaz gráfica
    private JTextField campoIdEmpleado;
    private JTextField campoNombreEmpleado;
    private JTextField campoFechaInicio;
    private JTextField campoFechaTermino;

    private JComboBox<String> selectorTipoContrato;

    private JCheckBox casillaPlanSalud;
    private JCheckBox casillaAfp;

    private JButton botonAgregar;
    private JButton botonConsultar;
    private JButton botonModificar;
    private JButton botonEliminar;


    private JTable tablaEmpleados;
    private DefaultTableModel modeloTabla;

    // Constructor de la ventana
    public VentanaEmpleado() {
        setLayout(null);
        setSize(1000, 400);
        setTitle("Sistema de Pago - MVP");
        setBackground(Color.PINK);
        setLocationRelativeTo(null);
        configurarCamposDeEntradas();
        configurarBotonesDeEventos();
        configurarTablaDeDatos();
        configurarEventos();
    }

    // Método de configuración para los campos de entrada
    private void configurarCamposDeEntradas() {
        JLabel etiquetaTitulo = new JLabel("Sistema de Gestión de Pagos");
        etiquetaTitulo.setBounds(30, 30, 300, 30);
        etiquetaTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(etiquetaTitulo);

        JLabel etiquetaIdEmpleado = new JLabel("ID Empleado:");
        etiquetaIdEmpleado.setBounds(30, 70, 100, 25);
        add(etiquetaIdEmpleado);

        campoIdEmpleado = new JTextField();
        campoIdEmpleado.setBounds(130, 70, 150, 25);
        add(campoIdEmpleado);

        JLabel etiquetaNombre = new JLabel("Nombre:");
        etiquetaNombre.setBounds(30, 105, 100, 25);
        add(etiquetaNombre);

        campoNombreEmpleado = new JTextField();
        campoNombreEmpleado.setBounds(130, 105, 150, 25);
        add(campoNombreEmpleado);

        JLabel etiquetaFechaInicio = new JLabel("Fecha Inicio:");
        etiquetaFechaInicio.setBounds(30, 140, 100, 25);
        add(etiquetaFechaInicio);

        campoFechaInicio = new JTextField();
        campoFechaInicio.setBounds(130, 140, 150, 25);
        add(campoFechaInicio);

        JLabel etiquetaFechaTermino = new JLabel("Fecha Término:");
        etiquetaFechaTermino.setBounds(30, 175, 100, 25);
        add(etiquetaFechaTermino);

        campoFechaTermino = new JTextField();
        campoFechaTermino.setBounds(130, 175, 150, 25);
        add(campoFechaTermino);

        JLabel etiquetaTipoContrato = new JLabel("Tipo Contrato:");
        etiquetaTipoContrato.setBounds(30, 210, 100, 25);
        add(etiquetaTipoContrato);

        selectorTipoContrato = new JComboBox<>(new String[]{"Indefinido", "Plazo fijo", "Por obra"});

        selectorTipoContrato.setBounds(130, 210, 150, 25);
        add(selectorTipoContrato);

        casillaPlanSalud = new JCheckBox("Plan de Salud");
        casillaPlanSalud.setOpaque(false);
        casillaPlanSalud.setBounds(30, 245, 120, 25);
        add(casillaPlanSalud);

        casillaAfp = new JCheckBox("AFP");
        casillaAfp.setOpaque(false);
        casillaAfp.setBounds(160, 245, 80, 25);
        add(casillaAfp);
    }

    // Método para configurar la tabla de datos
    private void configurarTablaDeDatos() {
        String[] columnas = {
            "ID", "Nombre", "Fecha Inicio", "Fecha Término",
            "Tipo Contrato", "Plan Salud", "AFP"
        };
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaEmpleados = new JTable(modeloTabla);
        // Los cambios se hacen con los botones del formulario.
        tablaEmpleados.setDefaultEditor(Object.class, null);

        JScrollPane recuadro = new JScrollPane(tablaEmpleados);
        recuadro.setBounds(300, 70, 670, 285);
        recuadro.getViewport().setBackground(Color.WHITE);
        add(recuadro);
    }

    // Método para configurar los botones y sus eventos
    private void configurarBotonesDeEventos() {
        botonAgregar = new JButton("Agregar");
        botonAgregar.setBounds(30, 280, 120, 30);
        add(botonAgregar);

        botonConsultar = new JButton("Consultar");
        botonConsultar.setBounds(160, 280, 120, 30);
        add(botonConsultar);

        botonModificar = new JButton("Modificar");
        botonModificar.setBounds(30, 320, 120, 30);
        add(botonModificar);

        botonEliminar = new JButton("Eliminar");
        botonEliminar.setBounds(160, 320, 120, 30);
        add(botonEliminar);
    }

    // Método para los eventos de los botones
    private void configurarEventos() {
       

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    // Permiten al controlador leer el formulario y conectar los botones.
    public JTextField getCampoIdEmpleado() {
        return campoIdEmpleado;
    }

    public JTextField getCampoNombreEmpleado() {
        return campoNombreEmpleado;
    }

    public JTextField getCampoFechaInicio() {
        return campoFechaInicio;
    }

    public JTextField getCampoFechaTermino() {
        return campoFechaTermino;
    }

    public JComboBox<String> getSelectorTipoContrato() {
        return selectorTipoContrato;
    }

    public JCheckBox getCasillaPlanSalud() {
        return casillaPlanSalud;
    }

    public JCheckBox getCasillaAfp() {
        return casillaAfp;
    }

    public JButton getBotonAgregar() {
        return botonAgregar;
    }

    public JButton getBotonConsultar() {
        return botonConsultar;
    }

    public JButton getBotonModificar() {
        return botonModificar;
    }

    public JButton getBotonEliminar() {
        return botonEliminar;
    }

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }
}
