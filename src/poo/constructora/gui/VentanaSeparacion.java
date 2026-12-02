package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

public class VentanaSeparacion extends VentanaModulo {

    public VentanaSeparacion() {
        super();
        initComponents();
        setSize(1120, 700);
    }

    public VentanaSeparacion(SistemaInmobiliario sistema) {
        super(sistema, "Nueva venta / separación (RF05)", "Asesor Inmobiliario");
        initComponents();
        configurarEventos();
        setSize(1120, 700);
        setLocationRelativeTo(null);
        actualizarAll();
    }

    private void configurarEventos() {
        AccionPantalla recargarCombos = () -> {
            unidadCombo.removeAllItems();
            Proyecto p = (Proyecto) ventaProyectoCombo.getSelectedItem();
            if (p != null) {
                for (int i = 0; i < p.getCantidadUnidades(); i++) if(p.getUnidades()[i].getEstado().equals("Disponible"))unidadCombo.addItem(p.getUnidades()[i]);
            }
            clienteCombo.removeAllItems();
            for (int i = 0; i < sistema.getCantidadClientes(); i++) clienteCombo.addItem(sistema.getClientes()[i]);
            paqueteCombo.removeAllItems();
            paqueteCombo.addItem("Ninguno");
            for (int i = 0; i < sistema.getCantidadPaquetes(); i++) if(p!=null&&sistema.getPaquetes()[i].getProyectoCodigo().equalsIgnoreCase(p.getCodigo()))paqueteCombo.addItem(sistema.getPaquetes()[i].getCodigo() + " - " + sistema.getPaquetes()[i].getNombre());
        };
        ventaProyectoCombo.addActionListener(e -> recargarCombos.run());
        recargarCombos.run();
        btnRegistrarVenta.addActionListener(e -> {
            try {
                Proyecto p = (Proyecto) ventaProyectoCombo.getSelectedItem();
                UnidadInmobiliaria u = (UnidadInmobiliaria) unidadCombo.getSelectedItem();
                Cliente c = (Cliente) clienteCombo.getSelectedItem();
                if (p == null || u == null || c == null) return;

                int installments = Integer.parseInt(txtCuotas.getText().trim());
                if (installments < 1 || installments > 24) {
                    JOptionPane.showMessageDialog(this, "La cantidad de cuotas debe estar entre 1 y 24.");
                    return;
                }
                double depositoMonto = Double.parseDouble(txtSeparacion.getText().trim());
                double inicialMonto = Double.parseDouble(txtInicialPago.getText().trim());
                String comprobanteTipo = (String) comprobanteCombo.getSelectedItem();
                String ruc = txtRuc.getText().trim();
                if (comprobanteTipo.equals("Factura") && ruc.length() != 11) {
                    JOptionPane.showMessageDialog(this, "La factura requiere un RUC válido de 11 dígitos.");
                    return;
                }

                Adicional[] elegidosAdicionales = new Adicional[50];int elegidosCantidad=0;
                if(!txtAdicionalCodes.getText().trim().isEmpty())for(String codigo:Utilidades.separarCodigos(txtAdicionalCodes.getText())) {
                    Adicional a=sistema.buscarAdicional(codigo.trim());
                    if(a==null||elegidosCantidad>=elegidosAdicionales.length)throw new IllegalArgumentException("Adicional desconocido o demasiados elementos: "+codigo);
                    elegidosAdicionales[elegidosCantidad++]=a;
                }

                PaquetePromocional seleccionadoPaquete = null;
                String paqueteSeleccion = (String) paqueteCombo.getSelectedItem();
                if (paqueteSeleccion != null && !paqueteSeleccion.equals("Ninguno")) {
                    String paqueteCodigo = paqueteSeleccion.substring(0, paqueteSeleccion.indexOf(" - "));
                    for (int i = 0; i < sistema.getCantidadPaquetes(); i++) {
                        if (sistema.getPaquetes()[i].getCodigo().equals(paqueteCodigo)) seleccionadoPaquete = sistema.getPaquetes()[i];
                    }
                }

                AsesorInmobiliario asesor = (AsesorInmobiliario) sistema.getActualUsuario();
                String response = sistema.registrarVenta(p, u, c, asesor, txtCoproPropietarios.getText().trim(),
                        elegidosAdicionales, elegidosCantidad, seleccionadoPaquete, inicialMonto, installments, depositoMonto, comprobanteTipo, ruc, comprobanteTipo.equals("Factura")?razonSocial.getText().trim():c.getNombreCompleto());

                if (response.startsWith("OK:")) {
                    actualizarAll();
                    JOptionPane.showMessageDialog(this, "¡Unidad separada! Contrato: " + response.substring(3));
                } else {
                    JOptionPane.showMessageDialog(this, response, "Venta rechazada (RF05)", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        });
        btnActualizarVentana.addActionListener(e -> safe(() -> actualizarAll()));
        btnVolverMenu.addActionListener(e -> dispose());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(2);
        setTitle("Nueva venta / separación (RF05)");
        pnl = new javax.swing.JPanel();
        pnl.setLayout(new BorderLayout(10, 10));
        pnl.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        form = new javax.swing.JPanel();
        form.setLayout(new GridLayout(12, 2, 10, 8));
        form.setBorder(BorderFactory.createTitledBorder("Registrar separación y cronograma de pagos (RF05)"));
        ventaProyectoCombo = new javax.swing.JComboBox<>();
        unidadCombo = new javax.swing.JComboBox<>();
        clienteCombo = new javax.swing.JComboBox<>();
        txtCoproPropietarios = new javax.swing.JTextField();
        txtAdicionalCodes = new javax.swing.JTextField();
        paqueteCombo = new javax.swing.JComboBox<>();
        txtSeparacion = new javax.swing.JTextField();
        txtSeparacion.setText("5000");
        txtInicialPago = new javax.swing.JTextField();
        txtInicialPago.setText("450000");
        txtCuotas = new javax.swing.JTextField();
        txtCuotas.setText("6");
        comprobanteCombo = new javax.swing.JComboBox<>();
        comprobanteCombo.setModel(new DefaultComboBoxModel<>(new String[]{"Boleta", "Factura"}));
        txtRuc = new javax.swing.JTextField();
        razonSocial = new javax.swing.JTextField();
        lbl1 = new javax.swing.JLabel();
        lbl1.setText("Proyecto:");
        form.add(lbl1);
        form.add(ventaProyectoCombo);
        lbl2 = new javax.swing.JLabel();
        lbl2.setText("Unidad inmobiliaria:");
        form.add(lbl2);
        form.add(unidadCombo);
        lbl3 = new javax.swing.JLabel();
        lbl3.setText("Cliente:");
        form.add(lbl3);
        form.add(clienteCombo);
        lbl4 = new javax.swing.JLabel();
        lbl4.setText("Copropietarios (opcional):");
        form.add(lbl4);
        form.add(txtCoproPropietarios);
        lbl5 = new javax.swing.JLabel();
        lbl5.setText("Códigos de adicionales (ej. ADD-01,ADD-02):");
        form.add(lbl5);
        form.add(txtAdicionalCodes);
        lbl6 = new javax.swing.JLabel();
        lbl6.setText("Paquete promocional:");
        form.add(lbl6);
        form.add(paqueteCombo);
        lbl7 = new javax.swing.JLabel();
        lbl7.setText("Depósito de separación S/:");
        form.add(lbl7);
        form.add(txtSeparacion);
        lbl8 = new javax.swing.JLabel();
        lbl8.setText("Cuota inicial acordada S/:");
        form.add(lbl8);
        form.add(txtInicialPago);
        lbl9 = new javax.swing.JLabel();
        lbl9.setText("Cuotas directas (1 a 24):");
        form.add(lbl9);
        form.add(txtCuotas);
        lbl10 = new javax.swing.JLabel();
        lbl10.setText("Tipo de comprobante de separación:");
        form.add(lbl10);
        form.add(comprobanteCombo);
        lbl11 = new javax.swing.JLabel();
        lbl11.setText("RUC (obligatorio para factura):");
        form.add(lbl11);
        form.add(txtRuc);
        lbl12 = new javax.swing.JLabel();
        lbl12.setText("Razón social (factura):");
        form.add(lbl12);
        form.add(razonSocial);
        btnRegistrarVenta = new javax.swing.JButton();
        btnRegistrarVenta.setText("Validar y registrar separación");
        btnRegistrarVenta.setBackground(new Color(25, 55, 109));
        btnRegistrarVenta.setForeground(Color.WHITE);
        pnl.add(form, BorderLayout.CENTER);
        pnl.add(btnRegistrarVenta, BorderLayout.SOUTH);
        getContentPane().setLayout(new BorderLayout());
        barra = new javax.swing.JPanel();
        barra.setLayout(new FlowLayout(FlowLayout.RIGHT));
        btnActualizarVentana = new javax.swing.JButton();
        btnActualizarVentana.setText("Actualizar");
        btnVolverMenu = new javax.swing.JButton();
        btnVolverMenu.setText("Volver al menú principal");
        barra.add(btnActualizarVentana);
        barra.add(btnVolverMenu);
        getContentPane().add(barra, BorderLayout.NORTH);
        getContentPane().add(pnl, BorderLayout.CENTER);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnl;
    private javax.swing.JPanel form;
    private javax.swing.JComboBox<Proyecto> ventaProyectoCombo;
    private javax.swing.JComboBox<UnidadInmobiliaria> unidadCombo;
    private javax.swing.JComboBox<Cliente> clienteCombo;
    private javax.swing.JTextField txtCoproPropietarios;
    private javax.swing.JTextField txtAdicionalCodes;
    private javax.swing.JComboBox<String> paqueteCombo;
    private javax.swing.JTextField txtSeparacion;
    private javax.swing.JTextField txtInicialPago;
    private javax.swing.JTextField txtCuotas;
    private javax.swing.JComboBox<String> comprobanteCombo;
    private javax.swing.JTextField txtRuc;
    private javax.swing.JTextField razonSocial;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lbl2;
    private javax.swing.JLabel lbl3;
    private javax.swing.JLabel lbl4;
    private javax.swing.JLabel lbl5;
    private javax.swing.JLabel lbl6;
    private javax.swing.JLabel lbl7;
    private javax.swing.JLabel lbl8;
    private javax.swing.JLabel lbl9;
    private javax.swing.JLabel lbl10;
    private javax.swing.JLabel lbl11;
    private javax.swing.JLabel lbl12;
    private javax.swing.JButton btnRegistrarVenta;
    private javax.swing.JPanel barra;
    private javax.swing.JButton btnActualizarVentana;
    private javax.swing.JButton btnVolverMenu;
    // End of variables declaration//GEN-END:variables



    @Override
    protected void actualizarAll() {
        sistema.actualizarEstadosActuales();
        actualizarProyectoCombo(ventaProyectoCombo);
    }
}
