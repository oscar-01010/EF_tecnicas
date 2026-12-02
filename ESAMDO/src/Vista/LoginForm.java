/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import DAO.UsuarioDAO;
import esamdo.Usuario;
import esamdo.Administrador;
import esamdo.Recepcionista;
import esamdo.Instructor;
 
import java.awt.*;
import javax.swing.*;
 
/**
 * Formulario de Login con autenticacion real contra SQL Server.
 * - Valida usuario y contrasena contra la tabla Usuario en BD.
 * - Muestra bienvenida con el rol del usuario.
 * - Bloquea despues de 3 intentos fallidos.
 */
public class LoginForm extends JFrame {
 
    private JTextField    txtUsuario;
    private JPasswordField txtPassword;
    private JButton       btnIngresar;
    private JLabel        lblEstado;
    private int           intentosFallidos = 0;
    private static final int MAX_INTENTOS = 3;
 
    public LoginForm() {
        initComponents();
    }
 
    private void initComponents() {
        setTitle("ESAM-DO - Sistema de Gestion");
        setSize(350, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
 
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill   = GridBagConstraints.HORIZONTAL;
 
        // Titulo
        JLabel lblTitulo = new JLabel("ESAM-DO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(30, 80, 160));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);
 
        JLabel lblSub = new JLabel("Escuela de Artes Marciales", SwingConstants.CENTER);
        lblSub.setFont(new Font("Arial", Font.PLAIN, 11));
        gbc.gridy = 1;
        panel.add(lblSub, gbc);
 
        // Separador
        gbc.gridy = 2;
        panel.add(new JSeparator(), gbc);
 
        // Usuario
        gbc.gridwidth = 1; gbc.gridy = 3; gbc.gridx = 0;
        panel.add(new JLabel("Usuario:"), gbc);
        txtUsuario = new JTextField(15);
        gbc.gridx = 1;
        panel.add(txtUsuario, gbc);
 
        // Contrasena
        gbc.gridy = 4; gbc.gridx = 0;
        panel.add(new JLabel("Contraseña:"), gbc);
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);
 
        // Estado (errores)
        lblEstado = new JLabel("", SwingConstants.CENTER);
        lblEstado.setForeground(Color.RED);
        lblEstado.setFont(new Font("Arial", Font.PLAIN, 11));
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(lblEstado, gbc);
 
        // Boton
        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(30, 80, 160));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridy = 6;
        panel.add(btnIngresar, gbc);
 
        add(panel);
 
        // Enter en contrasena dispara login
        txtPassword.addActionListener(e -> login());
        btnIngresar.addActionListener(e -> login());
    }
 
    private void login() {
        if (intentosFallidos >= MAX_INTENTOS) {
            lblEstado.setText("Cuenta bloqueada. Reinicie la aplicacion.");
            btnIngresar.setEnabled(false);
            return;
        }
 
        String usuario    = txtUsuario.getText().trim();
        String contrasena = String.valueOf(txtPassword.getPassword());
 
        // Validacion basica en UI
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            lblEstado.setText("Complete usuario y contraseña.");
            return;
        }
 
        // Autenticacion contra BD
        UsuarioDAO dao  = new UsuarioDAO();
        Usuario    user = dao.iniciarSesion(usuario, contrasena);
 
        if (user != null) {
            // Login exitoso
            String rol = "";
            if (user instanceof Administrador) rol = "Administrador";
            else if (user instanceof Recepcionista) rol = "Recepcionista";
            else if (user instanceof Instructor) {
                rol = "Instructor (" + ((Instructor) user).getEspecialidad() + ")";
            }
 
            JOptionPane.showMessageDialog(this,
                "¡Bienvenido, " + user.getNombre() + "!\nRol: " + rol,
                "Acceso Concedido", JOptionPane.INFORMATION_MESSAGE);
 
            MenuPrincipal menu = new MenuPrincipal(user);
            menu.setVisible(true);
            dispose();
 
        } else {
            intentosFallidos++;
            int restantes = MAX_INTENTOS - intentosFallidos;
            if (restantes > 0) {
                lblEstado.setText("Credenciales incorrectas. Intentos restantes: " + restantes);
            } else {
                lblEstado.setText("Cuenta bloqueada por exceso de intentos.");
                btnIngresar.setEnabled(false);
            }
            txtPassword.setText("");
        }
    }
}
