package poo.constructora.modelo;

public class AsesorInmobiliario extends Empleado {
    public AsesorInmobiliario(String dni, String nombres, String apellidos, String usuario, String contrasena) {
        super(dni, nombres, apellidos, usuario, contrasena);
    }

    @Override
    public String getRol() {
        return "Asesor Inmobiliario";
    }
}
