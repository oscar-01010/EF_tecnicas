/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import DAO.PagoDAO;
import esamdo.Pago;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import DAO.EstudianteDAO;
import DAO.MembresiaDAO;
import esamdo.Estudiante;
import esamdo.Membresia;

public class FrmPago extends JFrame {

    private PagoDAO dao;
    private EstudianteDAO estudianteDAO;
    private MembresiaDAO membresiaDAO;
    private JComboBox<Estudiante> cmbEstudiante;
    private JTextField txtTipo;
    private JTextField txtEstadoMembresia;

    private JTable tabla;
    private DefaultTableModel modelo;

    private JTextField txtFecha;
    private JTextField txtMonto;
    private JComboBox<String> cmbMetodo;
    private JComboBox<String> cmbEstado;
    private JButton btnRegistrar;
    private JButton btnGuardar;
    private JButton btnCancelar;
    private JPanel panelForm;

    public FrmPago() {

        dao = new PagoDAO();
        estudianteDAO = new EstudianteDAO();
        membresiaDAO = new MembresiaDAO();
        initComponents();
        
        cargarTabla();
        cargarEstudiantes();
    }

    private void initComponents() {

        setTitle("Gestión de Pagos");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        modelo = new DefaultTableModel(
            new String[]{
                "ID",
                "Fecha",
                "Monto",
                "Método",
                "Estado"
            }, 0
        );

        tabla = new JTable(modelo);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();

        btnRegistrar = new JButton("Registrar");

        panelBotones.add(btnRegistrar);

        add(panelBotones, BorderLayout.NORTH);

        panelForm = new JPanel(new GridLayout(8,2,5,5));

        txtFecha = new JTextField();
        txtMonto = new JTextField();
        cmbEstudiante = new JComboBox<>();
        txtTipo = new JTextField();
        txtTipo.setEditable(false);
        txtEstadoMembresia = new JTextField();
        txtEstadoMembresia.setEditable(false);
        cmbMetodo = new JComboBox<>(
            new String[]{
                "Efectivo",
                "Yape",
                "Plin",
                "Transferencia"
            }
        );

        cmbEstado = new JComboBox<>(
            new String[]{
                "Pagado",
                "Pendiente"
            }
        );

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        panelForm.add(new JLabel("Fecha (AAAA-MM-DD)"));
        panelForm.add(txtFecha);

        panelForm.add(new JLabel("Monto"));
        panelForm.add(txtMonto);

        panelForm.add(new JLabel("Metodo"));
        panelForm.add(cmbMetodo);

        panelForm.add(new JLabel("Estado"));
        panelForm.add(cmbEstado);

        panelForm.add(new JLabel("Estudiante"));
        panelForm.add(cmbEstudiante);

        panelForm.add(new JLabel("Tipo Membresía"));
        panelForm.add(txtTipo);
        
        panelForm.add(new JLabel("Estado Membresía"));
        panelForm.add(txtEstadoMembresia);
        
        panelForm.add(btnCancelar);
        panelForm.add(btnGuardar);

        panelForm.setVisible(false);

        add(panelForm, BorderLayout.SOUTH);

        btnRegistrar.addActionListener(
            e -> panelForm.setVisible(true)
        );

        btnCancelar.addActionListener(
            e -> panelForm.setVisible(false)
        );

        btnGuardar.addActionListener(
            e -> guardarPago()
        );
        cmbEstudiante.addActionListener(e -> {
            Estudiante est = (Estudiante) cmbEstudiante.getSelectedItem();
            if (est == null || est.getMembresia() == null) {
                return;
            }
            Membresia m = membresiaDAO.buscarPorId(
                    est.getMembresia().getIdMembresia());
            if (m != null) {
                txtTipo.setText(m.getTipo());
                txtMonto.setText(String.valueOf(m.getCosto()));
                txtEstadoMembresia.setText(m.getEstado());
            }
        });
        
    }
    private void cargarTabla() {
        modelo.setRowCount(0);
        ArrayList<Pago> lista = dao.listar();
        for (Pago p : lista) {
            modelo.addRow(new Object[]{
                p.getIdPago(),
                p.getFecha(),
                p.getMonto(),
                p.getMetodoPago(),
                p.getEstado()
            });
        }
    }
    private void cargarEstudiantes() {
        cmbEstudiante.removeAllItems();
        for (Estudiante e : estudianteDAO.listarParaCombo()) {
            cmbEstudiante.addItem(e);
        }
    }
    private void guardarPago() {
        try {
            Estudiante est = (Estudiante) cmbEstudiante.getSelectedItem();
            if (est == null) {
                JOptionPane.showMessageDialog(this,
                        "Seleccione un estudiante.");
                return;
            }
            if (est.getMembresia() == null) {
                JOptionPane.showMessageDialog(this,
                        "El estudiante no tiene una membresía.");
                return;
            }
            Membresia m = membresiaDAO.buscarPorId(
                    est.getMembresia().getIdMembresia());
            if (m == null) {
                JOptionPane.showMessageDialog(this,
                        "No se encontró la membresía.");
                return;
            }
            if (!m.getEstado().equalsIgnoreCase("Activa")) {
                JOptionPane.showMessageDialog(this,
                        "La membresía no está activa.");
                return;
            }
            if (dao.yaPago(m.getIdMembresia())) {
                JOptionPane.showMessageDialog(this,
                        "Este estudiante ya realizó el pago de su membresía.");
                return;
            }
            Pago p = new Pago();
            p.setFecha(txtFecha.getText());
            p.setMonto(Double.parseDouble(txtMonto.getText()));
            p.setMetodoPago(cmbMetodo.getSelectedItem().toString());
            p.setEstado(cmbEstado.getSelectedItem().toString());
            p.setIdEstudiante(est.getIdEstudiante());
            p.setIdMembresia(m.getIdMembresia());
            boolean ok = dao.registrar(p);
            if (ok) {
                JOptionPane.showMessageDialog(this,
                        "Pago registrado correctamente.");
                cargarTabla();
                panelForm.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al registrar el pago.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }
}
