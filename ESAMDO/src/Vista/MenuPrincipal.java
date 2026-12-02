/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import esamdo.Usuario;
import esamdo.Administrador;
import esamdo.Recepcionista;
import esamdo.Instructor;
 
import java.awt.*;
import javax.swing.*;

import Vista.FrmMembresia;
import Vista.FrmGrupo;
import Vista.FrmPago;
import Vista.FrmReportes;


public class MenuPrincipal extends JFrame {
 
    private Usuario usuarioActual;
 
    public MenuPrincipal(Usuario usuario) {
        this.usuarioActual = usuario;
        initComponents();
    }
 
    /** Constructor legacy sin usuario (compatibilidad con LoginForm original) */
    public MenuPrincipal() {
        this.usuarioActual = null;
        initComponents();
    }
 
    private void initComponents() {
        String titulo = "Sistema ESAM-DO";
        if (usuarioActual != null)
            titulo += "  |  " + usuarioActual.getNombre();
        setTitle(titulo);
        setSize(420, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
        boolean esAdmin   = usuarioActual instanceof Administrador || usuarioActual == null;
        boolean esRecep   = usuarioActual instanceof Recepcionista;
        boolean esInst    = usuarioActual instanceof Instructor;
 
        JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
 
        // Encabezado
        JLabel lblTitulo = new JLabel("ESAM-DO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(30,80,160));
        panel.add(lblTitulo);
 
        if (usuarioActual != null) {
            String rolStr = esAdmin ? "Administrador" : esRecep ? "Recepcionista" : "Instructor";
            JLabel lblRol = new JLabel("Rol: " + rolStr, SwingConstants.CENTER);
            lblRol.setFont(new Font("Arial", Font.ITALIC, 12));
            panel.add(lblRol);
        }
        panel.add(new JSeparator());
 
        // Boton Estudiantes
        if (esAdmin || esRecep) {
            JButton btnEstudiantes = crearBoton("👤  Estudiantes");
            btnEstudiantes.addActionListener(e -> new FrmEstudiante().setVisible(true));
            panel.add(btnEstudiantes);
        }
 
        // Boton Membresias
        if (esAdmin || esRecep) {
            JButton btnMembresia = crearBoton("💳 Membresías");
            btnMembresia.addActionListener(e ->
                new FrmMembresia().setVisible(true)
            );
            panel.add(btnMembresia);
          
        }
 
        // Boton Pagos
        if (esAdmin || esRecep) {
            JButton btnPagos = crearBoton("💳  Pagos");
            btnPagos.addActionListener(e -> 
            {
                FrmPago frm = new FrmPago();
                frm.setVisible(true);
                
            });
            panel.add(btnPagos);

        }
 
        // Boton Asistencias
        JButton btnAsistencias = crearBoton("📋  Asistencias");
        btnAsistencias.addActionListener(e -> 
        {
            FrmAsistencia frm = new FrmAsistencia();
            frm.setVisible(true); 
        });
        panel.add(btnAsistencias);

        // Boton Observaciones
        if (esAdmin || esInst) {
            JButton btnObs = crearBoton("📝  Observaciones Progreso");
            btnObs.addActionListener(e -> 
            {
                FrmObservacionProgreso frm =
                new FrmObservacionProgreso();
                frm.setVisible(true);
            });
            panel.add(btnObs);


        }
 
        // Boton Grupos/Horarios
        if (esAdmin) {
                JButton btnGrupos = crearBoton("🥋  Grupos y Horarios");
                btnGrupos.addActionListener(e -> new FrmGrupo().setVisible(true));
                panel.add(btnGrupos);
        }
 
        // Boton Reportes (solo admin)
        if (esAdmin) {
            JButton btnReportes = crearBoton("📊  Reportes");
            btnReportes.addActionListener(e -> 
            {
                FrmReportes frm = new FrmReportes();
                frm.setVisible(true);
            });
            panel.add(btnReportes);

        }
 
        panel.add(new JSeparator());
 
        // Salir
        JButton btnSalir = crearBoton("🚪  Cerrar Sesion");
        btnSalir.setBackground(new Color(200, 50, 50));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.addActionListener(e -> {
            int ok = JOptionPane.showConfirmDialog(this, "¿Cerrar sesion?", "Salir", JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                new LoginForm().setVisible(true);
                dispose();
            }
        });
        panel.add(btnSalir);
 
        add(panel);
    }
 
    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        return btn;
    }
 
    private void mostrarReportes() {
        // Aqui se puede abrir FrmReportes en el futuro
        JOptionPane.showMessageDialog(this,
            "Reportes disponibles:\n" +
            "- Total de estudiantes por categoria\n" +
            "- Pagos del mes\n" +
            "- Membresias vencidas\n" +
            "- Inasistencias frecuentes\n\n" +
            "(Modulo FrmReportes en desarrollo)",
            "Reportes", JOptionPane.INFORMATION_MESSAGE);
    }
}
