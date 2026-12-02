package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

public class VentanaMapa extends VentanaModulo {

    public VentanaMapa() {
        super();
        initComponents();
        setSize(1120, 700);
    }

    public VentanaMapa(SistemaInmobiliario sistema) {
        super(sistema, "Mapa por torre y piso (RF10)", "Todos");
        initComponents();
        configurarEventos();
        setSize(1120, 700);
        setLocationRelativeTo(null);
        actualizarAll();
    }

    private void configurarEventos() {
        btnVista.addActionListener(e -> {sistema.actualizarEstadosActuales();dibujarUnidadMapa();});
        mapaProyectoCombo.addActionListener(e -> dibujarUnidadMapa());
        btnActualizarVentana.addActionListener(e -> safe(() -> actualizarAll()));
        btnVolverMenu.addActionListener(e -> dispose());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(2);
        setTitle("Mapa por torre y piso (RF10)");
        pnl = new javax.swing.JPanel();
        pnl.setLayout(new BorderLayout(10, 10));
        pnl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        top = new javax.swing.JPanel();
        top.setLayout(new FlowLayout(FlowLayout.LEFT));
        mapaProyectoCombo = new javax.swing.JComboBox<>();
        btnVista = new javax.swing.JButton();
        btnVista.setText("Actualizar mapa");
        lbl1 = new javax.swing.JLabel();
        lbl1.setText("Seleccionar proyecto:");
        top.add(lbl1);
        top.add(mapaProyectoCombo);
        top.add(btnVista);
        lblEstado2 = new javax.swing.JLabel();
        lblEstado2.setText(" Disponible ");
        lblEstado2.setOpaque(true);
        lblEstado2.setBackground(new Color(46, 139, 87));
        lblEstado2.setForeground(Color.WHITE);
        lblEstado2.setFont(new Font("SansSerif", Font.BOLD, 12));
        top.add(lblEstado2);
        lblEstado3 = new javax.swing.JLabel();
        lblEstado3.setText(" Separada ");
        lblEstado3.setOpaque(true);
        lblEstado3.setBackground(new Color(230, 160, 0));
        lblEstado3.setForeground(Color.WHITE);
        lblEstado3.setFont(new Font("SansSerif", Font.BOLD, 12));
        top.add(lblEstado3);
        lblEstado4 = new javax.swing.JLabel();
        lblEstado4.setText(" Vendida ");
        lblEstado4.setOpaque(true);
        lblEstado4.setBackground(new Color(200, 50, 50));
        lblEstado4.setForeground(Color.WHITE);
        lblEstado4.setFont(new Font("SansSerif", Font.BOLD, 12));
        top.add(lblEstado4);
        lblEstado5 = new javax.swing.JLabel();
        lblEstado5.setText(" Entregada ");
        lblEstado5.setOpaque(true);
        lblEstado5.setBackground(new Color(50, 100, 180));
        lblEstado5.setForeground(Color.WHITE);
        lblEstado5.setFont(new Font("SansSerif", Font.BOLD, 12));
        top.add(lblEstado5);
        pnl.add(top, BorderLayout.NORTH);
        unidadMapaPanel = new javax.swing.JPanel();
        unidadMapaPanel.setLayout(new GridLayout(0, 1, 10, 10));
        scroll6 = new javax.swing.JScrollPane();
        scroll6.setViewportView(unidadMapaPanel);
        pnl.add(scroll6, BorderLayout.CENTER);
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
    private javax.swing.JPanel top;
    private javax.swing.JComboBox<Proyecto> mapaProyectoCombo;
    private javax.swing.JButton btnVista;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lblEstado2;
    private javax.swing.JLabel lblEstado3;
    private javax.swing.JLabel lblEstado4;
    private javax.swing.JLabel lblEstado5;
    private javax.swing.JPanel unidadMapaPanel;
    private javax.swing.JScrollPane scroll6;
    private javax.swing.JPanel barra;
    private javax.swing.JButton btnActualizarVentana;
    private javax.swing.JButton btnVolverMenu;
    // End of variables declaration//GEN-END:variables


    private JLabel crearColorLabel(String texto, Color bg) {
        JLabel l = new JLabel(" " + texto + " ");
        l.setOpaque(true);
        l.setBackground(bg);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("SansSerif", Font.BOLD, 12));
        return l;
    }

    private void dibujarUnidadMapa() {
        if (unidadMapaPanel == null || mapaProyectoCombo == null) return;
        unidadMapaPanel.removeAll();
        Proyecto p = (Proyecto) mapaProyectoCombo.getSelectedItem();
        if (p != null) {
            for(int t=0;t<p.getCantidadTorres();t++)for(int piso=p.getPisosPorTorre();piso>=1;piso--){
              JPanel group=new JPanel(new FlowLayout(FlowLayout.LEFT)); group.setBorder(BorderFactory.createTitledBorder("Torre "+(char)('A'+t)+" / Piso "+piso));
              for (int i = 0; i < p.getCantidadUnidades(); i++) {
                UnidadInmobiliaria u = p.getUnidades()[i]; if(p.getTorreIndice(u.getTorre())!=t||u.getPiso()!=piso)continue;
                JButton btn = new JButton("<html><center><b>" + u.getCodigo() + "</b> (Torre " + u.getTorre() + " - Piso " + u.getPiso() + ")<br>" +
                        u.getTipo() + " | " + u.getDormitorios() + " Dormitorios<br>" +
                        "S/ " + (Utilidades.decimales(u.calcularPrecioFinal())) + "<br><b>[" + u.getEstado().toUpperCase() + "]</b></center></html>");
                btn.setForeground(Color.WHITE);
                switch (u.getEstado()) {
                    case "Disponible": btn.setBackground(new Color(46, 139, 87)); break;
                    case "Separada": btn.setBackground(new Color(230, 160, 0)); break;
                    case "Vendida": btn.setBackground(new Color(200, 50, 50)); break;
                    case "Entregada": btn.setBackground(new Color(50, 100, 180)); break;
                }
                btn.addActionListener(ev -> JOptionPane.showMessageDialog(this,
                        "Unidad: " + u.getCodigo() + "\nTower: " + u.getTorre() + " | Piso: " + u.getPiso() +
                        "\nType: " + u.getTipo() + " | Vista: " + u.getVista() +
                        "\nÁrea techada: " + u.getAreaTechada() + " m2 | Área libre: " + u.getAreaLibre() + " m2" +
                        "\nPrecio final: S/ " + (Utilidades.decimales(u.calcularPrecioFinal())) +
                        "\nStatus: " + u.getEstado()));
                group.add(btn);
              }
              if(group.getComponentCount()>0)unidadMapaPanel.add(group);
            }
        }
        unidadMapaPanel.revalidate();
        unidadMapaPanel.repaint();
    }


    @Override
    protected void actualizarAll() {
        sistema.actualizarEstadosActuales();
        actualizarProyectoCombo(mapaProyectoCombo);
        dibujarUnidadMapa();
    }
}
