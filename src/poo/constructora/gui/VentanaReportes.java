package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

public class VentanaReportes extends VentanaModulo {

    public VentanaReportes() {
        super();
        initComponents();
        setSize(1120, 700);
    }

    public VentanaReportes(SistemaInmobiliario sistema) {
        super(sistema, "Reportes gerenciales (RF08)", "Administrador");
        initComponents();
        configurarEventos();
        setSize(1120, 700);
        setLocationRelativeTo(null);
        actualizarAll();
    }

    private void configurarEventos() {
        DefaultTableModel reporteModelo = model(new String[]{},0);
        reporteTabla.setModel(reporteModelo);
        btnInventoryReporte.addActionListener(e->safe(()->{
            sistema.actualizarEstadosActuales();reporteModelo.setDataVector(null,new String[]{"Proyecto","Torre","Disponible","Separada","Vendida","Entregada","% vendido"});int[] totals=new int[4];
            for(int i=0;i<sistema.getCantidadProyectos();i++) {
                Proyecto p=sistema.getProyectos()[i];
                for(int t=0;t<p.getCantidadTorres();t++) {
                    int[] counts=new int[4];
                    for(int j=0;j<p.getCantidadUnidades();j++) {
                        UnidadInmobiliaria u=p.getUnidades()[j];
                        if(p.getTorreIndice(u.getTorre())!=t)continue;
                        int k=u.getEstado().equals("Disponible")?0:u.getEstado().equals("Separada")?1:u.getEstado().equals("Vendida")?2:3;
                        counts[k]++;
                        totals[k]++;
                    }int n=counts[0]+counts[1]+counts[2]+counts[3];
                    reporteModelo.addRow(new Object[] {
                        p.getCodigo(),(char)('A'+t),counts[0],counts[1],counts[2],counts[3],n==0?0:100.0*(counts[2]+counts[3])/n
                    });
                }
            }
            int n=totals[0]+totals[1]+totals[2]+totals[3];
            reporteModelo.addRow(new Object[] {
                "TOTAL","",totals[0],totals[1],totals[2],totals[3],n==0?0:100.0*(totals[2]+totals[3])/n
            });
        }));
        btnProductivityReporte.addActionListener(e->safe(()->{
            sistema.actualizarEstadosActuales();
            reporteModelo.setDataVector(null,new String[] {
                "Empleado","Rol","Proyecto / torre","Ventas cerradas","Monto vendido S/","Avance %"
            });
            int cantidad=0;
            double total=0,progress=0;
            int towers=0;
            for(int i=0;i<sistema.getCantidadEmpleados();i++) {
                Empleado registroEmpleado=sistema.getEmpleados()[i];
                if(registroEmpleado instanceof AsesorInmobiliario) {
                    int n=0;
                    double monto=0;
                    for(int j=0;j<sistema.getCantidadVentas();j++) {
                        Venta v=sistema.getVentas()[j];
                        if(v.getAsesor()==registroEmpleado&&!v.getEstadoVenta().equals("Separada")&&!v.getEstadoVenta().equals("Desistida")) {
                            n++;
                            monto+=v.getPrecioTotalVenta();
                        }
                    }cantidad+=n;
                    total+=monto;
                    reporteModelo.addRow(new Object[] {
                        registroEmpleado.getNombreCompleto(),registroEmpleado.getRol(),"",n,monto,""
                    });
                }
            }
            for(int i=0;i<sistema.getCantidadProyectos();i++) {
                Proyecto p=sistema.getProyectos()[i];
                for(int j=0;j<p.getCantidadTorres();j++) {
                    double v=p.calcularAvancePonderadoTorre(j);
                    progress+=v;
                    towers++;
                    reporteModelo.addRow(new Object[] {
                        p.getTorreIngeniero(j)==null?"Sin registro":p.getTorreIngeniero(j),"Ingeniero",p.getCodigo()+" / "+(char)('A'+j),"","",v
                    });
                }
            }reporteModelo.addRow(new Object[] {
                "TOTAL / PROMEDIO","","",cantidad,total,towers==0?0:progress/towers
            });
        }));
        btnMoraReporte.addActionListener(e->safe(()-> {
            sistema.actualizarEstadosActuales();reporteModelo.setDataVector(null,new String[] {
                "Contrato","Cliente","Cuota","Días de atraso","Capital","Interés moratorio","Monto adeudado"
            });double total=0;for(int i=0;i<sistema.getCantidadVentas();i++) {
                Venta v=sistema.getVentas()[i];if(!v.getEstadoVenta().equals("Contrato Firmado")&&!v.getEstadoVenta().equals("En Morosidad"))continue;for(CuotaPago q:v.getCronograma())if(q.estaVencida()) {
                    total+=q.getTotalConInteres();reporteModelo.addRow(new Object[] {
                        v.getNumeroContrato(),v.getCliente().getNombreCompleto(),q.getCuotaNumero(),q.getDiasAtraso(),q.getMonto(),q.getInteresMoratorio(),q.getTotalConInteres()
                    });
                }
            }reporteModelo.addRow(new Object[] {
                "TOTAL","","","","","",total
            });
        }));
        btnIngresosReporte.addActionListener(e -> safe(() -> {
            JTextField desde = new JTextField(Fecha.hoy().sumarMeses(-1).toString());
            JTextField hasta = new JTextField(Fecha.hoy().toString());
            JPanel formulario = new JPanel(new GridLayout(0, 2));
            formulario.add(new JLabel("Desde AAAA-MM-DD"));
            formulario.add(desde);
            formulario.add(new JLabel("Hasta AAAA-MM-DD"));
            formulario.add(hasta);
            if (JOptionPane.showConfirmDialog(this, formulario, "Rango de ingresos",
                    JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
            Fecha inicio = Fecha.desdeTexto(desde.getText());
            Fecha fin = Fecha.desdeTexto(hasta.getText());
            if (fin.esAnterior(inicio)) throw new IllegalArgumentException("Rango de fechas inválido");
            reporteModelo.setDataVector(null, new String[]{
                "Proyecto", "Unidades netas", "Adicionales", "Paquetes",
                "Interés moratorio", "IGV", "Total"
            });
            double[] totales = new double[5];
            for (int i = 0; i < sistema.getCantidadProyectos(); i++) {
                Proyecto proyecto = sistema.getProyectos()[i];
                double[] montos = sistema.calcularIngresos(proyecto, inicio, fin);
                for (int j = 0; j < montos.length; j++) totales[j] += montos[j];
                reporteModelo.addRow(ingresosFila(proyecto.getCodigo(), montos));
            }
            reporteModelo.addRow(ingresosFila("TOTAL", totales));
        }));
        btnActualizarVentana.addActionListener(e -> safe(() -> actualizarAll()));
        btnVolverMenu.addActionListener(e -> dispose());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(2);
        setTitle("Reportes gerenciales (RF08)");
        pnl = new javax.swing.JPanel();
        pnl.setLayout(new BorderLayout(10, 10));
        pnl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        top = new javax.swing.JPanel();
        top.setLayout(new FlowLayout(FlowLayout.LEFT));
        btnInventoryReporte = new javax.swing.JButton();
        btnInventoryReporte.setText("1. Inventario por proyecto y torre");
        btnProductivityReporte = new javax.swing.JButton();
        btnProductivityReporte.setText("2. Productividad del personal");
        btnMoraReporte = new javax.swing.JButton();
        btnMoraReporte.setText("3. Cartera morosa");
        btnIngresosReporte = new javax.swing.JButton();
        btnIngresosReporte.setText("4. Ingresos");
        top.add(btnInventoryReporte);
        top.add(btnProductivityReporte);
        top.add(btnMoraReporte);
        top.add(btnIngresosReporte);
        pnl.add(top, BorderLayout.NORTH);
        reporteTabla = new javax.swing.JTable();
        reporteTabla.setModel(new javax.swing.table.DefaultTableModel(new Object[0][0], new String[]{"Proyecto", "Torre", "Disponible", "Separada", "Vendida", "Entregada", "% vendido"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        scroll1 = new javax.swing.JScrollPane();
        scroll1.setViewportView(reporteTabla);
        pnl.add(scroll1, BorderLayout.CENTER);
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
    private javax.swing.JButton btnInventoryReporte;
    private javax.swing.JButton btnProductivityReporte;
    private javax.swing.JButton btnMoraReporte;
    private javax.swing.JButton btnIngresosReporte;
    private javax.swing.JTable reporteTabla;
    private javax.swing.JScrollPane scroll1;
    private javax.swing.JPanel barra;
    private javax.swing.JButton btnActualizarVentana;
    private javax.swing.JButton btnVolverMenu;
    // End of variables declaration//GEN-END:variables


    private Object[] ingresosFila(String proyecto,double[] v) {
        return new Object[] {
            proyecto,(Utilidades.decimales(v[0])),(Utilidades.decimales(v[1])),(Utilidades.decimales(v[2])),(Utilidades.decimales(v[3])),(Utilidades.decimales(v[4])),(Utilidades.decimales(v[0]+v[1]+v[2]+v[3]+v[4]))
        };
    }

    @Override
    protected void actualizarAll() {
        sistema.actualizarEstadosActuales();
    }
}
