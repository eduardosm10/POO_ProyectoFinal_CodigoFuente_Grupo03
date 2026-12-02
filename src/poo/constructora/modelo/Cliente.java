package poo.constructora.modelo;

public abstract class Cliente {
    protected String dni;
    protected String nombres;
    protected String apellidos;
    protected String civilEstado;
    protected String conyugeDatos;
    protected String telefono;
    protected String correo;
    protected double familiarIngreso;

    public Cliente(String dni, String nombres, String apellidos, String civilEstado,
                   String conyugeDatos, String telefono, String correo, double familiarIngreso) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.civilEstado = civilEstado;
        this.conyugeDatos = conyugeDatos;
        this.telefono = telefono;
        this.correo = correo;
        this.familiarIngreso = familiarIngreso;
    }

    public abstract String getModalidadCompra();
    public abstract double calcularDescuentoOBono(double basePrecio);
    public abstract double getTasaInicialMinima();

    public String getNombreCompleto() { return nombres + " " + apellidos; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getEstadoCivil() { return civilEstado; }
    public void setCivilEstado(String civilEstado) { this.civilEstado = civilEstado; }
    public String getDatosConyuge() { return conyugeDatos; }
    public void setConyugeDatos(String conyugeDatos) { this.conyugeDatos = conyugeDatos; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public double getIngresoFamiliar() { return familiarIngreso; }
    public void setFamiliarIngreso(double familiarIngreso) { this.familiarIngreso = familiarIngreso; }

    @Override
    public String toString() {
        return dni + " - " + getNombreCompleto() + " [" + getModalidadCompra() + "]";
    }
}
