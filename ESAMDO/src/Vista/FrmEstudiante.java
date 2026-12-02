/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import DAO.EstudianteDAO;
import esamdo.Estudiante;
import DAO.MembresiaDAO;
import esamdo.Membresia;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
 
/**
 * Formulario de gestion de Estudiantes.
 * CRUD completo con conexion real a SQL Server via EstudianteDAO.
 * Incluye validaciones en UI (DNI 8 digitos, campos requeridos, edad positiva).
 */
public class FrmEstudiante extends JFrame {
 
    private EstudianteDAO dao;
    private MembresiaDAO membresiaDAO;
    private JTable tabla;
    private DefaultTableModel modelo;

 
    // Campos del formulario de registro/edicion
    private JTextField txtDni;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JTextField txtEdad;
    private JTextField txtTelefono;
    private JTextField txtDireccion;
    private JComboBox<String> cmbCategoria;
    private JComboBox<String> cmbEstado;
    
    private JComboBox<String> cmbTipoMembresia;
    private JTextField txtCostoMembresia;
    private JTextField txtInicioMembresia;
    private JTextField txtFinMembresia;
    private JComboBox<String> cmbEstadoMembresia;
    
    private JButton btnRegistrar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnBuscar;
    private JButton btnRecargar;
 
    // Panel formulario
    private JPanel panelForm;
    private JButton btnGuardar;
    private JButton btnCancelar;
 
    private int idEstudianteSeleccionado = -1;
 
    public FrmEstudiante() {
        dao = new EstudianteDAO();
        membresiaDAO = new MembresiaDAO();
        initComponents();
        cargarTabla();
    }
 
    private void initComponents() {
        setTitle("Gestion de Estudiantes - ESAM-DO");
        setSize(950, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
 
        // ---------- TABLA ----------
        String[] columnas = {"ID", "DNI", "Nombres", "Apellidos", "Edad", "Telefono", "Categoria", "Estado", "Membresia", "Grupo"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getColumnModel().getColumn(0).setMinWidth(0);
        tabla.getColumnModel().getColumn(0).setMaxWidth(0); // ocultar ID
        add(new JScrollPane(tabla), BorderLayout.CENTER);
 
        // ---------- BOTONES LATERALES ----------
        JPanel panelBotones = new JPanel(new GridLayout(5, 1, 5, 5));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
 
        btnRegistrar = new JButton("+ Registrar");
        btnEditar    = new JButton("✏ Editar");
        btnEliminar  = new JButton("🗑 Eliminar");
        btnBuscar    = new JButton("🔍 Buscar DNI");
        btnRecargar  = new JButton("↺ Recargar");
 
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnRecargar);
        add(panelBotones, BorderLayout.EAST);
 
        // ---------- PANEL FORMULARIO (oculto inicialmente) ----------
        panelForm = new JPanel(new GridLayout(14,2,5,5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Estudiante"));
        panelForm.setVisible(false);
 
        txtDni       = new JTextField();
        txtNombres   = new JTextField();
        txtApellidos = new JTextField();
        txtEdad      = new JTextField();
        txtTelefono  = new JTextField();
        txtDireccion = new JTextField();
        cmbCategoria = new JComboBox<>(new String[]{"Principiante","Intermedio","Avanzado","Competidor"});
        cmbEstado    = new JComboBox<>(new String[]{"Activo","Inactivo","Suspendido"});
        btnGuardar   = new JButton("💾 Guardar");
        btnCancelar  = new JButton("✗ Cancelar");
 
        panelForm.add(new JLabel("DNI (8 digitos):")); 
        panelForm.add(txtDni);
        panelForm.add(new JLabel("Nombres:"));         
        panelForm.add(txtNombres);
        panelForm.add(new JLabel("Apellidos:"));       
        panelForm.add(txtApellidos);
        panelForm.add(new JLabel("Edad:"));            
        panelForm.add(txtEdad);
        panelForm.add(new JLabel("Telefono:"));        
        panelForm.add(txtTelefono);
        panelForm.add(new JLabel("Direccion:"));       
        panelForm.add(txtDireccion);
        panelForm.add(new JLabel("Categoria:"));       
        panelForm.add(cmbCategoria);
        panelForm.add(new JLabel("Estado:"));          
        panelForm.add(cmbEstado);

        cmbTipoMembresia = new JComboBox<>(new String[]{"Mensual","Trimestral","Semestral","Anual"});
        txtCostoMembresia = new JTextField();
        txtInicioMembresia = new JTextField();
        txtFinMembresia = new JTextField();
        cmbEstadoMembresia = new JComboBox<>(new String[]{"Activa","Vencida"});
        panelForm.add(new JLabel("Tipo Membresía:"));
        panelForm.add(cmbTipoMembresia);
        panelForm.add(new JLabel("Costo:"));
        panelForm.add(txtCostoMembresia);
        panelForm.add(new JLabel("Fecha Inicio:"));
        panelForm.add(txtInicioMembresia);
        panelForm.add(new JLabel("Fecha Fin:"));
        panelForm.add(txtFinMembresia);
        panelForm.add(new JLabel("Estado Membresía:"));
        panelForm.add(cmbEstadoMembresia);
        panelForm.add(btnCancelar);
        panelForm.add(btnGuardar);
        add(panelForm, BorderLayout.SOUTH);
        btnRegistrar.addActionListener(e -> abrirFormularioNuevo());
        btnEditar.addActionListener   (e -> abrirFormularioEditar());
        btnEliminar.addActionListener (e -> eliminarSeleccionado());
        btnBuscar.addActionListener   (e -> buscarPorDni());
        btnRecargar.addActionListener (e -> cargarTabla());
        btnGuardar.addActionListener  (e -> guardar());
        btnCancelar.addActionListener (e -> cerrarFormulario());
    }
    // ----------------------------------------------------------------
    // Cargar tabla desde BD
    // ----------------------------------------------------------------
    private void cargarTabla() {
        modelo.setRowCount(0);
        ArrayList<Estudiante> lista = dao.listar();
        for (Estudiante e : lista) {
            modelo.addRow(new Object[]{
                e.getIdEstudiante(),
                e.getDNI(),
                e.getNombre(),
                e.getApellidos(),
                e.getEdad(),
                e.getTelefono(),
                e.getCategoria(),
                e.getEstado(),
                e.getMembresia() != null ? e.getMembresia().getTipo() : "-",
                e.getGrupo()     != null ? e.getGrupo().getNombre()   : "-"
            });
        }
    }
 
    // ----------------------------------------------------------------
    // Abrir formulario para nuevo registro
    // ----------------------------------------------------------------
    private void abrirFormularioNuevo() {
        idEstudianteSeleccionado = -1;
        limpiarFormulario();
        txtDni.setEditable(true);
        panelForm.setBorder(BorderFactory.createTitledBorder("Registrar Nuevo Estudiante"));
        panelForm.setVisible(true);
        revalidate();
    }
 
    // ----------------------------------------------------------------
    // Abrir formulario para editar fila seleccionada
    // ----------------------------------------------------------------
    private void abrirFormularioEditar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        idEstudianteSeleccionado = (int) modelo.getValueAt(fila, 0);
        txtDni.setText     ((String) modelo.getValueAt(fila, 1));
        txtNombres.setText ((String) modelo.getValueAt(fila, 2));
        txtApellidos.setText((String) modelo.getValueAt(fila, 3));
        txtEdad.setText    (String.valueOf(modelo.getValueAt(fila, 4)));
        txtTelefono.setText(modelo.getValueAt(fila, 5) != null ? (String) modelo.getValueAt(fila, 5) : "");
        cmbCategoria.setSelectedItem(modelo.getValueAt(fila, 6));
        cmbEstado.setSelectedItem   (modelo.getValueAt(fila, 7));
        txtDni.setEditable(false);  // no permitir cambiar DNI en edicion
        panelForm.setBorder(BorderFactory.createTitledBorder("Editar Estudiante"));
        panelForm.setVisible(true);
        revalidate();
    }
 
    // ----------------------------------------------------------------
    // Guardar (crear o actualizar)
    // ----------------------------------------------------------------
    private void guardar() {
        // Validaciones
        String dni       = txtDni.getText().trim();
        String nombres   = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String edadStr   = txtEdad.getText().trim();
        String telefono  = txtTelefono.getText().trim();
 
        if (dni.isEmpty() || nombres.isEmpty() || apellidos.isEmpty() || edadStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Los campos DNI, Nombres, Apellidos y Edad son obligatorios.", "Validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!dni.matches("\\d{8}")) {
            JOptionPane.showMessageDialog(this, "El DNI debe tener exactamente 8 digitos numericos.", "Validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int edad;
        try {
            edad = Integer.parseInt(edadStr);
            if (edad <= 0 || edad >= 120) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La edad debe ser un numero entre 1 y 119.", "Validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!telefono.isEmpty() && !telefono.matches("\\d{9,15}")) {
            JOptionPane.showMessageDialog(this, "El telefono debe tener entre 9 y 15 digitos.", "Validacion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        //validaciones membresia
        if (txtCostoMembresia.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese el costo de la membresía.");
            return;
        }
        if (txtInicioMembresia.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese la fecha de inicio.");
            return;
        }
        if (txtFinMembresia.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese la fecha de fin.");
            return;
        }
        Membresia m = new Membresia();
        m.setTipo((String) cmbTipoMembresia.getSelectedItem());
        m.setCosto(Double.parseDouble(txtCostoMembresia.getText()));
        m.setFechaInicio(txtInicioMembresia.getText());
        m.setFechaFin(txtFinMembresia.getText());
        m.setEstado((String) cmbEstadoMembresia.getSelectedItem());
        
        int idMembresia = membresiaDAO.registrarYRetornarId(m);
        if (idMembresia <= 0) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo registrar la membresía.");
            return;
        }
        m.setIdMembresia(idMembresia);
 
        // Crear objeto
        Estudiante e = new Estudiante();
        e.setDNI      (dni);
        e.setNombre   (nombres);
        e.setApellidos(apellidos);
        e.setEdad     (edad);
        e.setTelefono (telefono);
        e.setDireccion(txtDireccion.getText().trim());
        e.setCategoria((String) cmbCategoria.getSelectedItem());
        e.setEstado   ((String) cmbEstado.getSelectedItem());
        e.setMembresia(m);
 
        boolean ok;
        if (idEstudianteSeleccionado == -1) {
            // Nuevo
            ok = dao.registrar(e);
            if (ok) JOptionPane.showMessageDialog(this, "Estudiante registrado correctamente. ID: " + e.getIdEstudiante());
        } else {
            // Actualizar
            e.setIdEstudiante(idEstudianteSeleccionado);
            ok = dao.actualizar(e);
            if (ok) JOptionPane.showMessageDialog(this, "Estudiante actualizado correctamente.");
        }
 
        if (!ok) {
            JOptionPane.showMessageDialog(this, "Error al guardar. Verifique la conexion o que el DNI no este duplicado.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
 
        cerrarFormulario();
        cargarTabla();
    }
 
    // ----------------------------------------------------------------
    // Eliminar (baja logica)
    // ----------------------------------------------------------------
    private void eliminarSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id     = (int) modelo.getValueAt(fila, 0);
        String nom = (String) modelo.getValueAt(fila, 2) + " " + modelo.getValueAt(fila, 3);
        int conf = JOptionPane.showConfirmDialog(this,
            "¿Desactivar al estudiante " + nom + "?\n(No se eliminara de la base de datos)",
            "Confirmar", JOptionPane.YES_NO_OPTION);
        if (conf == JOptionPane.YES_OPTION) {
            if (dao.eliminar(id)) {
                JOptionPane.showMessageDialog(this, "Estudiante desactivado.");
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al desactivar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
 
    // ----------------------------------------------------------------
    // Buscar por DNI
    // ----------------------------------------------------------------
    private void buscarPorDni() {
        String dni = JOptionPane.showInputDialog(this, "Ingrese el DNI (8 digitos):");
        if (dni == null || dni.trim().isEmpty()) return;
        if (!dni.trim().matches("\\d{8}")) {
            JOptionPane.showMessageDialog(this, "DNI invalido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Estudiante e = dao.buscarPorDNI(dni.trim());
        if (e == null) {
            JOptionPane.showMessageDialog(this, "Estudiante no encontrado.", "Busqueda", JOptionPane.INFORMATION_MESSAGE);
        } else {
            // Filtrar tabla para mostrar solo ese estudiante
            modelo.setRowCount(0);
            modelo.addRow(new Object[]{
                e.getIdEstudiante(), e.getDNI(), e.getNombre(), e.getApellidos(),
                e.getEdad(), e.getTelefono(), e.getCategoria(), e.getEstado(), "-", "-"
            });
        }
    }
    private void limpiarFormulario() {
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtEdad.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        cmbCategoria.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
    }
 
    private void cerrarFormulario() {
        panelForm.setVisible(false);
        revalidate();
    }
}
