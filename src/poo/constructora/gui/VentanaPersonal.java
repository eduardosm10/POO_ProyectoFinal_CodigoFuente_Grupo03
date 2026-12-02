package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

public class VentanaPersonal extends VentanaModulo {
    private DefaultTableModel empleadoModelo;

    public VentanaPersonal() {
        super();
        initComponents();
        setSize(1120, 700);
    }

    public VentanaPersonal(SistemaInmobiliario sistema) {
        super(sistema, "Personal (RF01)", "Administrador");
        initComponents();
        configurarEventos();
        setSize(1120, 700);
        setLocationRelativeTo(null);
        actualizarAll();
    }

    private void configurarEventos() {
        Empleado[] editing=new Empleado[1];
        empleadoModelo = model(new String[]{"DNI", "Nombres", "Apellidos", "Usuario", "Rol", "CIP / Proyecto"}, 0);
        tbl.setModel(empleadoModelo);
        tbl.getSelectionModel().addListSelectionListener(e-> {
            int i=tbl.getSelectedRow();if(i<0)return;Empleado x=sistema.getEmpleados()[i];txtDni.setText(x.getDni());txtNombre.setText(x.getNombres());txtApellidosNombre.setText(x.getApellidos());txtUsuario.setText(x.getUsuario());txtClave.setText(x.getContrasena());rolCombo.setSelectedItem(x.getRol());txtCip.setText(x instanceof IngenieroResidente?((IngenieroResidente)x).getCip():"");txtIngenieroProyecto.setText(x instanceof IngenieroResidente?((IngenieroResidente)x).getAsignadoProyectoCodigo():"");
        });
        editarBoton.addActionListener(e->safe(()->{editing[0]=sistema.getEmpleados()[selected(tbl)];try{btnGuardar.doClick();}finally{editing[0]=null;}}));
        btnGuardar.addActionListener(e -> {
            String dni = txtDni.getText().trim();
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellidosNombre.getText().trim();
            String usuarioNombre = txtUsuario.getText().trim();
            String contrasenaValor = txtClave.getText().trim();
            String rol = (String) rolCombo.getSelectedItem();
            if (dni.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || usuarioNombre.isEmpty() || contrasenaValor.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos obligatorios.");
                return;
            }
            Empleado newEmpleado;
            if (rol.equals("Administrador")) newEmpleado = new Administrador(dni, nombre, apellido, usuarioNombre, contrasenaValor);
            else if (rol.equals("Asesor Inmobiliario")) newEmpleado = new AsesorInmobiliario(dni, nombre, apellido, usuarioNombre, contrasenaValor);
            else newEmpleado = new IngenieroResidente(dni, nombre, apellido, usuarioNombre, contrasenaValor, txtCip.getText().trim(), txtIngenieroProyecto.getText().trim());

            String response = sistema.guardarEmpleado(editing[0],newEmpleado);
            if (response.equals("OK")) {
                actualizarAll();
                txtDni.setText(""); txtNombre.setText(""); txtApellidosNombre.setText(""); txtUsuario.setText(""); txtClave.setText("");
                JOptionPane.showMessageDialog(this, "Empleado guardado correctamente.");
            } else {
                JOptionPane.showMessageDialog(this, response, "RF01 Validation", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnEliminar.addActionListener(e -> {
            int row = tbl.getSelectedRow();
            if (row >= 0) {
                String dni = (String) empleadoModelo.getValueAt(row, 0);
                delete(()->sistema.eliminarEmpleado(dni));
            }
        });
        btnActualizarVentana.addActionListener(e -> safe(() -> actualizarAll()));
        btnVolverMenu.addActionListener(e -> dispose());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(2);
        setTitle("Personal (RF01)");
        pnl = new javax.swing.JPanel();
        pnl.setLayout(new BorderLayout(10, 10));
        pnl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        form = new javax.swing.JPanel();
        form.setLayout(new GridLayout(0, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Registrar / modificar empleado"));
        txtDni = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtApellidosNombre = new javax.swing.JTextField();
        txtUsuario = new javax.swing.JTextField();
        txtClave = new javax.swing.JTextField();
        rolCombo = new javax.swing.JComboBox<>();
        rolCombo.setModel(new DefaultComboBoxModel<>(new String[]{"Administrador", "Asesor Inmobiliario", "Ingeniero Residente"}));
        txtCip = new javax.swing.JTextField();
        txtIngenieroProyecto = new javax.swing.JTextField();
        txtIngenieroProyecto.setText("PRJ-01");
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
        lbl4.setText("Usuario:");
        form.add(lbl4);
        form.add(txtUsuario);
        lbl5 = new javax.swing.JLabel();
        lbl5.setText("Contraseña:");
        form.add(lbl5);
        form.add(txtClave);
        lbl6 = new javax.swing.JLabel();
        lbl6.setText("Rol:");
        form.add(lbl6);
        form.add(rolCombo);
        lbl7 = new javax.swing.JLabel();
        lbl7.setText("CIP (solo ingeniero):");
        form.add(lbl7);
        form.add(txtCip);
        lbl8 = new javax.swing.JLabel();
        lbl8.setText("Código de proyecto (ingeniero):");
        form.add(lbl8);
        form.add(txtIngenieroProyecto);
        btns = new javax.swing.JPanel();
        btns.setLayout(new FlowLayout());
        btnGuardar = new javax.swing.JButton();
        btnGuardar.setText("Registrar empleado");
        btnEliminar = new javax.swing.JButton();
        btnEliminar.setText("Eliminar seleccionado");
        btns.add(btnGuardar);
        btns.add(btnEliminar);
        editarBoton = new javax.swing.JButton();
        editarBoton.setText("Modificar seleccionado");
        btns.add(editarBoton);
        top = new javax.swing.JPanel();
        top.setLayout(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(btns, BorderLayout.SOUTH);
        pnl.add(top, BorderLayout.NORTH);
        tbl = new javax.swing.JTable();
        tbl.setModel(new javax.swing.table.DefaultTableModel(new Object[0][0], new String[]{"DNI", "Nombres", "Apellidos", "Usuario", "Rol", "CIP / Proyecto"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        scroll9 = new javax.swing.JScrollPane();
        scroll9.setViewportView(tbl);
        pnl.add(scroll9, BorderLayout.CENTER);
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
    private javax.swing.JTextField txtUsuario;
    private javax.swing.JTextField txtClave;
    private javax.swing.JComboBox<String> rolCombo;
    private javax.swing.JTextField txtCip;
    private javax.swing.JTextField txtIngenieroProyecto;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lbl2;
    private javax.swing.JLabel lbl3;
    private javax.swing.JLabel lbl4;
    private javax.swing.JLabel lbl5;
    private javax.swing.JLabel lbl6;
    private javax.swing.JLabel lbl7;
    private javax.swing.JLabel lbl8;
    private javax.swing.JPanel btns;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton editarBoton;
    private javax.swing.JPanel top;
    private javax.swing.JTable tbl;
    private javax.swing.JScrollPane scroll9;
    private javax.swing.JPanel barra;
    private javax.swing.JButton btnActualizarVentana;
    private javax.swing.JButton btnVolverMenu;
    // End of variables declaration//GEN-END:variables



    @Override
    protected void actualizarAll() {
        sistema.actualizarEstadosActuales();
        if (empleadoModelo != null) {
            empleadoModelo.setRowCount(0);
            for (int i = 0; i < sistema.getCantidadEmpleados(); i++) {
                Empleado e = sistema.getEmpleados()[i];
                String extra = (e instanceof IngenieroResidente)
                        ? ((IngenieroResidente) e).getCip() + " / " + ((IngenieroResidente) e).getAsignadoProyectoCodigo() : "-";
                empleadoModelo.addRow(new Object[]{e.getDni(), e.getNombres(), e.getApellidos(), e.getUsuario(), e.getRol(), extra});
            }
        }
    }
}
