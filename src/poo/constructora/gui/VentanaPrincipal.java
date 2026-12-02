package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

/** Menú principal: cada función se abre en su propio JFrame. */
public class VentanaPrincipal extends JFrame {
    private SistemaInmobiliario sistema;
    private VentanaModulo ventanaActiva;

    // Constructor de vista previa para el diseñador, sin sesión real.
    public VentanaPrincipal() {
        initComponents();
        setSize(740, 470);
    }

    public VentanaPrincipal(SistemaInmobiliario sistema) {
        this.sistema = sistema;
        Empleado empleado = sistema.getActualUsuario();
        if (empleado == null) throw new IllegalArgumentException("Inicie sesión primero.");
        initComponents();
        usuario.setText("Sesión: " + empleado.getNombreCompleto() + " | " + empleado.getRol());
        salir.addActionListener(e -> {
            cerrarModulo();
            sistema.cerrarSesion();
            new VentanaAcceso(sistema).setVisible(true);
            dispose();
        });
        // Los botones son editables en Design. Se habilitan solo los del rol autenticado.
        opciones.removeAll();
        String rol = empleado.getRol();
        if (rol.equals("Administrador")) {
            agregarOpcion(btnOpcion1, "1. Personal (RF01)", () -> abrirPersonal());
            agregarOpcion(btnOpcion2, "2. Proyectos y unidades (RF02)", () -> abrirProyectos());
            agregarOpcion(btnOpcion3, "3. Adicionales y paquetes (RF04)", () -> abrirAdicionales());
            agregarOpcion(btnOpcion4, "4. Mapa por torre y piso (RF10)", () -> abrirMapa());
            agregarOpcion(btnOpcion5, "5. Reportes gerenciales (RF08)", () -> abrirReportes());
        } else if (rol.equals("Asesor Inmobiliario")) {
            agregarOpcion(btnOpcion1, "1. Clientes (RF03)", () -> abrirClientes());
            agregarOpcion(btnOpcion2, "2. Mapa por torre y piso (RF10)", () -> abrirMapa());
            agregarOpcion(btnOpcion3, "3. Nueva venta / separación (RF05)", () -> abrirSeparacion());
            agregarOpcion(btnOpcion4, "4. Ventas, pagos y facturación (RF06-RF07)", () -> abrirPagos());
        } else if (rol.equals("Ingeniero Residente")) {
            agregarOpcion(btnOpcion1, "1. Avance de obra y entrega (RF06)", () -> abrirObra());
            agregarOpcion(btnOpcion2, "2. Mapa por torre y piso (RF10)", () -> abrirMapa());
        }
        setSize(740, 470);
        setLocationRelativeTo(null);
        sistema.actualizarEstadosActuales();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(3);
        setTitle("Constructora e Inmobiliaria Lima - Menú principal");
        getContentPane().setLayout(new BorderLayout(10, 10));
        superior = new javax.swing.JPanel();
        superior.setLayout(new BorderLayout());
        superior.setBackground(new Color(25, 55, 109));
        superior.setBorder(BorderFactory.createEmptyBorder(14, 15, 14, 15));
        usuario = new javax.swing.JLabel();
        usuario.setText("Sesión: Administrador");
        usuario.setForeground(Color.WHITE);
        usuario.setFont(new Font("SansSerif", Font.BOLD, 13));
        salir = new javax.swing.JButton();
        salir.setText("Cerrar sesión");
        superior.add(usuario, BorderLayout.WEST);
        superior.add(salir, BorderLayout.EAST);
        getContentPane().add(superior, BorderLayout.NORTH);
        opciones = new javax.swing.JPanel();
        opciones.setLayout(new GridLayout(0, 1, 10, 10));
        opciones.setBorder(BorderFactory.createEmptyBorder(20, 45, 25, 45));
        btnOpcion1 = new javax.swing.JButton();
        btnOpcion1.setText("1. Personal (RF01)");
        btnOpcion1.setFont(new Font("SansSerif", Font.BOLD, 14));
        opciones.add(btnOpcion1);
        btnOpcion2 = new javax.swing.JButton();
        btnOpcion2.setText("2. Proyectos y unidades (RF02)");
        btnOpcion2.setFont(new Font("SansSerif", Font.BOLD, 14));
        opciones.add(btnOpcion2);
        btnOpcion3 = new javax.swing.JButton();
        btnOpcion3.setText("3. Adicionales y paquetes (RF04)");
        btnOpcion3.setFont(new Font("SansSerif", Font.BOLD, 14));
        opciones.add(btnOpcion3);
        btnOpcion4 = new javax.swing.JButton();
        btnOpcion4.setText("4. Mapa por torre y piso (RF10)");
        btnOpcion4.setFont(new Font("SansSerif", Font.BOLD, 14));
        opciones.add(btnOpcion4);
        btnOpcion5 = new javax.swing.JButton();
        btnOpcion5.setText("5. Reportes gerenciales (RF08)");
        btnOpcion5.setFont(new Font("SansSerif", Font.BOLD, 14));
        opciones.add(btnOpcion5);
        getContentPane().add(opciones, BorderLayout.CENTER);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel superior;
    private javax.swing.JLabel usuario;
    private javax.swing.JButton salir;
    private javax.swing.JPanel opciones;
    private javax.swing.JButton btnOpcion1;
    private javax.swing.JButton btnOpcion2;
    private javax.swing.JButton btnOpcion3;
    private javax.swing.JButton btnOpcion4;
    private javax.swing.JButton btnOpcion5;
    // End of variables declaration//GEN-END:variables


    private void agregarOpcion(JButton boton, String texto, AccionPantalla accion) {
        boton.setText(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 14));
        boton.addActionListener(e -> {
            try { accion.run(); }
            catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
        });
        opciones.add(boton);
    }

    private void cerrarModulo() {
        if (ventanaActiva != null) {
            ventanaActiva.dispose();
            ventanaActiva = null;
        }
    }

    private void mostrarModulo(VentanaModulo ventana) {
        cerrarModulo();
        ventanaActiva = ventana;
        ventana.setVisible(true);
    }

    public VentanaModulo getVentanaActiva() { return ventanaActiva; }

    private void abrirPersonal() { mostrarModulo(new VentanaPersonal(sistema)); }
    private void abrirProyectos() { mostrarModulo(new VentanaProyectos(sistema)); }
    private void abrirAdicionales() { mostrarModulo(new VentanaAdicionales(sistema)); }
    private void abrirClientes() { mostrarModulo(new VentanaClientes(sistema)); }
    private void abrirSeparacion() { mostrarModulo(new VentanaSeparacion(sistema)); }
    private void abrirPagos() { mostrarModulo(new VentanaPagos(sistema)); }
    private void abrirObra() { mostrarModulo(new VentanaObra(sistema)); }
    private void abrirReportes() { mostrarModulo(new VentanaReportes(sistema)); }
    private void abrirMapa() { mostrarModulo(new VentanaMapa(sistema)); }

    @Override
    public void dispose() {
        cerrarModulo();
        super.dispose();
    }
}
