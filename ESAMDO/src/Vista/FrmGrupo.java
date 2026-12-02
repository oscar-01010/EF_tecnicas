/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import DAO.GrupoDAO;
import esamdo.Grupo;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmGrupo extends JFrame {

    private GrupoDAO dao;

    private JTable tabla;
    private DefaultTableModel modelo;

    private JTextField txtNombre;
    private JTextField txtCapacidad;
    private JComboBox<String> cmbNivel;

    private JButton btnRegistrar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnRecargar;

    private JButton btnGuardar;
    private JButton btnCancelar;

    private JPanel panelForm;

    private int idGrupoSeleccionado = -1;

    public FrmGrupo() {

        dao = new GrupoDAO();

        initComponents();
        cargarTabla();
    }

    private void initComponents() {

        setTitle("Gestión de Grupos");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5,5));

        String[] columnas = {
            "ID",
            "Nombre",
            "Nivel",
            "Capacidad"
        };

        modelo = new DefaultTableModel(columnas,0){
            @Override
            public boolean isCellEditable(int r,int c){
                return false;
            }
        };

        tabla = new JTable(modelo);

        tabla.getColumnModel().getColumn(0).setMinWidth(0);
        tabla.getColumnModel().getColumn(0).setMaxWidth(0);

        add(new JScrollPane(tabla),BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(
                new GridLayout(4,1,5,5));

        btnRegistrar = new JButton("Registrar");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnRecargar = new JButton("Recargar");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnRecargar);

        add(panelBotones,BorderLayout.EAST);

        panelForm = new JPanel(
                new GridLayout(4,2,5,5));

        panelForm.setBorder(
                BorderFactory.createTitledBorder(
                        "Datos del Grupo"));

        txtNombre = new JTextField();

        txtCapacidad = new JTextField();

        cmbNivel = new JComboBox<>(
                new String[]{
                    "Principiante",
                    "Intermedio",
                    "Avanzado"
                });

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        panelForm.add(new JLabel("Nombre"));
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("Nivel"));
        panelForm.add(cmbNivel);

        panelForm.add(new JLabel("Capacidad"));
        panelForm.add(txtCapacidad);

        panelForm.add(btnCancelar);
        panelForm.add(btnGuardar);

        panelForm.setVisible(false);

        add(panelForm,BorderLayout.SOUTH);

        btnRegistrar.addActionListener(
                e -> abrirFormularioNuevo());

        btnEditar.addActionListener(
                e -> abrirFormularioEditar());

        btnEliminar.addActionListener(
                e -> eliminarGrupo());

        btnRecargar.addActionListener(
                e -> cargarTabla());

        btnGuardar.addActionListener(
                e -> guardarGrupo());

        btnCancelar.addActionListener(
                e -> cerrarFormulario());
    }

    private void cargarTabla() {

        modelo.setRowCount(0);

        ArrayList<Grupo> lista = dao.listar();

        for(Grupo g : lista){

            modelo.addRow(new Object[]{
                g.getIdGrupo(),
                g.getNombre(),
                g.getNivel(),
                g.getCapacidad()
            });
        }
    }

    private void abrirFormularioNuevo(){

        idGrupoSeleccionado = -1;

        txtNombre.setText("");
        txtCapacidad.setText("");

        panelForm.setVisible(true);
    }

    private void abrirFormularioEditar(){

        int fila = tabla.getSelectedRow();

        if(fila == -1){

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un grupo");

            return;
        }

        idGrupoSeleccionado =
                (int)modelo.getValueAt(fila,0);

        txtNombre.setText(
                modelo.getValueAt(fila,1).toString());

        cmbNivel.setSelectedItem(
                modelo.getValueAt(fila,2));

        txtCapacidad.setText(
                modelo.getValueAt(fila,3).toString());

        panelForm.setVisible(true);
    }

    private void guardarGrupo(){
        System.out.println("ENTRO A GUARDAR");

        String nombre =
                txtNombre.getText().trim();

        String nivel =
                cmbNivel.getSelectedItem().toString();

        String cap =
                txtCapacidad.getText().trim();

        if(nombre.isEmpty() || cap.isEmpty()){

            JOptionPane.showMessageDialog(
                    this,
                    "Complete todos los campos");

            return;
        }

        Grupo g = new Grupo();

        g.setNombre(nombre);
        g.setNivel(nivel);
        g.setCapacidad(
                Integer.parseInt(cap));

        boolean ok;

        if(idGrupoSeleccionado == -1){

            ok = dao.registrar(g);

        }else{

            g.setIdGrupo(
                    idGrupoSeleccionado);

            ok = dao.actualizar(g);
        }

        if(ok){

            JOptionPane.showMessageDialog(
                    this,
                    "Operación realizada");

            cargarTabla();
            cerrarFormulario();

        }else{

            JOptionPane.showMessageDialog(
                    this,
                    "Error al guardar");
        }
    }

    private void eliminarGrupo(){

        int fila = tabla.getSelectedRow();

        if(fila == -1){

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un grupo");

            return;
        }

        int id =
                (int)modelo.getValueAt(fila,0);

        if(dao.eliminar(id)){

            JOptionPane.showMessageDialog(
                    this,
                    "Grupo eliminado");

            cargarTabla();
        }
    }

    private void cerrarFormulario(){

        panelForm.setVisible(false);
    }
}

