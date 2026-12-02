/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import DAO.MembresiaDAO;
import esamdo.Membresia;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import DAO.EstudianteDAO;
import esamdo.Estudiante;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class FrmMembresia extends JFrame {
    private MembresiaDAO dao;
    private EstudianteDAO estudianteDAO;
    private JComboBox<Estudiante> cmbEstudiante;
    private ArrayList<Estudiante> listaEstudiantes;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtTipo;
    private JTextField txtInicio;
    private JTextField txtFin;
    private JTextField txtCosto;
    private JComboBox<String> cmbEstado;
    private JButton btnRegistrar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnRecargar;
    private JButton btnGuardar;
    private JButton btnCancelar;
    private JPanel panelForm;
    private int idSeleccionado = -1;
    public FrmMembresia() {
        dao = new MembresiaDAO();
        estudianteDAO = new EstudianteDAO();
        initComponents();
        cargarEstudiantes();
        cargarTabla();
    }
    private void initComponents() {
        setTitle("Gestión de Membresías");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        String[] columnas = {
                "ID", "Tipo", "Inicio", "Fin", "Estado", "Costo"
        };
        modelo = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 5, 5));
        btnRegistrar = new JButton("Registrar");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnRecargar = new JButton("Recargar");
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnRecargar);
        add(panelBotones, BorderLayout.EAST);
        panelForm = new JPanel(new GridLayout(7,2,5,5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos Membresía"));
        txtTipo = new JTextField();
        txtInicio = new JTextField();
        txtFin = new JTextField();
        txtCosto = new JTextField();
        cmbEstudiante = new JComboBox<>();
        cmbEstado = new JComboBox<>(new String[]{"Activa", "Vencida"});
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        panelForm.add(new JLabel("Estudiante"));
        panelForm.add(cmbEstudiante);
        panelForm.add(new JLabel("Tipo"));
        panelForm.add(txtTipo);
        panelForm.add(new JLabel("Fecha Inicio"));
        panelForm.add(txtInicio);
        panelForm.add(new JLabel("Fecha Fin"));
        panelForm.add(txtFin);
        panelForm.add(new JLabel("Estado"));
        panelForm.add(cmbEstado);
        panelForm.add(new JLabel("Costo"));
        panelForm.add(txtCosto);
        panelForm.add(btnCancelar);
        panelForm.add(btnGuardar);
        panelForm.setVisible(false);
        add(panelForm, BorderLayout.SOUTH);
        btnRegistrar.addActionListener(e -> abrirNuevo());
        btnEditar.addActionListener(e -> abrirEditar());
        btnEliminar.addActionListener(e -> eliminar());
        btnRecargar.addActionListener(e -> cargarTabla());
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> panelForm.setVisible(false));
    }
    private void cargarTabla() {
        modelo.setRowCount(0);
        ArrayList<Membresia> lista = dao.listar();
        for (Membresia m : lista) {
            modelo.addRow(new Object[]{
                    m.getIdMembresia(),
                    m.getTipo(),
                    m.getFechaInicio(),
                    m.getFechaFin(),
                    m.getEstado(),
                    m.getCosto()
            });
        }
    }
    private void cargarEstudiantes(){
        listaEstudiantes = estudianteDAO.listarParaCombo();
        cmbEstudiante.removeAllItems();
        for(Estudiante e: listaEstudiantes){
            cmbEstudiante.addItem(e);
        }
    }
    private void abrirNuevo() {
        idSeleccionado = -1;
        txtTipo.setText("");
        txtInicio.setText("");
        txtFin.setText("");
        txtCosto.setText("");
        cmbEstudiante.setSelectedIndex(-1);
        panelForm.setVisible(true);
    }
    private void abrirEditar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una membresía");
            return;
        }
        idSeleccionado = (int) modelo.getValueAt(fila, 0);
        txtTipo.setText(modelo.getValueAt(fila, 1).toString());
        txtInicio.setText(modelo.getValueAt(fila, 2).toString());
        txtFin.setText(modelo.getValueAt(fila, 3).toString());
        cmbEstado.setSelectedItem(modelo.getValueAt(fila, 4).toString());
        txtCosto.setText(modelo.getValueAt(fila, 5).toString());
        panelForm.setVisible(true);
    }
    private void guardar() {
        if (!validarFormulario()) {
            return;
        }
        Membresia m = new Membresia();
        m.setTipo(txtTipo.getText());
        m.setFechaInicio(txtInicio.getText());
        m.setFechaFin(txtFin.getText());
        m.setEstado(cmbEstado.getSelectedItem().toString());
        m.setCosto(Double.parseDouble(txtCosto.getText()));
        boolean ok;
        if (idSeleccionado == -1) {
            Estudiante estudiante = (Estudiante) cmbEstudiante.getSelectedItem();
            int idNuevaMembresia = dao.registrarYRetornarId(m);
            if (idNuevaMembresia > 0) {
                m.setIdMembresia(idNuevaMembresia);
                estudianteDAO.actualizarMembresiaEstudiante(
                       estudiante.getIdEstudiante(),
                        idNuevaMembresia);
                ok = true;
            }else {
                ok = false;
            }
        }else {
            m.setIdMembresia(idSeleccionado);
            ok = dao.actualizar(m);
        }
        if (ok) {
            JOptionPane.showMessageDialog(this, "Guardado correctamente");
            cargarTabla();
            panelForm.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(this, "Error al guardar");
        }
    }
    private boolean validarFormulario() {
        if (cmbEstudiante.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un estudiante");
            return false;
        }
        if (txtTipo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el tipo de membresía");
            txtTipo.requestFocus();
            return false;
        }
        if (txtInicio.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fecha de inicio inválida");
            txtInicio.requestFocus();
            return false;
        }
        if (txtFin.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fecha de fin inválida");
            txtFin.requestFocus();
            return false;
        }
        LocalDate inicio;
        LocalDate fin;
        try {
            inicio = LocalDate.parse(txtInicio.getText());
            fin = LocalDate.parse(txtFin.getText());
        }catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                    "Las fechas deben tener el formato AAAA-MM-DD");
            return false;
        }
        if (!fin.isAfter(inicio)) {
            JOptionPane.showMessageDialog(this,
                    "La fecha fin debe ser mayor que la fecha inicio");
            return false;
        }
        double costo;
        try {
            costo = Double.parseDouble(txtCosto.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese un costo numérico");
            txtCosto.requestFocus();
            return false;
        }
        if (costo <= 0) {
            JOptionPane.showMessageDialog(this,
                    "El costo debe ser mayor que cero");
            txtCosto.requestFocus();
            return false;
        }
        Estudiante estudiante = (Estudiante) cmbEstudiante.getSelectedItem();
        if (estudianteDAO.tieneMembresiaActiva(estudiante.getIdEstudiante())) {
            JOptionPane.showMessageDialog(this,
                    "El estudiante ya tiene una membresía activa");
            return false;
        }
        return true;
    }
    private void eliminar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila");
            return;
        }
        int id = (int) modelo.getValueAt(fila, 0);
        if (dao.eliminar(id)) {
            JOptionPane.showMessageDialog(this, "Eliminado");
            cargarTabla();
        }
    }
}
