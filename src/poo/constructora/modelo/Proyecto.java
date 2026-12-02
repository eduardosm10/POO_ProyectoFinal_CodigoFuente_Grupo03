package poo.constructora.modelo;

public class Proyecto {
    private String codigo;
    private String nombre;
    private String direccion;
    private String distrito;
    private int cantidadTorres;
    private int pisosPorTorre;
    private String entregaFecha;

    private UnidadInmobiliaria[] unidades;
    private int cantidadUnidades;

    private double[][] partidaAvance;
    private String registradorIngeniero;
    private String[] ingenierosPorTorre;

    public Proyecto(String codigo, String nombre, String direccion, String distrito,
                    int cantidadTorres, int pisosPorTorre, String entregaFecha) {
        if(cantidadTorres<1||cantidadTorres>26||pisosPorTorre<1||pisosPorTorre>100)throw new IllegalArgumentException("Se requieren 1-26 torres y 1-100 pisos");
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.distrito = distrito;
        this.cantidadTorres = cantidadTorres;
        this.pisosPorTorre = pisosPorTorre;
        this.entregaFecha = entregaFecha;
        this.unidades = new UnidadInmobiliaria[200];
        this.cantidadUnidades = 0;
        this.partidaAvance = new double[cantidadTorres][4];
        this.registradorIngeniero = "Sin asignar";
        this.ingenierosPorTorre = new String[cantidadTorres];
    }

    public boolean agregarUnidad(UnidadInmobiliaria u) {
        for (int i = 0; i < cantidadUnidades; i++) {
            if (unidades[i].getCodigo().equalsIgnoreCase(u.getCodigo())) {
                return false;
            }
        }
        if (cantidadUnidades < unidades.length) {
            unidades[cantidadUnidades++] = u;
            return true;
        }
        return false;
    }

    public boolean eliminarUnidad(String unidadCodigo) {
        for (int i = 0; i < cantidadUnidades; i++) {
            if (unidades[i].getCodigo().equalsIgnoreCase(unidadCodigo)) {
                for (int j = i; j < cantidadUnidades - 1; j++) {
                    unidades[j] = unidades[j + 1];
                }
                unidades[--cantidadUnidades] = null;
                return true;
            }
        }
        return false;
    }

    public UnidadInmobiliaria buscarUnidad(String unidadCodigo) {
        for (int i = 0; i < cantidadUnidades; i++) {
            if (unidades[i].getCodigo().equalsIgnoreCase(unidadCodigo)) {
                return unidades[i];
            }
        }
        return null;
    }

    public void registrarTorreAvance(int torreIndice, double estructuras, double albanileria, double instalaciones, double acabados, String ingenieroNombre) {
        if(torreIndice<0||torreIndice>=cantidadTorres)throw new IllegalArgumentException("Torre inválida");
        double[] values={estructuras,albanileria,instalaciones,acabados};
        for(int i=0;i<4;i++)if(!Utilidades.numeroFinito(values[i])||values[i]<partidaAvance[torreIndice][i]||values[i]>100)throw new IllegalArgumentException("El avance debe estar entre 0 y 100 y no disminuir");
        if (torreIndice >= 0 && torreIndice < cantidadTorres) {
            partidaAvance[torreIndice][0] = estructuras;
            partidaAvance[torreIndice][1] = albanileria;
            partidaAvance[torreIndice][2] = instalaciones;
            partidaAvance[torreIndice][3] = acabados;
            this.registradorIngeniero = ingenieroNombre;
            ingenierosPorTorre[torreIndice] = ingenieroNombre;
        }
    }

    public double calcularAvancePonderadoTorre(int torreIndice) {
        if (torreIndice < 0 || torreIndice >= cantidadTorres) return 0;
        return partidaAvance[torreIndice][0] * 0.30 +
               partidaAvance[torreIndice][1] * 0.25 +
               partidaAvance[torreIndice][2] * 0.25 +
               partidaAvance[torreIndice][3] * 0.20;
    }

    public int getTorreIndice(String torre) {
        if (torre == null || torre.trim().isEmpty()) return -1;
        char c = Character.toUpperCase(torre.trim().charAt(0));
        int idx = c - 'A';
        return (idx >= 0 && idx < cantidadTorres && torre.trim().length()==1) ? idx : -1;
    }

    public String getTorreIngeniero(int i) { return ingenierosPorTorre[i]; }
    public void redimensionarProyecto(int cantidadTorres, int pisoCantidad) {
        double[][] progress = new double[cantidadTorres][4];
        String[] engineers = new String[cantidadTorres];
        for (int i=0; i<Math.min(cantidadTorres,this.cantidadTorres); i++) {
            progress[i]=partidaAvance[i]; engineers[i]=ingenierosPorTorre[i];
        }
        partidaAvance=progress; ingenierosPorTorre=engineers;
        this.cantidadTorres=cantidadTorres; this.pisosPorTorre=pisoCantidad;
    }
    public boolean reemplazarUnidad(UnidadInmobiliaria anterior, UnidadInmobiliaria reemplazo) {
        for(int i=0;i<cantidadUnidades;i++) if(unidades[i]==anterior) { unidades[i]=reemplazo; return true; }
        return false;
    }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getDistrito() { return distrito; }
    public void setDistrito(String distrito) { this.distrito = distrito; }
    public int getCantidadTorres() { return cantidadTorres; }
    public int getPisosPorTorre() { return pisosPorTorre; }
    public String getFechaEntrega() { return entregaFecha; }
    public void setEntregaFecha(String entregaFecha) { this.entregaFecha = entregaFecha; }
    public UnidadInmobiliaria[] getUnidades() { return unidades; }
    public int getCantidadUnidades() { return cantidadUnidades; }
    public double[][] getPartidaAvance() { return partidaAvance; }
    public String getRegistradorIngeniero() { return registradorIngeniero; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + distrito + ")";
    }
}
