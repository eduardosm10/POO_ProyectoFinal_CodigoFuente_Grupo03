package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

public class VentanaPagos extends VentanaModulo {
    private DefaultTableModel ventaModelo, cuotaModelo;

    public VentanaPagos() {
        super();
        initComponents();
        setSize(1120, 700);
    }

    public VentanaPagos(SistemaInmobiliario sistema) {
        super(sistema, "Ventas, pagos y facturación (RF06-RF07)", "Asesor Inmobiliario");
        initComponents();
        configurarEventos();
        setSize(1120, 700);
        setLocationRelativeTo(null);
        actualizarAll();
    }

    private void configurarEventos() {
        ventaModelo = model(new String[]{"Contrato", "Proyecto", "Unidad", "Cliente", "Precio neto de venta", "Capital pagado (incluye banco)", "Balance", "Estado"}, 0);
        ventaTabla.setModel(ventaModelo);
        cuotaModelo = model(new String[]{"N.º de cuota", "Fecha de vencimiento", "Monto S/", "Estado", "Días de atraso", "Interés moratorio S/", "Monto adeudado"}, 0);
        cuotaTabla.setModel(cuotaModelo);
        ventaTabla.getSelectionModel().addListSelectionListener(e -> {
            int r = ventaTabla.getSelectedRow();
            if (r >= 0) cargarPagoCronograma(sistema.getVentas()[r]);
            else cuotaModelo.setRowCount(0);
        });
        btnFirmar.addActionListener(e->safe(()-> {
            Venta v=sistema.getVentas()[selected(ventaTabla)];String[] d=comprobanteDatos(v.getCliente());if(d==null)return;ComprobantePago c=sistema.firmarContrato(v,d[0],d[1],d[2]);actualizarAll();cargarPagoCronograma(v);if(c!=null)mostrarTextoWindow("Comprobante",c.generarDetalleComprobante());
        }));
        btnPagarCuota.addActionListener(e->safe(()-> {
            Venta v=sistema.getVentas()[selected(ventaTabla)];int i=cuotaTabla.getSelectedRow();if(i<0) {
                for(int j=0;j<v.getCantidadCuotas();j++)if(!v.getCronograma()[j].estaPagada()) {
                    i=j;break;
                }
            }if(i<0)throw new IllegalArgumentException("Todas las cuotas pagadas");String[] d=comprobanteDatos(v.getCliente());if(d==null)return;ComprobantePago c=sistema.pagarCuota(v,i+1,d[0],d[1],d[2]);actualizarAll();cargarPagoCronograma(v);mostrarTextoWindow("Comprobante",c.generarDetalleComprobante());
        }));
        btnActualizarMora.addActionListener(e->safe(()-> {
            Venta v=sistema.getVentas()[selected(ventaTabla)];sistema.actualizarEstadosActuales();actualizarAll();cargarPagoCronograma(v);JOptionPane.showMessageDialog(this,"Estado: "+v.getEstadoVenta());
        }));
        btnDesembolso.addActionListener(e->safe(()-> {
            Venta v=sistema.getVentas()[selected(ventaTabla)];String[] d=comprobanteDatos(v.getCliente());if(d==null)return;ComprobantePago c=sistema.registrarBancoDesembolso(v,d[0],d[1],d[2]);actualizarAll();cargarPagoCronograma(v);mostrarTextoWindow("Comprobante",c.generarDetalleComprobante());
        }));
        btnEstadoCuenta.addActionListener(e -> {
            int r = ventaTabla.getSelectedRow();
            if (r < 0) return;
            Venta v = sistema.getVentas()[r];
            sistema.actualizarEstadosActuales();
            String detalle = "";
            detalle += "ESTADO DE CUENTA - CONTRATO " + v.getNumeroContrato() + "\n";
            detalle += "Estado: " + v.getEstadoVenta() + "\n";
            detalle += "Cliente: " + v.getCliente().getNombreCompleto() + " | Modalidad de compra: " + v.getCliente().getModalidadCompra() + "\n";
            detalle += "Unidad   : " + v.getUnidad().getCodigo() + " (" + v.getUnidad().getTipo() + ")\n";
            detalle += "--------------------------------------------------\n";
            detalle += ("Precio de unidad          : S/ " + Utilidades.decimales(v.getPrecioUnidad()) + "\n");
            detalle += ("Adicionales: S/ " + Utilidades.decimales(v.getMontoAdicionales()) + " | Paquetes: S/ " + Utilidades.decimales(v.getMontoPaquete()) + "\n");
            detalle += ("Descuento / Bono       : -S/ " + Utilidades.decimales(v.getDescuentoOBono()) + "\n");
            detalle += ("PRECIO NETO DE VENTA     : S/ " + Utilidades.decimales(v.getPrecioTotalVenta()) + "\n");
            detalle += ("Interés moratorio   : S/ " + Utilidades.decimales(v.getInteresMoratorioTotal()) + "\n");
            detalle += ("IGV sobre construcción: S/ " + Utilidades.decimales(v.getPrecioTotalVenta()*0.09) + " | Precio bruto: S/ " + Utilidades.decimales(v.getPrecioTotalVenta()*1.09) + "\n");
            double brutoPagado=0;for(int j=0;j<v.getCantidadComprobantes();j++)brutoPagado+=v.getComprobantes()[j].getTotalMonto();
            detalle += ("Total recibido incluyendo IGV y banco: S/ " + Utilidades.decimales(brutoPagado) + "\n");
            detalle += ("Capital pagado por el cliente: S/ " + Utilidades.decimales(v.getCapitalPagado()-v.getDesembolsoBanco()) + "\n");
            detalle += ("Desembolso bancario       : S/ " + Utilidades.decimales(v.getDesembolsoBanco()) + "\n");
            detalle += ("Capital e intereses pendientes: S/ " + Utilidades.decimales(v.getSaldoPendiente()) + "\n");
            detalle += ("Saldo pendiente con IGV: S/ " + Utilidades.decimales(v.getEstadoVenta().equals("Desistida") ? 0 : v.getSaldoPendiente()+Math.max(0,v.getPrecioTotalVenta()-v.getCapitalPagado())*0.09) + "\n");
            detalle += "Cuotas vencidas        : " + v.contarCuotasVencidas() + "\n\n";
            detalle += "HISTORIAL DE ESTADOS:\n" + v.getHistorialEstados() + "\n";
            detalle += "COMPROBANTES EMITIDOS:\n";
            for (int i = 0; i < v.getCantidadComprobantes(); i++) {
                detalle += v.getComprobantes()[i].generarDetalleComprobante() + "\n";
            }
            mostrarTextoWindow("Estado de cuenta y comprobantes (RF07)", detalle);
        });
        btnActualizarVentana.addActionListener(e -> safe(() -> actualizarAll()));
        btnVolverMenu.addActionListener(e -> dispose());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(2);
        setTitle("Ventas, pagos y facturación (RF06-RF07)");
        pnl = new javax.swing.JPanel();
        pnl.setLayout(new BorderLayout(10, 10));
        pnl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        ventaTabla = new javax.swing.JTable();
        ventaTabla.setModel(new javax.swing.table.DefaultTableModel(new Object[0][0], new String[]{"Contrato", "Proyecto", "Unidad", "Cliente", "Precio neto de venta", "Capital pagado (incluye banco)", "Balance", "Estado"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        ventaTabla.setPreferredScrollableViewportSize(new Dimension(1000, 160));
        accionPanel = new javax.swing.JPanel();
        accionPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        btnFirmar = new javax.swing.JButton();
        btnFirmar.setText("1. Pagar inicial / firmar");
        btnPagarCuota = new javax.swing.JButton();
        btnPagarCuota.setText("2. Pagar cuota seleccionada");
        btnActualizarMora = new javax.swing.JButton();
        btnActualizarMora.setText("Actualizar cuotas vencidas");
        btnDesembolso = new javax.swing.JButton();
        btnDesembolso.setText("3. Registrar desembolso bancario");
        btnEstadoCuenta = new javax.swing.JButton();
        btnEstadoCuenta.setText("Ver estado de cuenta (RF07)");
        accionPanel.add(btnFirmar);
        accionPanel.add(btnPagarCuota);
        accionPanel.add(btnActualizarMora);
        accionPanel.add(btnDesembolso);
        accionPanel.add(btnEstadoCuenta);
        cuotaTabla = new javax.swing.JTable();
        cuotaTabla.setModel(new javax.swing.table.DefaultTableModel(new Object[0][0], new String[]{"N.º de cuota", "Fecha de vencimiento", "Monto S/", "Estado", "Días de atraso", "Interés moratorio S/", "Monto adeudado"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        top = new javax.swing.JPanel();
        top.setLayout(new BorderLayout());
        scroll1 = new javax.swing.JScrollPane();
        scroll1.setViewportView(ventaTabla);
        top.add(scroll1, BorderLayout.CENTER);
        top.add(accionPanel, BorderLayout.SOUTH);
        pnl.add(top, BorderLayout.NORTH);
        scroll2 = new javax.swing.JScrollPane();
        scroll2.setViewportView(cuotaTabla);
        pnl.add(scroll2, BorderLayout.CENTER);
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
    private javax.swing.JTable ventaTabla;
    private javax.swing.JPanel accionPanel;
    private javax.swing.JButton btnFirmar;
    private javax.swing.JButton btnPagarCuota;
    private javax.swing.JButton btnActualizarMora;
    private javax.swing.JButton btnDesembolso;
    private javax.swing.JButton btnEstadoCuenta;
    private javax.swing.JTable cuotaTabla;
    private javax.swing.JPanel top;
    private javax.swing.JScrollPane scroll1;
    private javax.swing.JScrollPane scroll2;
    private javax.swing.JPanel barra;
    private javax.swing.JButton btnActualizarVentana;
    private javax.swing.JButton btnVolverMenu;
    // End of variables declaration//GEN-END:variables


    private String[] comprobanteDatos(Cliente clienteRegistrar){
        JComboBox<String> tipo=new JComboBox<>(new String[] {
            "Boleta","Factura"
        });
        JTextField ruc=new JTextField(),nombre=new JTextField();
        JPanel p=new JPanel(new GridLayout(0,2));
        p.add(new JLabel("Tipo de comprobante"));
        p.add(tipo);
        p.add(new JLabel("RUC (factura)"));
        p.add(ruc);
        p.add(new JLabel("Razón social (factura)"));
        p.add(nombre);
        if(JOptionPane.showConfirmDialog(this,p,"Facturación",JOptionPane.OK_CANCEL_OPTION)!=JOptionPane.OK_OPTION)return null;
        return new String[] {
            (String)tipo.getSelectedItem(),ruc.getText().trim(),nombre.getText().trim()
        };
    }

    private void cargarPagoCronograma(Venta v) {
        if (cuotaModelo == null || v == null) return;
        cuotaModelo.setRowCount(0);
        for (CuotaPago c : v.getCronograma()) {
            String estructuras = v.getEstadoVenta().equals("Desistida") ? "ANULADA" : (c.estaPagada() ? "PAGADA" : (c.estaVencida() ? "VENCIDA" : "Pendiente"));
            cuotaModelo.addRow(new Object[]{
                c.getCuotaNumero(), c.getVencimientoFecha(),
                (Utilidades.decimales(c.getMonto())), estructuras, c.getDiasAtraso(),
                (Utilidades.decimales(c.getInteresMoratorio())),
                (Utilidades.decimales(v.getEstadoVenta().equals("Desistida") || c.estaPagada() ? 0 : c.getTotalConInteres()))
            });
        }
    }


    @Override
    protected void actualizarAll() {
        sistema.actualizarEstadosActuales();
        if (ventaModelo != null) {
            int seleccion = ventaTabla.getSelectedRow();
            ventaModelo.setRowCount(0);
            for (int i = 0; i < sistema.getCantidadVentas(); i++) {
                Venta v = sistema.getVentas()[i];
                ventaModelo.addRow(new Object[]{
                    v.getNumeroContrato(), v.getProyecto().getCodigo(), v.getUnidad().getCodigo(),
                    v.getCliente().getNombreCompleto(), (Utilidades.decimales(v.getPrecioTotalVenta())),
                    (Utilidades.decimales(v.getCapitalPagado())),
                    (Utilidades.decimales(v.getSaldoPendiente())), v.getEstadoVenta()
                });
            }
            if (seleccion >= 0 && seleccion < ventaModelo.getRowCount()) ventaTabla.setRowSelectionInterval(seleccion, seleccion);
        }
    }
}
