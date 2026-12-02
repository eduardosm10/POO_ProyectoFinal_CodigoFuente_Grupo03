package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

public class VentanaObra extends VentanaModulo {

    public VentanaObra() {
        super();
        initComponents();
        setSize(1120, 700);
    }

    public VentanaObra(SistemaInmobiliario sistema) {
        super(sistema, "Avance de obra y entrega (RF06)", "Ingeniero Residente");
        initComponents();
        configurarEventos();
        setSize(1120, 700);
        setLocationRelativeTo(null);
        actualizarAll();
    }

    private void configurarEventos() {
        obraProyectoCombo.addActionListener(e-> {
            torreCombo.removeAllItems();Proyecto p=(Proyecto)obraProyectoCombo.getSelectedItem();if(p!=null)for(int i=0;i<p.getCantidadTorres();i++)torreCombo.addItem("Torre "+(char)('A'+i));
        });
        btnGuardarAvance.addActionListener(e -> {
            Proyecto p = (Proyecto) obraProyectoCombo.getSelectedItem();
            if (p == null) return;
            try {
                int torreIndice = torreCombo.getSelectedIndex();
                double estructuras = Double.parseDouble(txtEstructuras.getText().trim());
                double albanileria = Double.parseDouble(txtAlbanileria.getText().trim());
                double instalaciones = Double.parseDouble(txtInstalaciones.getText().trim());
                double acabados = Double.parseDouble(txtAcabados.getText().trim());
                sistema.registrarAvance(p,torreIndice,estructuras,albanileria,instalaciones,acabados);
                double ponderadoAvance = p.calcularAvancePonderadoTorre(torreIndice);
                lblAvance.setText(("Avance ponderado actual: " + Utilidades.decimales(ponderadoAvance) + "%"));
                JOptionPane.showMessageDialog(this, ("Avance registrado. Avance ponderado de la torre: " + Utilidades.decimales(ponderadoAvance) + "%"));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        });
        btnDeliver.addActionListener(e->safe(()-> {
            Venta v=buscarVentaPorContrato(txtEntregaContrato.getText().trim());if(v==null)throw new IllegalArgumentException("Contrato no encontrado");sistema.entregar(v);actualizarAll();JOptionPane.showMessageDialog(this,"Unidad entregada");
        }));
        btnGuardarObservacion.addActionListener(e->safe(()-> {
            Venta v=buscarVentaPorContrato(txtEntregaContrato.getText().trim());sistema.registrarGarantiaObservacion(v,txtGarantiaObservacion.getText().trim());JOptionPane.showMessageDialog(this,"Observación de garantía registrada");
        }));
        cerrarObservacion.addActionListener(e->safe(()-> {
            Venta v=buscarVentaPorContrato(txtEntregaContrato.getText().trim());String n=JOptionPane.showInputDialog(this,"Número de observación");if(n!=null) {
                sistema.cerrarGarantiaObservacion(v,Integer.parseInt(n));JOptionPane.showMessageDialog(this,"Observación cerrada");
            }
        }));
        vistaObservacion.addActionListener(e->safe(()-> {
            Venta v=buscarVentaPorContrato(txtEntregaContrato.getText().trim());if(v==null||!sistema.esAsignadoProyecto(v.getProyecto()))throw new IllegalArgumentException("Contrato no asignado");mostrarTextoWindow("Garantía",v.garantiaDatos());
        }));
        btnActualizarVentana.addActionListener(e -> safe(() -> actualizarAll()));
        btnVolverMenu.addActionListener(e -> dispose());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(2);
        setTitle("Avance de obra y entrega (RF06)");
        pnl = new javax.swing.JPanel();
        pnl.setLayout(new BorderLayout(10, 10));
        pnl.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        form = new javax.swing.JPanel();
        form.setLayout(new GridLayout(7, 2, 10, 8));
        form.setBorder(BorderFactory.createTitledBorder("Avance ponderado de obra por torre (RF06)"));
        obraProyectoCombo = new javax.swing.JComboBox<>();
        torreCombo = new javax.swing.JComboBox<>();
        txtEstructuras = new javax.swing.JTextField();
        txtEstructuras.setText("0");
        txtAlbanileria = new javax.swing.JTextField();
        txtAlbanileria.setText("0");
        txtInstalaciones = new javax.swing.JTextField();
        txtInstalaciones.setText("0");
        txtAcabados = new javax.swing.JTextField();
        txtAcabados.setText("0");
        lblAvance = new javax.swing.JLabel();
        lblAvance.setText("Avance ponderado actual: 0.00%");
        lblAvance.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl1 = new javax.swing.JLabel();
        lbl1.setText("Proyecto:");
        form.add(lbl1);
        form.add(obraProyectoCombo);
        lbl2 = new javax.swing.JLabel();
        lbl2.setText("Torre:");
        form.add(lbl2);
        form.add(torreCombo);
        lbl3 = new javax.swing.JLabel();
        lbl3.setText("Estructuras (30%) %:");
        form.add(lbl3);
        form.add(txtEstructuras);
        lbl4 = new javax.swing.JLabel();
        lbl4.setText("Albañilería (25%) %:");
        form.add(lbl4);
        form.add(txtAlbanileria);
        lbl5 = new javax.swing.JLabel();
        lbl5.setText("Instalaciones (25%) %:");
        form.add(lbl5);
        form.add(txtInstalaciones);
        lbl6 = new javax.swing.JLabel();
        lbl6.setText("Acabados (20%) %:");
        form.add(lbl6);
        form.add(txtAcabados);
        form.add(lblAvance);
        btnGuardarAvance = new javax.swing.JButton();
        btnGuardarAvance.setText("Guardar avance de torre");
        form.add(btnGuardarAvance);
        pnl.add(form, BorderLayout.NORTH);
        entregaPanel = new javax.swing.JPanel();
        entregaPanel.setLayout(new GridLayout(0, 2, 10, 8));
        entregaPanel.setBorder(BorderFactory.createTitledBorder("Entrega y garantía (100% de avance y saldo cero)"));
        txtEntregaContrato = new javax.swing.JTextField();
        txtEntregaContrato.setText("CTR-1001");
        txtGarantiaObservacion = new javax.swing.JTextField();
        txtGarantiaObservacion.setText("Ingrese los detalles de la observación de garantía.");
        btnDeliver = new javax.swing.JButton();
        btnDeliver.setText("Entregar unidad");
        btnGuardarObservacion = new javax.swing.JButton();
        btnGuardarObservacion.setText("Registrar / cerrar observaciones de garantía");
        lbl7 = new javax.swing.JLabel();
        lbl7.setText("Número de contrato:");
        entregaPanel.add(lbl7);
        entregaPanel.add(txtEntregaContrato);
        lbl8 = new javax.swing.JLabel();
        lbl8.setText("Detalles de observación de garantía:");
        entregaPanel.add(lbl8);
        entregaPanel.add(txtGarantiaObservacion);
        entregaPanel.add(btnDeliver);
        entregaPanel.add(btnGuardarObservacion);
        pnl.add(entregaPanel, BorderLayout.CENTER);
        btnGuardarObservacion.setText("Registrar observación de garantía");
        cerrarObservacion = new javax.swing.JButton();
        cerrarObservacion.setText("Cerrar observación de garantía");
        vistaObservacion = new javax.swing.JButton();
        vistaObservacion.setText("Ver observaciones de garantía");
        entregaPanel.add(cerrarObservacion);
        entregaPanel.add(vistaObservacion);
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
    private javax.swing.JComboBox<Proyecto> obraProyectoCombo;
    private javax.swing.JComboBox<String> torreCombo;
    private javax.swing.JTextField txtEstructuras;
    private javax.swing.JTextField txtAlbanileria;
    private javax.swing.JTextField txtInstalaciones;
    private javax.swing.JTextField txtAcabados;
    private javax.swing.JLabel lblAvance;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lbl2;
    private javax.swing.JLabel lbl3;
    private javax.swing.JLabel lbl4;
    private javax.swing.JLabel lbl5;
    private javax.swing.JLabel lbl6;
    private javax.swing.JButton btnGuardarAvance;
    private javax.swing.JPanel entregaPanel;
    private javax.swing.JTextField txtEntregaContrato;
    private javax.swing.JTextField txtGarantiaObservacion;
    private javax.swing.JButton btnDeliver;
    private javax.swing.JButton btnGuardarObservacion;
    private javax.swing.JLabel lbl7;
    private javax.swing.JLabel lbl8;
    private javax.swing.JButton cerrarObservacion;
    private javax.swing.JButton vistaObservacion;
    private javax.swing.JPanel barra;
    private javax.swing.JButton btnActualizarVentana;
    private javax.swing.JButton btnVolverMenu;
    // End of variables declaration//GEN-END:variables


    private Venta buscarVentaPorContrato(String ctr) {
        for (int i = 0; i < sistema.getCantidadVentas(); i++) {
            if (sistema.getVentas()[i].getNumeroContrato().equalsIgnoreCase(ctr)) return sistema.getVentas()[i];
        }
        return null;
    }


    @Override
    protected void actualizarAll() {
        sistema.actualizarEstadosActuales();
        actualizarProyectoCombo(obraProyectoCombo);
    }
}
