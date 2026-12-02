package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

public class VentanaClientes extends VentanaModulo {
    private DefaultTableModel clienteModelo;

    public VentanaClientes() {
        super();
        initComponents();
        setSize(1120, 700);
    }

    public VentanaClientes(SistemaInmobiliario sistema) {
        super(sistema, "Clientes (RF03)", "Asesor Inmobiliario");
        initComponents();
        configurarEventos();
        setSize(1120, 700);
        setLocationRelativeTo(null);
        actualizarAll();
    }

    private void configurarEventos() {
        Cliente[] editandoCliente=new Cliente[1];
        clienteModelo = model(new String[]{"DNI", "Nombre completo", "Estado civil", "Cónyuge", "Ingreso S/", "Modalidad de compra"}, 0);
        tbl.setModel(clienteModelo);
        tbl.getSelectionModel().addListSelectionListener(e-> {
            int i=tbl.getSelectedRow();if(i<0)return;Cliente x=sistema.getClientes()[i];txtDni.setText(x.getDni());txtNombre.setText(x.getNombres());txtApellidosNombre.setText(x.getApellidos());civilCombo.setSelectedItem(x.getEstadoCivil().startsWith("Casado")?"Casado":x.getEstadoCivil().startsWith("Soltero")?"Soltero":x.getEstadoCivil());txtConyuge.setText(x.getDatosConyuge());txtTelefono.setText(x.getTelefono());txtCorreo.setText(x.getCorreo());txtIngreso.setText(""+x.getIngresoFamiliar());compraModalidadCombo.setSelectedItem(x.getModalidadCompra());
        });
        editarCliente.addActionListener(e->safe(()->{editandoCliente[0]=sistema.getClientes()[selected(tbl)];try{btnGuardar.doClick();}finally{editandoCliente[0]=null;}}));
        btnGuardar.addActionListener(e -> {
            try {
                String dni = txtDni.getText().trim();
                String nombre = txtNombre.getText().trim();
                String apellido = txtApellidosNombre.getText().trim();
                String civilEstado = (String) civilCombo.getSelectedItem();
                String spouse = txtConyuge.getText().trim();
                String telefonoNumero = txtTelefono.getText().trim();
                String correoDireccion = txtCorreo.getText().trim();
                double ingenieroRegistrar = Double.parseDouble(txtIngreso.getText().trim());
                String modalidadCompra = (String) compraModalidadCombo.getSelectedItem();

                if (dni.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Complete DNI, nombres y apellidos.");
                    return;
                }
                Cliente c;
                if (modalidadCompra.equals("Contado")) c = new ClienteContado(dni, nombre, apellido, civilEstado, spouse, telefonoNumero, correoDireccion, ingenieroRegistrar);
                else if (modalidadCompra.equals("Crédito Hipotecario")) c = new ClienteCreditoHipotecario(dni, nombre, apellido, civilEstado, spouse, telefonoNumero, correoDireccion, ingenieroRegistrar);
                else c = new ClienteMivivienda(dni, nombre, apellido, civilEstado, spouse, telefonoNumero, correoDireccion, ingenieroRegistrar);

                String response = sistema.guardarCliente(editandoCliente[0],c);
                if (response.equals("OK")) {
                    actualizarAll();
                    JOptionPane.showMessageDialog(this, "Cliente guardado correctamente.");
                } else {
                    JOptionPane.showMessageDialog(this, response, "RF03 Validation", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        });
        btnEliminar.addActionListener(e -> {
            int r = tbl.getSelectedRow();
            if (r >= 0) {
                delete(()->sistema.eliminarCliente((String) clienteModelo.getValueAt(r,0)));
            }
        });
        btnActualizarVentana.addActionListener(e -> safe(() -> actualizarAll()));
        btnVolverMenu.addActionListener(e -> dispose());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(2);
        setTitle("Clientes (RF03)");
        pnl = new javax.swing.JPanel();
        pnl.setLayout(new BorderLayout(10, 10));
        pnl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        form = new javax.swing.JPanel();
        form.setLayout(new GridLayout(0, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Registro de clientes (condiciones polimórficas)"));
        txtDni = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtApellidosNombre = new javax.swing.JTextField();
        civilCombo = new javax.swing.JComboBox<>();
        civilCombo.setModel(new DefaultComboBoxModel<>(new String[]{"Soltero", "Casado", "Divorciado"}));
        txtConyuge = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        txtCorreo = new javax.swing.JTextField();
        txtIngreso = new javax.swing.JTextField();
        compraModalidadCombo = new javax.swing.JComboBox<>();
        compraModalidadCombo.setModel(new DefaultComboBoxModel<>(new String[]{"Contado", "Crédito Hipotecario", "Crédito Mivivienda"}));
        lbl1 = new javax.swing.JLabel();
        lbl1.setText("DNI:");
        form.add(lbl1);
        form.add(txtDni);
        lbl2 = new javax.swing.JLabel();
        lbl2.setText("Nombres:");
        form.add(lbl2);
        form.add(txtNombre);
        lbl3 = new javax.swing.JLabel();
        lbl3.setText("Apellidos:");
        form.add(lbl3);
        form.add(txtApellidosNombre);
        lbl4 = new javax.swing.JLabel();
        lbl4.setText("Estado civil:");
        form.add(lbl4);
        form.add(civilCombo);
        lbl5 = new javax.swing.JLabel();
        lbl5.setText("Datos del cónyuge:");
        form.add(lbl5);
        form.add(txtConyuge);
        lbl6 = new javax.swing.JLabel();
        lbl6.setText("Teléfono:");
        form.add(lbl6);
        form.add(txtTelefono);
        lbl7 = new javax.swing.JLabel();
        lbl7.setText("Correo electrónico:");
        form.add(lbl7);
        form.add(txtCorreo);
        lbl8 = new javax.swing.JLabel();
        lbl8.setText("Ingreso familiar S/:");
        form.add(lbl8);
        form.add(txtIngreso);
        lbl9 = new javax.swing.JLabel();
        lbl9.setText("Modalidad de compra:");
        form.add(lbl9);
        form.add(compraModalidadCombo);
        btnGuardar = new javax.swing.JButton();
        btnGuardar.setText("Registrar cliente");
        btnEliminar = new javax.swing.JButton();
        btnEliminar.setText("Eliminar cliente");
        form.add(btnGuardar);
        form.add(btnEliminar);
        editarCliente = new javax.swing.JButton();
        editarCliente.setText("Modificar seleccionado");
        form.add(editarCliente);
        pnl.add(form, BorderLayout.NORTH);
        tbl = new javax.swing.JTable();
        tbl.setModel(new javax.swing.table.DefaultTableModel(new Object[0][0], new String[]{"DNI", "Nombre completo", "Estado civil", "Cónyuge", "Ingreso S/", "Modalidad de compra"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        scroll10 = new javax.swing.JScrollPane();
        scroll10.setViewportView(tbl);
        pnl.add(scroll10, BorderLayout.CENTER);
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
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtApellidosNombre;
    private javax.swing.JComboBox<String> civilCombo;
    private javax.swing.JTextField txtConyuge;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtIngreso;
    private javax.swing.JComboBox<String> compraModalidadCombo;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lbl2;
    private javax.swing.JLabel lbl3;
    private javax.swing.JLabel lbl4;
    private javax.swing.JLabel lbl5;
    private javax.swing.JLabel lbl6;
    private javax.swing.JLabel lbl7;
    private javax.swing.JLabel lbl8;
    private javax.swing.JLabel lbl9;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton editarCliente;
    private javax.swing.JTable tbl;
    private javax.swing.JScrollPane scroll10;
    private javax.swing.JPanel barra;
    private javax.swing.JButton btnActualizarVentana;
    private javax.swing.JButton btnVolverMenu;
    // End of variables declaration//GEN-END:variables



    @Override
    protected void actualizarAll() {
        sistema.actualizarEstadosActuales();
        if (clienteModelo != null) {
            clienteModelo.setRowCount(0);
            for (int i = 0; i < sistema.getCantidadClientes(); i++) {
                Cliente c = sistema.getClientes()[i];
                clienteModelo.addRow(new Object[]{c.getDni(), c.getNombreCompleto(), c.getEstadoCivil(), c.getDatosConyuge(), c.getIngresoFamiliar(), c.getModalidadCompra()});
            }
        }
    }
}
