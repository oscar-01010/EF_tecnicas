package Vista;

import DAO.ObservacionProgresoDAO;
import esamdo.ObservacionProgreso;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.ArrayList;

public class FrmObservacionProgreso extends JFrame {

    ObservacionProgresoDAO dao = new ObservacionProgresoDAO();
    DefaultTableModel modelo;
    JTextField txtId;
    JTextField txtFecha;
    JTextField txtDescripcion;
    JTextField txtEstudiante;
    JTextField txtInstructor;
    JComboBox<String> cmbNivel;
    JTable tabla;
    JButton btnRegistrar;
    JButton btnEliminar;
    JButton btnLimpiar;
    public FrmObservacionProgreso(){
        setTitle("Observaciones y Progreso");
        setSize(750,500);
        setLocationRelativeTo(null);
        setLayout(null);
        iniciarComponentes();
        cargarTabla();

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

        JLabel l3 = new JLabel("Nivel:");
        l3.setBounds(30,110,100,25);
        add(l3);

        cmbNivel = new JComboBox<>();

        cmbNivel.addItem("Bajo");
        cmbNivel.addItem("Regular");
        cmbNivel.addItem("Bueno");

        cmbNivel.setBounds(120,110,120,25);

        add(cmbNivel);

        JLabel l4 = new JLabel("Descripcion:");

        l4.setBounds(300,30,100,25);

        add(l4);

        txtDescripcion = new JTextField();

        txtDescripcion.setBounds(400,30,200,25);

        add(txtDescripcion);

        JLabel l5 = new JLabel("Estudiante:");

        l5.setBounds(300,70,100,25);

        add(l5);
        txtEstudiante = new JTextField();

        txtEstudiante.setBounds(400,70,120,25);

        add(txtEstudiante);

        JLabel l6 = new JLabel("Instructor:");

        l6.setBounds(300,110,100,25);

        add(l6);

        txtInstructor = new JTextField();

        txtInstructor.setBounds(400,110,120,25);

        add(txtInstructor);

        btnRegistrar = new JButton("Registrar");

        btnRegistrar.setBounds(40,170,100,30);

        add(btnRegistrar);

        btnEliminar = new JButton("Eliminar");

        btnEliminar.setBounds(170,170,100,30);

        add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");

        btnLimpiar.setBounds(300,170,100,30);

        add(btnLimpiar);

        modelo = new DefaultTableModel();


        modelo.addColumn("ID");

        modelo.addColumn("Fecha");

        modelo.addColumn("Descripcion");

        modelo.addColumn("Nivel");

        modelo.addColumn("Estudiante");

        modelo.addColumn("Instructor");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);


        scroll.setBounds(30,230,680,180);


        add(scroll);

        btnRegistrar.addActionListener(e -> registrar());


        btnEliminar.addActionListener(e -> eliminar());


        btnLimpiar.addActionListener(e -> limpiar());

        tabla.addMouseListener(new MouseAdapter(){


            public void mouseClicked(MouseEvent e){


                int fila = tabla.getSelectedRow();



                txtId.setText(
                    tabla.getValueAt(fila,0).toString()
                );


                txtFecha.setText(
                    tabla.getValueAt(fila,1).toString()
                );


                txtDescripcion.setText(
                    tabla.getValueAt(fila,2).toString()
                );


                cmbNivel.setSelectedItem(
                    tabla.getValueAt(fila,3).toString()
                );


                txtEstudiante.setText(
                    tabla.getValueAt(fila,4).toString()
                );


                txtInstructor.setText(
                    tabla.getValueAt(fila,5).toString()
                );


            }


        });


    }

    private void cargarTabla(){


        modelo.setRowCount(0);


        ArrayList<ObservacionProgreso> lista =
                dao.listar();



        for(ObservacionProgreso o : lista){



            Object fila[] = {


                o.getIdObservacion(),

                o.getFecha(),

                o.getDescripcion(),

                o.getNivel(),

                o.getIdEstudiante(),

                o.getIdInstructor()


            };



            modelo.addRow(fila);

        }

    }
    private void registrar(){
        try{
            ObservacionProgreso o =
                    new ObservacionProgreso();

            o.setFecha(
                txtFecha.getText()
            );
            o.setDescripcion(
                txtDescripcion.getText()
            );
            o.setNivel(
                cmbNivel.getSelectedItem().toString()
            );
            o.setIdEstudiante(
                Integer.parseInt(txtEstudiante.getText())
            );
            o.setIdInstructor(
                Integer.parseInt(txtInstructor.getText())
            );
            if(dao.registrar(o)){
                JOptionPane.showMessageDialog(this,
                "Observacion registrada");
                cargarTabla();
                limpiar();
            }

        }catch(Exception e){
            JOptionPane.showMessageDialog(this,
            "Ingrese valores correctos");
        }
    }
    private void eliminar(){
        int fila = tabla.getSelectedRow();
        if(fila==-1){
            JOptionPane.showMessageDialog(this,
            "Seleccione una fila");
            return;
        }
        int id =
        Integer.parseInt(
            tabla.getValueAt(fila,0).toString()
        );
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
        txtDescripcion.setText("");
        txtEstudiante.setText("");
        txtInstructor.setText("");
        cmbNivel.setSelectedIndex(0);
    }
    public static void main(String[] args){
        new FrmObservacionProgreso().setVisible(true);

    }
}
