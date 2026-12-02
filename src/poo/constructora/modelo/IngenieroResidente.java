package poo.constructora.modelo;

public class IngenieroResidente extends Empleado {
    private String cip;
    private String asignadoProyectoCodigo;

    public IngenieroResidente(String dni, String nombres, String apellidos, String usuario, String contrasena,
                              String cip, String asignadoProyectoCodigo) {
        super(dni, nombres, apellidos, usuario, contrasena);
        this.cip = cip;
        this.asignadoProyectoCodigo = asignadoProyectoCodigo;
    }

    @Override
    public String getRol() {
        return "Ingeniero Residente";
    }

    public String getCip() { return cip; }
    public void setCip(String cip) { this.cip = cip; }
    public String getAsignadoProyectoCodigo() { return asignadoProyectoCodigo; }
    public void setAsignadoProyectoCodigo(String asignadoProyectoCodigo) { this.asignadoProyectoCodigo = asignadoProyectoCodigo; }
}
