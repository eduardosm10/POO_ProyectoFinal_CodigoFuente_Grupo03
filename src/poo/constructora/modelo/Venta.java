package poo.constructora.modelo;


public class Venta {
    private static int siguienteContrato = 1001;
    private String numeroContrato;
    private Proyecto proyecto;
    private UnidadInmobiliaria unidad;
    private Cliente cliente;
    private AsesorInmobiliario asesor;
    private String copropietarios;

    private Adicional[] adicionales;
    private int cantidadAdicionales;
    private PaquetePromocional paqueteOferta;

    private double precioUnidad;
    private double montoAdicionales;
    private double montoPaquete;
    private String[] garantiaObservaciones = new String[50];
    private boolean[] cerradasObservaciones = new boolean[50];
    private int cantidadObservaciones;
    private double descuentoOBono;
    private double precioTotalVenta;
    private double cuotaInicial;
    private int cantidadCuotas;
    private double separacionDeposito;
    private double capitalPagado;
    private double bancoDesembolso;

    private String estadoVenta;
    private Fecha separacionFecha;
    private String estadoHistorial;
    private String garantiaNotas;

    private CuotaPago[] cronograma;
    private ComprobantePago[] comprobantes;
    private int cantidadComprobantes;

    public Venta(Proyecto proyecto, UnidadInmobiliaria unidad, Cliente cliente, AsesorInmobiliario asesor,
                 String copropietarios, Adicional[] adicionales, int cantidadAdicionales, PaquetePromocional paqueteOferta,
                 double cuotaInicial, int cantidadCuotas, double separacionDeposito) {
        this.numeroContrato = "CTR-" + (siguienteContrato++);
        this.proyecto = proyecto;
        this.unidad = unidad;
        this.cliente = cliente;
        this.asesor = asesor;
        this.copropietarios = copropietarios;
        this.adicionales = new Adicional[cantidadAdicionales];
        for (int i = 0; i < cantidadAdicionales; i++) {
            this.adicionales[i] = adicionales[i];
        }
        this.cantidadAdicionales = cantidadAdicionales;
        this.paqueteOferta = paqueteOferta;
        this.cuotaInicial = cuotaInicial;
        this.cantidadCuotas = cantidadCuotas;
        this.separacionDeposito = separacionDeposito;

        this.precioUnidad = unidad.calcularPrecioFinal();
        this.montoAdicionales = 0;
        for (int i = 0; i < cantidadAdicionales; i++) {
            this.montoAdicionales += adicionales[i].calcularPrecioFinal();
        }
        if (paqueteOferta != null) {
            this.montoPaquete = paqueteOferta.calcularPrecioFinal();
        }

        this.descuentoOBono = cliente.calcularDescuentoOBono(this.precioUnidad);
        this.precioTotalVenta = Math.round((this.precioUnidad + this.montoAdicionales + this.montoPaquete - this.descuentoOBono)*100)/100.0;

        this.capitalPagado = 0;
        this.bancoDesembolso = 0;
        this.estadoVenta = "Separada";
        this.separacionFecha = Fecha.hoy();
        this.estadoHistorial = "[" + Fecha.hoy() + "] Venta separada (válida por 15 días).\n";
        this.garantiaNotas = "No hay observaciones de garantía registradas.";

        this.cronograma = new CuotaPago[cantidadCuotas];
        this.comprobantes = new ComprobantePago[40];
        this.cantidadComprobantes = 0;

        generarCronograma();
    }

    private void generarCronograma() {
        double directoSaldo = precioTotalVenta - cuotaInicial;
        if (!cliente.getModalidadCompra().equals("Contado")) {
            directoSaldo = (precioTotalVenta - cuotaInicial) * 0.30;
        }
        directoSaldo = Math.round(directoSaldo*100)/100.0;
        long cents=Math.round(directoSaldo*100);
        long baseCentavos=cents/cantidadCuotas;
        long extraCentavos=cents%cantidadCuotas;
        Fecha base = Fecha.hoy();
        for (int i = 0; i < cantidadCuotas; i++) {
            double pagoMonto = (baseCentavos + (i<extraCentavos?1:0))/100.0;
            cronograma[i] = new CuotaPago(i + 1, base.sumarMeses(i + 1).toString(), pagoMonto);

        }
    }

    public void agregarComprobante(ComprobantePago c) {
        if (cantidadComprobantes >= comprobantes.length) throw new IllegalArgumentException("Capacidad de comprobantes agotada");
        if (cantidadComprobantes < comprobantes.length) {
            comprobantes[cantidadComprobantes++] = c;
            capitalPagado = Math.round((capitalPagado + c.getCapital())*100)/100.0;
        }
    }

    public void registrarHistorial(String evento) {
        registrarHistorial(evento, Fecha.hoy());
    }

    public void registrarHistorial(String evento, Fecha fecha) {
        estadoHistorial += "[" + fecha + "] " + evento + "\n";
    }

    public int contarCuotasVencidas() {
        int cantidad = 0;
        for (CuotaPago c : cronograma) {
            if (c != null && !c.estaPagada() && c.estaVencida()) cantidad++;
        }
        return cantidad;
    }

    public double getInteresMoratorioTotal() {
        double sum = 0;
        for (CuotaPago c : cronograma) {
            if (c != null && !c.estaPagada()) sum += c.getInteresMoratorio();
        }
        return sum;
    }

    public double getSaldoPendiente() {
        if (estadoVenta.equals("Desistida")) return 0;
        double totalConInteres = precioTotalVenta + getInteresMoratorioTotal();
        double saldo = totalConInteres - capitalPagado;
        return Math.max(0, Math.round(saldo*100)/100.0);
    }

    public void actualizarMorosidadEstado() {
        actualizarMorosidadEstado(Fecha.hoy());
    }

    private void actualizarMorosidadEstado(Fecha fecha) {
        if (!estadoVenta.equals("Contrato Firmado") && !estadoVenta.equals("En Morosidad")) return;
        if (contarCuotasVencidas() >= 3 && !estadoVenta.equals("En Morosidad")) {
            estadoVenta = "En Morosidad";
            registrarHistorial("Morosidad automática: al menos tres cuotas vencidas.", fecha);
        }
    }

    public void actualizarMora(Fecha fecha) {
        if (!estadoVenta.equals("Contrato Firmado") && !estadoVenta.equals("En Morosidad")) return;
        for(CuotaPago c:cronograma) c.actualizarMora(fecha);
        actualizarMorosidadEstado(fecha);
        if (estadoVenta.equals("En Morosidad") && contarCuotasVencidas()<3) { estadoVenta="Contrato Firmado"; registrarHistorial("Morosidad regularizada", fecha); }
    }
    public int cantidadDeAdicional(Adicional a) {
        int n=0; for(Adicional x:adicionales) if(x==a)n++;
        if(paqueteOferta!=null) for(int i=0;i<paqueteOferta.getCantidadAdicionales();i++) if(paqueteOferta.getAdicionalesIncluidos()[i]==a)n++;
        return n;
    }
    public void agregarGarantiaObservacion(String texto) {
        if(cantidadObservaciones>=garantiaObservaciones.length)throw new IllegalArgumentException("Capacidad de garantías agotada");
        garantiaObservaciones[cantidadObservaciones++]=texto;
    }
    public void cerrarGarantiaObservacion(int i) { if(i<1||i>cantidadObservaciones||cerradasObservaciones[i-1])throw new IllegalArgumentException("Observación inválida o cerrada"); cerradasObservaciones[i-1]=true; }
    public String garantiaDatos() { String s=""; for(int i=0;i<cantidadObservaciones;i++)s+=(i+1)+". "+garantiaObservaciones[i]+(cerradasObservaciones[i]?" [Cerrada]":" [Abierta]")+"\n"; return s; }
    public double getMontoPaquete(){return montoPaquete;}
    public void setAsesor(AsesorInmobiliario a){asesor=a;}
    public void setCliente(Cliente c){cliente=c;}
    public double esperadoBancoMonto() {
        if(cliente instanceof ClienteContado)return 0;
        double directoMonto=0;
        for(CuotaPago c:cronograma)directoMonto+=c.getMonto();
        return Math.max(0,Math.round((precioTotalVenta-cuotaInicial-directoMonto)*100)/100.0);
    }
    public String getNumeroContrato() { return numeroContrato; }
    public Proyecto getProyecto() { return proyecto; }
    public UnidadInmobiliaria getUnidad() { return unidad; }
    public Cliente getCliente() { return cliente; }
    public AsesorInmobiliario getAsesor() { return asesor; }
    public String getCopropietarios() { return copropietarios; }
    public double getPrecioUnidad() { return precioUnidad; }
    public double getMontoAdicionales() { return montoAdicionales; }
    public double getDescuentoOBono() { return descuentoOBono; }
    public double getPrecioTotalVenta() { return precioTotalVenta; }
    public double getCuotaInicial() { return cuotaInicial; }
    public int getCantidadCuotas() { return cantidadCuotas; }
    public double getDepositoSeparacion() { return separacionDeposito; }
    public double getCapitalPagado() { return capitalPagado; }
    public double getDesembolsoBanco() { return bancoDesembolso; }
    public void setBancoDesembolso(double bancoDesembolso) { this.bancoDesembolso = bancoDesembolso; }
    public String getEstadoVenta() { return estadoVenta; }
    public void setEstadoVenta(String estadoVenta) { this.estadoVenta = estadoVenta; }
    public Fecha getFechaSeparacion() { return separacionFecha; }
    public void setSeparacionFecha(Fecha separacionFecha) { this.separacionFecha = separacionFecha; }
    public String getHistorialEstados() { return estadoHistorial; }
    public String getNotasGarantia() { return garantiaNotas; }
    public void setGarantiaNotas(String obs) { this.garantiaNotas = obs; }
    public CuotaPago[] getCronograma() { return cronograma; }
    public ComprobantePago[] getComprobantes() { return comprobantes; }
    public int getCantidadComprobantes() { return cantidadComprobantes; }
    public PaquetePromocional getPaqueteOferta() { return paqueteOferta; }
}
