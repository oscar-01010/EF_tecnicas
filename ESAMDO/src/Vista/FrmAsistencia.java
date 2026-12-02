/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import DAO.EstudianteDAO;
import esamdo.Estudiante;
import DAO.AsistenciaDAO;
import esamdo.Asistencia;
import DAO.GrupoDAO;
import esamdo.Grupo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.ArrayList;

public class FrmAsistencia extends JFrame {
    AsistenciaDAO dao = new AsistenciaDAO();
    EstudianteDAO estudianteDAO = new EstudianteDAO();
    GrupoDAO grupoDAO = new GrupoDAO();
    
    JComboBox<Estudiante> cmbEstudiante;
    JComboBox<Grupo> cmbGrupo;
    
    DefaultTableModel modelo;
    JTextField txtId;
    JTextField txtFecha;

    JComboBox<String> cmbEstado;
    JTable tabla;
    JButton btnRegistrar;
    JButton btnEditar;
    JButton btnEliminar;
    JButton btnLimpiar;
    public FrmAsistencia() {
        setTitle("Registro de Asistencia");
        setSize(700,500);
        setLocationRelativeTo(null);
        setLayout(null);
        
        iniciarComponentes();
        cargarTabla();
        cargarEstudiantes();
        cargarGrupos();
    }
    private void iniciarComponentes(){
        JLabel l1 = new JLabel("ID:");
        l1.setBounds(30,30,100,25);
        add(l1);
        txtId = new JTextField();
        txtId.setBounds(120,30,120,25);
        txtId.setEnabled(false);
        add(txtId);
        JLabel l2 = new JLabel("Fecha:");
        l2.setBounds(30,70,100,25);
        add(l2);
        txtFecha = new JTextField();
        txtFecha.setBounds(120,70,120,25);
        add(txtFecha);
        JLabel l3 = new JLabel("Estado:");
        l3.setBounds(30,110,100,25);
        add(l3);
        cmbEstado = new JComboBox<>();
        cmbEstado.addItem("Presente");
        cmbEstado.addItem("Ausente");
        cmbEstado.setBounds(120,110,120,25);
        add(cmbEstado);
        JLabel l4 = new JLabel("Estudiante:");
        l4.setBounds(300,30,100,25);
        add(l4);
        cmbEstudiante = new JComboBox<>();
        cmbEstudiante.setBounds(390,30,200,25);
        add(cmbEstudiante);
        //diseño formulario
        JLabel l5 = new JLabel("Grupo:");
        l5.setBounds(300,70,100,25);
        add(l5);
        cmbGrupo = new JComboBox<>();
        cmbGrupo.setBounds(390,70,200,25);
        add(cmbGrupo);
        
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(30,160,100,30);
        add(btnRegistrar);
        btnEditar = new JButton("Editar");
        btnEditar.setBounds(150,160,100,30);
        add(btnEditar);
        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(270,160,100,30);
        add(btnEliminar);
        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(390,160,100,30);
        add(btnLimpiar);
        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Fecha");
        modelo.addColumn("Estado");
        modelo.addColumn("Estudiante");
        modelo.addColumn("Grupo");
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(30,220,620,200);
        add(scroll);
        btnRegistrar.addActionListener(e -> registrar());
        btnEditar.addActionListener(e -> editar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        tabla.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                int fila = tabla.getSelectedRow();
                txtId.setText(
                    tabla.getValueAt(fila,0).toString()
                );
                txtFecha.setText(
                    tabla.getValueAt(fila,1).toString()
                );
                cmbEstado.setSelectedItem(
                    tabla.getValueAt(fila,2).toString()
                );
                for(int i=0;i<cmbEstudiante.getItemCount();i++){
                    Estudiante estudiante =
                            cmbEstudiante.getItemAt(i);
                    if(estudiante.getIdEstudiante()==
                            Integer.parseInt(
                                    tabla.getValueAt(fila,3).toString())){
                        cmbEstudiante.setSelectedIndex(i);
                        break;
                    }
                                    
                }
                for(int i=0;i<cmbGrupo.getItemCount();i++){
                    Grupo g = cmbGrupo.getItemAt(i);
                    if(g.getIdGrupo()==
                            Integer.parseInt(
                                    tabla.getValueAt(fila,4).toString())){
                        cmbGrupo.setSelectedIndex(i);
                        break;
                    }
                }
            }
        });

    }
    private void cargarTabla(){
        modelo.setRowCount(0);
        ArrayList<Asistencia> lista = dao.listar();
        for(Asistencia a : lista){
            Object fila[] = {
                a.getIdAsistencia(),
                a.getFecha(),
                a.getEstado(),
                a.getIdEstudiante(),
                a.getIdGrupo()
            };
            modelo.addRow(fila);
        }
    }
    private void registrar(){
        Estudiante est =
                (Estudiante)cmbEstudiante.getSelectedItem();
        if(est==null){
            JOptionPane.showMessageDialog(this,
                    "Seleccione un estudiante");
            return;
        }
        if(!estudianteDAO.tieneMembresiaActiva(est.getIdEstudiante())){
            JOptionPane.showMessageDialog(this,
                    "El estudiante no tiene una membresía activa.");
            return;
        }
        Asistencia a = new Asistencia();
        a.setFecha(txtFecha.getText());
        a.setEstado(
                cmbEstado.getSelectedItem().toString()
        );
        a.setIdEstudiante(est.getIdEstudiante());
        Grupo grupo =
                (Grupo)cmbGrupo.getSelectedItem();
        if(grupo == null){
            JOptionPane.showMessageDialog(this,
                    "Seleccione un grupo.");
            return;
        }
        a.setIdGrupo(grupo.getIdGrupo());
        
        if(dao.registrar(a)){
            JOptionPane.showMessageDialog(this,
                    "Asistencia registrada.");
            cargarTabla();
            limpiar();
        }
    }
    private void editar(){
        Asistencia a = new Asistencia();
        a.setIdAsistencia(
                Integer.parseInt(txtId.getText())
        );
        a.setFecha(
                txtFecha.getText()
        );
        a.setEstado(
                cmbEstado.getSelectedItem().toString()
        );
        Estudiante est =
                (Estudiante)cmbEstudiante.getSelectedItem();
        if(est == null){
            JOptionPane.showMessageDialog(this,
                    "Seleccione un estudiante.");
            return;
        }
        a.setIdEstudiante(
                est.getIdEstudiante()
        );
        Grupo grupo =
                (Grupo)cmbGrupo.getSelectedItem();
        if(grupo == null){
            JOptionPane.showMessageDialog(this,
                    "Seleccione un grupo.");
            return;
        }
        a.setIdGrupo(
                grupo.getIdGrupo()
        );
        if(dao.actualizar(a)){
            JOptionPane.showMessageDialog(this,
                    "Actualizado correctamente");
            cargarTabla();
            limpiar();
        }else{
            JOptionPane.showMessageDialog(this,
                    "Error al actualizar asistencia");
        }
    }
    private void eliminar(){
        int id = Integer.parseInt(txtId.getText());
        if(dao.eliminar(id)){
            JOptionPane.showMessageDialog(this,
            "Eliminado");
            cargarTabla();
            limpiar();
        }
    }
    private void limpiar(){
        txtId.setText("");
        txtFecha.setText("");
        cmbEstudiante.setSelectedIndex(-1);
        cmbGrupo.setSelectedIndex(-1);
        cmbEstado.setSelectedIndex(0);
        
    }
    public static void main(String args[]){
        new FrmAsistencia().setVisible(true);

    }
    private void cargarEstudiantes(){
        cmbEstudiante.removeAllItems();
        for(Estudiante e : estudianteDAO.listarParaCombo()){
            cmbEstudiante.addItem(e);
        }
    }
    private void cargarGrupos(){
        cmbGrupo.removeAllItems();
        for(Grupo g : grupoDAO.listar()){
            cmbGrupo.addItem(g);

        }
    }
}