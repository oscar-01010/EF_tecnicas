package Vista;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import DAO.EstudianteDAO;
import DAO.PagoDAO;
import DAO.MembresiaDAO;
import DAO.AsistenciaDAO;

public class FrmReportes extends JFrame {

    EstudianteDAO estudianteDAO =
            new EstudianteDAO();
    PagoDAO pagoDAO =
            new PagoDAO();
    MembresiaDAO membresiaDAO =
            new MembresiaDAO();
    AsistenciaDAO asistenciaDAO =
            new AsistenciaDAO();
    JTable tabla;
    DefaultTableModel modelo;
    public FrmReportes(){
        setTitle("Reportes del Sistema");
        setSize(650,450);
        setLocationRelativeTo(null);
        setLayout(null);
        JButton btnEst =
                new JButton("Estudiantes");
        btnEst.setBounds(30,30,120,30);
        add(btnEst);
        JButton btnPago =
                new JButton("Pagos");
        btnPago.setBounds(170,30,120,30);
        add(btnPago);
        JButton btnMem =
                new JButton("Membresias");
        btnMem.setBounds(310,30,130,30);
        add(btnMem);
        JButton btnAsis =
                new JButton("Asistencia");
        btnAsis.setBounds(460,30,120,30);
        add(btnAsis);
        modelo = new DefaultTableModel();
        modelo.addColumn("Reporte");
        modelo.addColumn("Resultado");
        tabla = new JTable(modelo);
        JScrollPane sp =
                new JScrollPane(tabla);
        sp.setBounds(30,100,550,250);
        add(sp);
        // REPORTE ESTUDIANTES
        btnEst.addActionListener(e -> {
            modelo.setRowCount(0);
            int total =
                    estudianteDAO.listar().size();
            modelo.addRow(new Object[]{
                "Total estudiantes",
                total
            });
        });
        // REPORTE PAGOS
        btnPago.addActionListener(e -> {
            modelo.setRowCount(0);
            int total =
                    pagoDAO.listar().size();
            modelo.addRow(new Object[]{
                "Total pagos",
                total
            });
        });
        // REPORTE MEMBRESIAS
        btnMem.addActionListener(e -> {
            modelo.setRowCount(0);
            int total =
                    membresiaDAO.listar().size();
            modelo.addRow(new Object[]{
                "Total membresias",
                total
            });
        });
        // REPORTE ASISTENCIA
        btnAsis.addActionListener(e -> {
            modelo.setRowCount(0);
            int total =
                    asistenciaDAO.listar().size();
            modelo.addRow(new Object[]{
                "Total asistencias",
                total
            });
        });
    }
    public static void main(String[] args){
        new FrmReportes().setVisible(true);
    }
}
