package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

public class VentanaProyectos extends VentanaModulo {
    private DefaultTableModel proyectoModelo, unidadModelo;

    public VentanaProyectos() {
        super();
        initComponents();
        setSize(1120, 700);
    }

    public VentanaProyectos(SistemaInmobiliario sistema) {
        super(sistema, "Proyectos y unidades (RF02)", "Administrador");
        initComponents();
        configurarEventos();
        setSize(1120, 700);
        setLocationRelativeTo(null);
        actualizarAll();
    }

    private void configurarEventos() {
        proyectoModelo = model(new String[]{"Código", "Nombre", "Distrito", "Torres", "Pisos", "Fecha de entrega"}, 0);
        proyectoTabla.setModel(proyectoModelo);
        Proyecto[] editandoProyecto=new Proyecto[1];
        proyectoTabla.getSelectionModel().addListSelectionListener(e-> {
            int i=proyectoTabla.getSelectedRow();if(i<0)return;Proyecto x=sistema.getProyectos()[i];txtCodigo.setText(x.getCodigo());txtNombre.setText(x.getNombre());txtDireccion.setText(x.getDireccion());distritoCombo.setSelectedItem(x.getDistrito());txtTorres.setText(""+x.getCantidadTorres());txtPisos.setText(""+x.getPisosPorTorre());txtFecha.setText(x.getFechaEntrega());
        });
        editarProyecto.addActionListener(e->safe(()->{editandoProyecto[0]=sistema.getProyectos()[selected(proyectoTabla)];try{btnAgregarProyecto.doClick();}finally{editandoProyecto[0]=null;}}));
        eliminarProyecto.addActionListener(e->safe(()->{String codigo=sistema.getProyectos()[selected(proyectoTabla)].getCodigo();delete(()->sistema.eliminarProyecto(codigo));}));
        btnAgregarProyecto.addActionListener(e -> {
            try {
                Proyecto p = new Proyecto(txtCodigo.getText().trim(), txtNombre.getText().trim(), txtDireccion.getText().trim(),
                        (String) distritoCombo.getSelectedItem(), Integer.parseInt(txtTorres.getText().trim()),
                        Integer.parseInt(txtPisos.getText().trim()), txtFecha.getText().trim());
                String response = sistema.guardarProyecto(editandoProyecto[0],p);
                if (response.equals("OK")) {
                    actualizarAll();
                    JOptionPane.showMessageDialog(this, "Proyecto guardado correctamente.");
                } else {
                    JOptionPane.showMessageDialog(this, response);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        });
        unidadModelo = model(new String[]{"Código", "Torre", "Piso", "Tipo", "Vista", "Precio final (S/)", "Estado"}, 0);
        unidadTabla.setModel(unidadModelo);
        unidadProyectoCombo.addActionListener(e -> actualizarUnidadTabla());
        UnidadInmobiliaria[] editandoUnidad=new UnidadInmobiliaria[1];
        unidadTabla.getSelectionModel().addListSelectionListener(e-> {
            int i=unidadTabla.getSelectedRow();Proyecto p=(Proyecto)unidadProyectoCombo.getSelectedItem();if(i<0||p==null||i>=p.getCantidadUnidades())return;UnidadInmobiliaria x=p.getUnidades()[i];txtUnidadCodigo.setText(x.getCodigo());txtTorre.setText(x.getTorre());txtPiso.setText(""+x.getPiso());txtTechadaArea.setText(""+x.getAreaTechada());txtLibreArea.setText(""+x.getAreaLibre());txtDormitorios.setText(""+x.getDormitorios());vistaCombo.setSelectedItem(x.getVista());txtPrecioPorM2.setText(""+x.getPrecioBasePorM2());tipoCombo.setSelectedItem(x.getTipo());
        });
        editarUnidad.addActionListener(e->safe(()-> {
            Proyecto p=(Proyecto)unidadProyectoCombo.getSelectedItem();editandoUnidad[0]=p.getUnidades()[selected(unidadTabla)];try {
                btnAgregarUnidad.doClick();
            }finally {
                editandoUnidad[0]=null;
            }
        }));
        eliminarUnidad.addActionListener(e->safe(()-> {
            Proyecto p=(Proyecto)unidadProyectoCombo.getSelectedItem();String codigo=p.getUnidades()[selected(unidadTabla)].getCodigo();delete(()->sistema.eliminarUnidad(p,codigo));
        }));
        btnAgregarUnidad.addActionListener(e -> {
            Proyecto sel = (Proyecto) unidadProyectoCombo.getSelectedItem();
            if (sel == null) return;
            try {
                String c = txtUnidadCodigo.getText().trim();
                String t = txtTorre.getText().trim().toUpperCase();
                int pisoNumero = Integer.parseInt(txtPiso.getText().trim());
                double covered = Double.parseDouble(txtTechadaArea.getText().trim());
                double open = Double.parseDouble(txtLibreArea.getText().trim());
                int d = Integer.parseInt(txtDormitorios.getText().trim());
                String v = (String) vistaCombo.getSelectedItem();
                double unidadTasa = Double.parseDouble(txtPrecioPorM2.getText().trim());
                String tipo = (String) tipoCombo.getSelectedItem();

                UnidadInmobiliaria u;
                if (tipo.equals("Flat")) u = new Flat(c, t, pisoNumero, covered, open, d, v, unidadTasa);
                else if (tipo.equals("Duplex")) u = new Duplex(c, t, pisoNumero, covered, open, d, v, unidadTasa);
                else u = new Penthouse(c, t, pisoNumero, covered, open, d, v, unidadTasa);

                result(sistema.guardarUnidad(sel,editandoUnidad[0],u));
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
        setTitle("Proyectos y unidades (RF02)");
        pnl = new javax.swing.JPanel();
        pnl.setLayout(new GridLayout(1, 2, 10, 10));
        pnl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        proyectoPanel = new javax.swing.JPanel();
        proyectoPanel.setLayout(new BorderLayout(5, 5));
        proyectoPanel.setBorder(BorderFactory.createTitledBorder("Proyectos inmobiliarios"));
        proyectoFormulario = new javax.swing.JPanel();
        proyectoFormulario.setLayout(new GridLayout(0, 4, 5, 5));
        txtCodigo = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        distritoCombo = new javax.swing.JComboBox<>();
        distritoCombo.setModel(new DefaultComboBoxModel<>(new String[]{"Surco", "San Miguel", "Jesús María", "Miraflores", "Magdalena"}));
        txtTorres = new javax.swing.JTextField();
        txtTorres.setText("2");
        txtPisos = new javax.swing.JTextField();
        txtPisos.setText("6");
        txtFecha = new javax.swing.JTextField();
        txtFecha.setText("2027-12-30");
        lbl1 = new javax.swing.JLabel();
        lbl1.setText("Código:");
        proyectoFormulario.add(lbl1);
        proyectoFormulario.add(txtCodigo);
        lbl2 = new javax.swing.JLabel();
        lbl2.setText("Nombre:");
        proyectoFormulario.add(lbl2);
        proyectoFormulario.add(txtNombre);
        lbl3 = new javax.swing.JLabel();
        lbl3.setText("Dirección:");
        proyectoFormulario.add(lbl3);
        proyectoFormulario.add(txtDireccion);
        lbl4 = new javax.swing.JLabel();
        lbl4.setText("Distrito:");
        proyectoFormulario.add(lbl4);
        proyectoFormulario.add(distritoCombo);
        lbl5 = new javax.swing.JLabel();
        lbl5.setText("Torres:");
        proyectoFormulario.add(lbl5);
        proyectoFormulario.add(txtTorres);
        lbl6 = new javax.swing.JLabel();
        lbl6.setText("Pisos:");
        proyectoFormulario.add(lbl6);
        proyectoFormulario.add(txtPisos);
        lbl7 = new javax.swing.JLabel();
        lbl7.setText("Fecha de entrega:");
        proyectoFormulario.add(lbl7);
        proyectoFormulario.add(txtFecha);
        btnAgregarProyecto = new javax.swing.JButton();
        btnAgregarProyecto.setText("Registrar proyecto");
        lbl8 = new javax.swing.JLabel();
        lbl8.setText("");
        proyectoFormulario.add(lbl8);
        proyectoFormulario.add(btnAgregarProyecto);
        proyectoTabla = new javax.swing.JTable();
        proyectoTabla.setModel(new javax.swing.table.DefaultTableModel(new Object[0][0], new String[]{"Código", "Nombre", "Distrito", "Torres", "Pisos", "Fecha de entrega"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        proyectoPanel.add(proyectoFormulario, BorderLayout.NORTH);
        scroll9 = new javax.swing.JScrollPane();
        scroll9.setViewportView(proyectoTabla);
        proyectoPanel.add(scroll9, BorderLayout.CENTER);
        proyectoBotones = new javax.swing.JPanel();
        proyectoBotones.setLayout(new FlowLayout());
        editarProyecto = new javax.swing.JButton();
        editarProyecto.setText("Modificar seleccionado");
        eliminarProyecto = new javax.swing.JButton();
        eliminarProyecto.setText("Eliminar seleccionado");
        proyectoBotones.add(editarProyecto);
        proyectoBotones.add(eliminarProyecto);
        proyectoPanel.add(proyectoBotones, BorderLayout.SOUTH);
        unidadPanel = new javax.swing.JPanel();
        unidadPanel.setLayout(new BorderLayout(5, 5));
        unidadPanel.setBorder(BorderFactory.createTitledBorder("Unidades inmobiliarias (precio polimórfico)"));
        unidadFormulario = new javax.swing.JPanel();
        unidadFormulario.setLayout(new GridLayout(0, 4, 5, 5));
        unidadProyectoCombo = new javax.swing.JComboBox<>();
        txtUnidadCodigo = new javax.swing.JTextField();
        txtTorre = new javax.swing.JTextField();
        txtTorre.setText("A");
        txtPiso = new javax.swing.JTextField();
        txtPiso.setText("1");
        txtTechadaArea = new javax.swing.JTextField();
        txtTechadaArea.setText("80");
        txtLibreArea = new javax.swing.JTextField();
        txtLibreArea.setText("0");
        txtDormitorios = new javax.swing.JTextField();
        txtDormitorios.setText("3");
        vistaCombo = new javax.swing.JComboBox<>();
        vistaCombo.setModel(new DefaultComboBoxModel<>(new String[]{"Exterior", "Interior"}));
        txtPrecioPorM2 = new javax.swing.JTextField();
        txtPrecioPorM2.setText("6000");
        tipoCombo = new javax.swing.JComboBox<>();
        tipoCombo.setModel(new DefaultComboBoxModel<>(new String[]{"Flat", "Duplex", "Penthouse"}));
        lbl10 = new javax.swing.JLabel();
        lbl10.setText("Proyecto:");
        unidadFormulario.add(lbl10);
        unidadFormulario.add(unidadProyectoCombo);
        lbl11 = new javax.swing.JLabel();
        lbl11.setText("Código de unidad:");
        unidadFormulario.add(lbl11);
        unidadFormulario.add(txtUnidadCodigo);
        lbl12 = new javax.swing.JLabel();
        lbl12.setText("Torre (A,B..):");
        unidadFormulario.add(lbl12);
        unidadFormulario.add(txtTorre);
        lbl13 = new javax.swing.JLabel();
        lbl13.setText("Piso:");
        unidadFormulario.add(lbl13);
        unidadFormulario.add(txtPiso);
        lbl14 = new javax.swing.JLabel();
        lbl14.setText("Área techada m2:");
        unidadFormulario.add(lbl14);
        unidadFormulario.add(txtTechadaArea);
        lbl15 = new javax.swing.JLabel();
        lbl15.setText("Área libre m2:");
        unidadFormulario.add(lbl15);
        unidadFormulario.add(txtLibreArea);
        lbl16 = new javax.swing.JLabel();
        lbl16.setText("Dormitorios:");
        unidadFormulario.add(lbl16);
        unidadFormulario.add(txtDormitorios);
        lbl17 = new javax.swing.JLabel();
        lbl17.setText("Vista:");
        unidadFormulario.add(lbl17);
        unidadFormulario.add(vistaCombo);
        lbl18 = new javax.swing.JLabel();
        lbl18.setText("Precio base por m2:");
        unidadFormulario.add(lbl18);
        unidadFormulario.add(txtPrecioPorM2);
        lbl19 = new javax.swing.JLabel();
        lbl19.setText("Tipo de unidad:");
        unidadFormulario.add(lbl19);
        unidadFormulario.add(tipoCombo);
        btnAgregarUnidad = new javax.swing.JButton();
        btnAgregarUnidad.setText("Agregar unidad al proyecto");
        superiorUni = new javax.swing.JPanel();
        superiorUni.setLayout(new BorderLayout());
        superiorUni.add(unidadFormulario, BorderLayout.CENTER);
        superiorUni.add(btnAgregarUnidad, BorderLayout.SOUTH);
        unidadTabla = new javax.swing.JTable();
        unidadTabla.setModel(new javax.swing.table.DefaultTableModel(new Object[0][0], new String[]{"Código", "Torre", "Piso", "Tipo", "Vista", "Precio final (S/)", "Estado"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        unidadPanel.add(superiorUni, BorderLayout.NORTH);
        scroll20 = new javax.swing.JScrollPane();
        scroll20.setViewportView(unidadTabla);
        unidadPanel.add(scroll20, BorderLayout.CENTER);
        unidadBotones = new javax.swing.JPanel();
        unidadBotones.setLayout(new FlowLayout());
        editarUnidad = new javax.swing.JButton();
        editarUnidad.setText("Modificar seleccionado");
        eliminarUnidad = new javax.swing.JButton();
        eliminarUnidad.setText("Eliminar seleccionado");
        unidadBotones.add(editarUnidad);
        unidadBotones.add(eliminarUnidad);
        unidadPanel.add(unidadBotones, BorderLayout.SOUTH);
        pnl.add(proyectoPanel);
        pnl.add(unidadPanel);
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
    private javax.swing.JPanel proyectoPanel;
    private javax.swing.JPanel proyectoFormulario;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JComboBox<String> distritoCombo;
    private javax.swing.JTextField txtTorres;
    private javax.swing.JTextField txtPisos;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lbl2;
    private javax.swing.JLabel lbl3;
    private javax.swing.JLabel lbl4;
    private javax.swing.JLabel lbl5;
    private javax.swing.JLabel lbl6;
    private javax.swing.JLabel lbl7;
    private javax.swing.JButton btnAgregarProyecto;
    private javax.swing.JLabel lbl8;
    private javax.swing.JTable proyectoTabla;
    private javax.swing.JScrollPane scroll9;
    private javax.swing.JPanel proyectoBotones;
    private javax.swing.JButton editarProyecto;
    private javax.swing.JButton eliminarProyecto;
    private javax.swing.JPanel unidadPanel;
    private javax.swing.JPanel unidadFormulario;
    private javax.swing.JComboBox<Proyecto> unidadProyectoCombo;
    private javax.swing.JTextField txtUnidadCodigo;
    private javax.swing.JTextField txtTorre;
    private javax.swing.JTextField txtPiso;
    private javax.swing.JTextField txtTechadaArea;
    private javax.swing.JTextField txtLibreArea;
    private javax.swing.JTextField txtDormitorios;
    private javax.swing.JComboBox<String> vistaCombo;
    private javax.swing.JTextField txtPrecioPorM2;
    private javax.swing.JComboBox<String> tipoCombo;
    private javax.swing.JLabel lbl10;
    private javax.swing.JLabel lbl11;
    private javax.swing.JLabel lbl12;
    private javax.swing.JLabel lbl13;
    private javax.swing.JLabel lbl14;
    private javax.swing.JLabel lbl15;
    private javax.swing.JLabel lbl16;
    private javax.swing.JLabel lbl17;
    private javax.swing.JLabel lbl18;
    private javax.swing.JLabel lbl19;
    private javax.swing.JButton btnAgregarUnidad;
    private javax.swing.JPanel superiorUni;
    private javax.swing.JTable unidadTabla;
    private javax.swing.JScrollPane scroll20;
    private javax.swing.JPanel unidadBotones;
    private javax.swing.JButton editarUnidad;
    private javax.swing.JButton eliminarUnidad;
    private javax.swing.JPanel barra;
    private javax.swing.JButton btnActualizarVentana;
    private javax.swing.JButton btnVolverMenu;
    // End of variables declaration//GEN-END:variables



    private void actualizarUnidadTabla() {
        if (unidadModelo == null || unidadProyectoCombo == null) return;
        unidadModelo.setRowCount(0);
        Proyecto p = (Proyecto) unidadProyectoCombo.getSelectedItem();
        if (p != null) {
            for (int i = 0; i < p.getCantidadUnidades(); i++) {
                UnidadInmobiliaria u = p.getUnidades()[i];
                unidadModelo.addRow(new Object[]{
                    u.getCodigo(), u.getTorre(), u.getPiso(), u.getTipo(), u.getVista(),
                    (Utilidades.decimales(u.calcularPrecioFinal())), u.getEstado()
                });
            }
        }
    }

    @Override
    protected void actualizarAll() {
        sistema.actualizarEstadosActuales();
        if (proyectoModelo != null) {
            proyectoModelo.setRowCount(0);
            for (int i = 0; i < sistema.getCantidadProyectos(); i++) {
                Proyecto p = sistema.getProyectos()[i];
                proyectoModelo.addRow(new Object[]{p.getCodigo(), p.getNombre(), p.getDistrito(), p.getCantidadTorres(), p.getPisosPorTorre(), p.getFechaEntrega()});
            }
        }
        actualizarProyectoCombo(unidadProyectoCombo);
        actualizarUnidadTabla();
    }
}
