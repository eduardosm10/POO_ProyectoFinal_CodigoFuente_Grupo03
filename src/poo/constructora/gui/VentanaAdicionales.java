package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

public class VentanaAdicionales extends VentanaModulo {
    private DefaultTableModel adicionalModelo, paqueteModelo;

    public VentanaAdicionales() {
        super();
        initComponents();
        setSize(1120, 700);
    }

    public VentanaAdicionales(SistemaInmobiliario sistema) {
        super(sistema, "Adicionales y paquetes (RF04)", "Administrador");
        initComponents();
        configurarEventos();
        setSize(1120, 700);
        setLocationRelativeTo(null);
        actualizarAll();
    }

    private void configurarEventos() {
        adicionalModelo = model(new String[]{"Código", "Proyecto", "Nombre", "Precio S/", "Stock"}, 0);
        agregarTabla.setModel(adicionalModelo);
        Adicional[] editandoAgregar=new Adicional[1];
        agregarTabla.getSelectionModel().addListSelectionListener(e-> {
            int i=agregarTabla.getSelectedRow();if(i<0)return;Adicional a=sistema.getAdicionales()[i];txtCodigo.setText(a.getCodigo());txtProyecto.setText(a.getProyectoCodigo());txtNombre.setText(a.getNombre());txtPrecio.setText(""+a.getPrecio());txtStock.setText(""+a.getStockDisponible());
        });
        editarAgregar.addActionListener(e->safe(()->{editandoAgregar[0]=sistema.getAdicionales()[selected(agregarTabla)];try{btnAgregar.doClick();}finally{editandoAgregar[0]=null;}}));
        eliminarAgregar.addActionListener(e->safe(()->{String codigo=sistema.getAdicionales()[selected(agregarTabla)].getCodigo();delete(()->sistema.eliminarAdicional(codigo));}));
        btnAgregar.addActionListener(e -> {
            try {
                Adicional a = new Adicional(txtCodigo.getText().trim(), txtProyecto.getText().trim(), txtNombre.getText().trim(),
                        Double.parseDouble(txtPrecio.getText().trim()), Integer.parseInt(txtStock.getText().trim()));
                String r = sistema.guardarAdicional(editandoAgregar[0],a);
                if (r.equals("OK")) actualizarAll();
                else JOptionPane.showMessageDialog(this, r);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        });
        paqueteModelo = model(new String[]{"Código", "Proyecto", "Nombre", "Incluye", "Precio promocional S/"}, 0);
        paqueteTabla.setModel(paqueteModelo);
        PaquetePromocional[] editandoPaquete=new PaquetePromocional[1];
        paqueteTabla.getSelectionModel().addListSelectionListener(e-> {
            int i=paqueteTabla.getSelectedRow();if(i<0)return;PaquetePromocional x=sistema.getPaquetes()[i];txtPaqueteCodigo.setText(x.getCodigo());txtPaqueteProyecto.setText(x.getProyectoCodigo());txtPaqueteNombre.setText(x.getNombre());txtPaquetePrecio.setText(""+x.getPromocionalPrecio());String codes="";for(int j=0;j<x.getCantidadAdicionales();j++)codes+=(j==0?"":",")+x.getAdicionalesIncluidos()[j].getCodigo();txtComponenteCodes.setText(codes);
        });
        editarPaquete.addActionListener(e->safe(()->{editandoPaquete[0]=sistema.getPaquetes()[selected(paqueteTabla)];try{btnAgregarP.doClick();}finally{editandoPaquete[0]=null;}}));
        eliminarPaquete.addActionListener(e->safe(()->{String codigo=sistema.getPaquetes()[selected(paqueteTabla)].getCodigo();delete(()->sistema.eliminarPaquete(codigo));}));
        btnAgregarP.addActionListener(e -> {
            try {
                PaquetePromocional offer = new PaquetePromocional(txtPaqueteCodigo.getText().trim(), txtPaqueteProyecto.getText().trim(),
                        txtPaqueteNombre.getText().trim(), Double.parseDouble(txtPaquetePrecio.getText().trim()));
                for(String codigo:Utilidades.separarCodigos(txtComponenteCodes.getText())) {
                    Adicional a=sistema.buscarAdicional(codigo.trim());
                    if(a==null)throw new IllegalArgumentException("Adicional desconocido: "+codigo);
                    offer.addComponent(a);
                }
                String r = sistema.guardarPaquete(editandoPaquete[0],offer);
                if (r.equals("OK")) actualizarAll();
                else JOptionPane.showMessageDialog(this, r);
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
        setTitle("Adicionales y paquetes (RF04)");
        pnl = new javax.swing.JPanel();
        pnl.setLayout(new GridLayout(1, 2, 10, 10));
        pnl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        adicionalPanel = new javax.swing.JPanel();
        adicionalPanel.setLayout(new BorderLayout(5, 5));
        adicionalPanel.setBorder(BorderFactory.createTitledBorder("Adicionales por proyecto"));
        adicionalFormulario = new javax.swing.JPanel();
        adicionalFormulario.setLayout(new GridLayout(0, 4, 5, 5));
        txtCodigo = new javax.swing.JTextField();
        txtProyecto = new javax.swing.JTextField();
        txtProyecto.setText("PRJ-01");
        txtNombre = new javax.swing.JTextField();
        txtPrecio = new javax.swing.JTextField();
        txtStock = new javax.swing.JTextField();
        txtStock.setText("5");
        btnAgregar = new javax.swing.JButton();
        btnAgregar.setText("Registrar adicional");
        lbl1 = new javax.swing.JLabel();
        lbl1.setText("Código:");
        adicionalFormulario.add(lbl1);
        adicionalFormulario.add(txtCodigo);
        lbl2 = new javax.swing.JLabel();
        lbl2.setText("Código de proyecto:");
        adicionalFormulario.add(lbl2);
        adicionalFormulario.add(txtProyecto);
        lbl3 = new javax.swing.JLabel();
        lbl3.setText("Nombre:");
        adicionalFormulario.add(lbl3);
        adicionalFormulario.add(txtNombre);
        lbl4 = new javax.swing.JLabel();
        lbl4.setText("Precio S/:");
        adicionalFormulario.add(lbl4);
        adicionalFormulario.add(txtPrecio);
        lbl5 = new javax.swing.JLabel();
        lbl5.setText("Stock:");
        adicionalFormulario.add(lbl5);
        adicionalFormulario.add(txtStock);
        lbl6 = new javax.swing.JLabel();
        lbl6.setText("");
        adicionalFormulario.add(lbl6);
        adicionalFormulario.add(btnAgregar);
        adicionalPanel.add(adicionalFormulario, BorderLayout.NORTH);
        agregarTabla = new javax.swing.JTable();
        agregarTabla.setModel(new javax.swing.table.DefaultTableModel(new Object[0][0], new String[]{"Código", "Proyecto", "Nombre", "Precio S/", "Stock"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        scroll7 = new javax.swing.JScrollPane();
        scroll7.setViewportView(agregarTabla);
        adicionalPanel.add(scroll7, BorderLayout.CENTER);
        agregarBotones = new javax.swing.JPanel();
        agregarBotones.setLayout(new FlowLayout());
        editarAgregar = new javax.swing.JButton();
        editarAgregar.setText("Modificar seleccionado");
        eliminarAgregar = new javax.swing.JButton();
        eliminarAgregar.setText("Eliminar seleccionado");
        agregarBotones.add(editarAgregar);
        agregarBotones.add(eliminarAgregar);
        adicionalPanel.add(agregarBotones, BorderLayout.SOUTH);
        paquetePanel = new javax.swing.JPanel();
        paquetePanel.setLayout(new BorderLayout(5, 5));
        paquetePanel.setBorder(BorderFactory.createTitledBorder("Paquetes promocionales (precio fijo)"));
        paqueteFormulario = new javax.swing.JPanel();
        paqueteFormulario.setLayout(new GridLayout(0, 4, 5, 5));
        txtPaqueteCodigo = new javax.swing.JTextField();
        txtPaqueteProyecto = new javax.swing.JTextField();
        txtPaqueteProyecto.setText("PRJ-01");
        txtPaqueteNombre = new javax.swing.JTextField();
        txtPaquetePrecio = new javax.swing.JTextField();
        txtComponenteCodes = new javax.swing.JTextField();
        txtComponenteCodes.setText("ADD-01,ADD-02");
        btnAgregarP = new javax.swing.JButton();
        btnAgregarP.setText("Crear paquete");
        lbl8 = new javax.swing.JLabel();
        lbl8.setText("Código de paquete:");
        paqueteFormulario.add(lbl8);
        paqueteFormulario.add(txtPaqueteCodigo);
        lbl9 = new javax.swing.JLabel();
        lbl9.setText("Código de proyecto:");
        paqueteFormulario.add(lbl9);
        paqueteFormulario.add(txtPaqueteProyecto);
        lbl10 = new javax.swing.JLabel();
        lbl10.setText("Nombre del paquete:");
        paqueteFormulario.add(lbl10);
        paqueteFormulario.add(txtPaqueteNombre);
        lbl11 = new javax.swing.JLabel();
        lbl11.setText("Precio promocional:");
        paqueteFormulario.add(lbl11);
        paqueteFormulario.add(txtPaquetePrecio);
        lbl12 = new javax.swing.JLabel();
        lbl12.setText("Códigos de adicionales:");
        paqueteFormulario.add(lbl12);
        paqueteFormulario.add(txtComponenteCodes);
        lbl13 = new javax.swing.JLabel();
        lbl13.setText("");
        paqueteFormulario.add(lbl13);
        paqueteFormulario.add(btnAgregarP);
        paquetePanel.add(paqueteFormulario, BorderLayout.NORTH);
        paqueteTabla = new javax.swing.JTable();
        paqueteTabla.setModel(new javax.swing.table.DefaultTableModel(new Object[0][0], new String[]{"Código", "Proyecto", "Nombre", "Incluye", "Precio promocional S/"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        scroll14 = new javax.swing.JScrollPane();
        scroll14.setViewportView(paqueteTabla);
        paquetePanel.add(scroll14, BorderLayout.CENTER);
        paqueteBotones = new javax.swing.JPanel();
        paqueteBotones.setLayout(new FlowLayout());
        editarPaquete = new javax.swing.JButton();
        editarPaquete.setText("Modificar seleccionado");
        eliminarPaquete = new javax.swing.JButton();
        eliminarPaquete.setText("Eliminar seleccionado");
        paqueteBotones.add(editarPaquete);
        paqueteBotones.add(eliminarPaquete);
        paquetePanel.add(paqueteBotones, BorderLayout.SOUTH);
        pnl.add(adicionalPanel);
        pnl.add(paquetePanel);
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
    private javax.swing.JPanel adicionalPanel;
    private javax.swing.JPanel adicionalFormulario;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtProyecto;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtStock;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lbl2;
    private javax.swing.JLabel lbl3;
    private javax.swing.JLabel lbl4;
    private javax.swing.JLabel lbl5;
    private javax.swing.JLabel lbl6;
    private javax.swing.JTable agregarTabla;
    private javax.swing.JScrollPane scroll7;
    private javax.swing.JPanel agregarBotones;
    private javax.swing.JButton editarAgregar;
    private javax.swing.JButton eliminarAgregar;
    private javax.swing.JPanel paquetePanel;
    private javax.swing.JPanel paqueteFormulario;
    private javax.swing.JTextField txtPaqueteCodigo;
    private javax.swing.JTextField txtPaqueteProyecto;
    private javax.swing.JTextField txtPaqueteNombre;
    private javax.swing.JTextField txtPaquetePrecio;
    private javax.swing.JTextField txtComponenteCodes;
    private javax.swing.JButton btnAgregarP;
    private javax.swing.JLabel lbl8;
    private javax.swing.JLabel lbl9;
    private javax.swing.JLabel lbl10;
    private javax.swing.JLabel lbl11;
    private javax.swing.JLabel lbl12;
    private javax.swing.JLabel lbl13;
    private javax.swing.JTable paqueteTabla;
    private javax.swing.JScrollPane scroll14;
    private javax.swing.JPanel paqueteBotones;
    private javax.swing.JButton editarPaquete;
    private javax.swing.JButton eliminarPaquete;
    private javax.swing.JPanel barra;
    private javax.swing.JButton btnActualizarVentana;
    private javax.swing.JButton btnVolverMenu;
    // End of variables declaration//GEN-END:variables



    @Override
    protected void actualizarAll() {
        sistema.actualizarEstadosActuales();
        if (adicionalModelo != null) {
            adicionalModelo.setRowCount(0);
            for (int i = 0; i < sistema.getCantidadAdicionales(); i++) {
                Adicional a = sistema.getAdicionales()[i];
                adicionalModelo.addRow(new Object[]{a.getCodigo(), a.getProyectoCodigo(), a.getNombre(), a.getPrecio(), a.getStockDisponible()});
            }
        }
        if (paqueteModelo != null) {
            paqueteModelo.setRowCount(0);
            for (int i = 0; i < sistema.getCantidadPaquetes(); i++) {
                PaquetePromocional offer = sistema.getPaquetes()[i];
                paqueteModelo.addRow(new Object[]{offer.getCodigo(), offer.getProyectoCodigo(), offer.getNombre(), offer.getComponenteLista(), offer.getPromocionalPrecio()});
            }
        }
    }
}
