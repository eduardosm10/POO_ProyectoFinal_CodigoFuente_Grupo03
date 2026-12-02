package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.Empleado;

public class VentanaAcceso extends JFrame {
    private SistemaInmobiliario sistema;

    public VentanaAcceso() {
        this(new SistemaInmobiliario());
    }

    public VentanaAcceso(SistemaInmobiliario sistema) {
        this.sistema = sistema;
        initComponents();
        setResizable(false);
        btnIngresar.addActionListener(e -> iniciarSesion());
        btnSalir.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(btnIngresar);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(3);
        setTitle("Acceso - Constructora e Inmobiliaria Lima");
        getContentPane().setLayout(new BorderLayout(10, 10));
        panelEncabezado = new javax.swing.JPanel();
        panelEncabezado.setLayout(new FlowLayout());
        panelEncabezado.setBackground(new Color(25, 55, 109));
        panelEncabezado.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        lblTitulo = new javax.swing.JLabel();
        lblTitulo.setText("SISTEMA INTEGRAL INMOBILIARIO");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panelEncabezado.add(lblTitulo);
        getContentPane().add(panelEncabezado, BorderLayout.NORTH);
        centroPanel = new javax.swing.JPanel();
        centroPanel.setLayout(new BorderLayout(10, 10));
        centroPanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        lblFotografia = new javax.swing.JLabel();
        lblFotografia.setIcon(new ImageIcon(getClass().getResource("/images/login_background.png")));
        centroPanel.add(lblFotografia, BorderLayout.CENTER);
        pnlFormulario = new javax.swing.JPanel();
        pnlFormulario.setLayout(new GridLayout(3, 2, 12, 12));
        pnlFormulario.setBorder(BorderFactory.createTitledBorder("Inicio de sesión"));
        lblUsuario = new javax.swing.JLabel();
        lblUsuario.setText("Usuario:");
        txtUsuario = new javax.swing.JTextField();
        lblContrasena = new javax.swing.JLabel();
        lblContrasena.setText("Contraseña:");
        txtContrasena = new javax.swing.JPasswordField();
        btnSalir = new javax.swing.JButton();
        btnSalir.setText("Salir");
        btnIngresar = new javax.swing.JButton();
        btnIngresar.setText("Ingresar");
        btnIngresar.setBackground(new Color(25, 55, 109));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("SansSerif", Font.BOLD, 13));
        pnlFormulario.add(lblUsuario);
        pnlFormulario.add(txtUsuario);
        pnlFormulario.add(lblContrasena);
        pnlFormulario.add(txtContrasena);
        pnlFormulario.add(btnSalir);
        pnlFormulario.add(btnIngresar);
        centroPanel.add(pnlFormulario, BorderLayout.SOUTH);
        getContentPane().add(centroPanel, BorderLayout.CENTER);
        txtAyuda = new javax.swing.JTextArea();
        txtAyuda.setText("Ingrese sus credenciales para acceder a las funciones de su rol.");
        txtAyuda.setEditable(false);
        txtAyuda.setBackground(new Color(240, 244, 248));
        txtAyuda.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        getContentPane().add(txtAyuda, BorderLayout.SOUTH);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelEncabezado;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel centroPanel;
    private javax.swing.JLabel lblFotografia;
    private javax.swing.JPanel pnlFormulario;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JTextField txtUsuario;
    private javax.swing.JLabel lblContrasena;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JButton btnSalir;
    private javax.swing.JButton btnIngresar;
    private javax.swing.JTextArea txtAyuda;
    // End of variables declaration//GEN-END:variables


    private void iniciarSesion() {
        String u = txtUsuario.getText().trim();
        String p = new String(txtContrasena.getPassword()).trim();
        Empleado registroEmpleado = sistema.autenticar(u, p);
        if (registroEmpleado == null) {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas. Acceso denegado.", "Error RF09", JOptionPane.ERROR_MESSAGE);
            return;
        }
        sistema.actualizarEstadosActuales();
        new VentanaPrincipal(sistema).setVisible(true);
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaAcceso().setVisible(true));
    }
}
