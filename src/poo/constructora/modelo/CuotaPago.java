package poo.constructora.modelo;

public class CuotaPago {
    private int cuotaNumero;
    private String vencimientoFecha;
    private double monto;
    private boolean paid;
    private boolean overdue;
    private int diasVencido;
    private double moraInteres;

    public CuotaPago(int cuotaNumero, String vencimientoFecha, double monto) {
        this.cuotaNumero = cuotaNumero;
        this.vencimientoFecha = vencimientoFecha;
        this.monto = monto;
        this.paid = monto == 0;

        this.overdue = false;
        this.diasVencido = 0;
        this.moraInteres = 0.0;
    }

    public void markVencido(int diasVencido) {
        if (!paid && diasVencido > 0) {
            this.overdue = true;
            this.diasVencido = diasVencido;
            this.moraInteres = monto * 0.001 * diasVencido;
        }
    }

    public void actualizarMora(Fecha fecha) {
        if (paid) return;
        int days = fecha.diasDesde(Fecha.desdeTexto(vencimientoFecha));
        overdue = days > 0; diasVencido = Math.max(0,days);
        moraInteres = Math.round(monto * 0.001 * diasVencido * 100)/100.0;
    }
    public double getTotalConInteres() {
        return monto + moraInteres;
    }

    public int getCuotaNumero() { return cuotaNumero; }
    public String getVencimientoFecha() { return vencimientoFecha; }
    public double getMonto() { return monto; }
    public boolean estaPagada() { return paid; }
    public void setPagada(boolean paid) { this.paid = paid; }
    public boolean estaVencida() { return overdue && !paid; }
    public int getDiasAtraso() { return diasVencido; }
    public double getInteresMoratorio() { return moraInteres; }
}
