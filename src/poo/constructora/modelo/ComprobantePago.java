package poo.constructora.modelo;

import poo.constructora.interfaces.ImprimibleComprobante;

public class ComprobantePago implements ImprimibleComprobante {
    private static int siguienteComprobante = 1;
    private String comprobanteNumero;
    private String comprobanteTipo;
    private String ruc;
    private String razonSocial;
    private String fecha;
    private String concepto;
    private double totalMonto;
    private double exentoLandValor;
    private double gravadoConstructionValor;
    private double vat;
    private double capital, moraInteres;

    public ComprobantePago(String comprobanteTipo, String ruc, String razonSocial,
                           String fecha, String concepto, double totalMonto) {
        this(comprobanteTipo,ruc,razonSocial,fecha,concepto,totalMonto,0);
    }
    public ComprobantePago(String comprobanteTipo, String ruc, String razonSocial,
                           String fecha, String concepto, double capital, double moraInteres) {
        if (!"Boleta".equals(comprobanteTipo) && !"Factura".equals(comprobanteTipo)) throw new IllegalArgumentException("Tipo de comprobante inválido");
        if ("Factura".equals(comprobanteTipo) && (ruc==null || !Utilidades.soloDigitos(ruc, 11) || razonSocial==null || razonSocial.trim().isEmpty())) throw new IllegalArgumentException("La factura requiere RUC de 11 dígitos y razón social");
        if (!Utilidades.numeroFinito(capital) || !Utilidades.numeroFinito(moraInteres) || capital < 0 || moraInteres < 0) throw new IllegalArgumentException("Pago inválido");
        String prefix = comprobanteTipo.equalsIgnoreCase("Factura") ? "F001-" : "B001-";
        this.comprobanteNumero = prefix + (Utilidades.digitos(siguienteComprobante++, 6));
        this.comprobanteTipo = comprobanteTipo;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.fecha = fecha;
        this.concepto = concepto;
        this.capital=capital; this.moraInteres=moraInteres;
        this.exentoLandValor = capital * 0.50;
        this.gravadoConstructionValor = capital * 0.50;
        this.vat = Math.round(gravadoConstructionValor * 0.18 * 100)/100.0;
        this.totalMonto = Math.round((capital + moraInteres + vat)*100)/100.0;
    }

    @Override
    public String generarDetalleComprobante() {
        String detalle = "";
        detalle += "=========================================\n";
        detalle += "   CONSTRUCTORA E INMOBILIARIA LIMA SAC  \n";
        detalle += "=========================================\n";
        detalle += "Comprobante: " + comprobanteTipo.toUpperCase() + " " + comprobanteNumero + "\n";
        detalle += "Fecha       : " + fecha + "\n";
        if (comprobanteTipo.equalsIgnoreCase("Factura")) {
            detalle += "RUC        : " + ruc + "\n";
            detalle += "Razón social : " + razonSocial + "\n";
        } else {
            detalle += "Cliente   : " + razonSocial + "\n";
        }
        detalle += "Concepto    : " + concepto + "\n";
        detalle += "-----------------------------------------\n";
        detalle += ("Valor del terreno (50" + "%" + " exonerado): S/ " + Utilidades.decimales(exentoLandValor) + "\n");
        detalle += ("Base de construcción (gravada) : S/ " + Utilidades.decimales(gravadoConstructionValor) + "\n");
        detalle += ("IGV (18" + "%" + " sobre construcción)   : S/ " + Utilidades.decimales(vat) + "\n");
        detalle += ("Interés moratorio               : S/ " + Utilidades.decimales(moraInteres) + "\n");
        detalle += ("TOTAL PAGADO                : S/ " + Utilidades.decimales(totalMonto) + "\n");
        detalle += "=========================================\n";
        return detalle;
    }

    public double getCapital() {return capital;}
    public double getMoraInteresMonto() {return moraInteres;}
    public String getComprobanteNumero() { return comprobanteNumero; }
    public double getTotalMonto() { return totalMonto; }
    public double getIgv() { return vat; }
    public String getFecha() { return fecha; }
}
