package poo.constructora.modelo;

public class ClienteContado extends Cliente {
    public ClienteContado(String dni, String nombres, String apellidos, String civilEstado,
                          String conyugeDatos, String telefono, String correo, double familiarIngreso) {
        super(dni, nombres, apellidos, civilEstado, conyugeDatos, telefono, correo, familiarIngreso);
    }

    @Override
    public String getModalidadCompra() { return "Contado"; }

    @Override
    public double calcularDescuentoOBono(double basePrecio) {
        return basePrecio * 0.05;
    }

    @Override
    public double getTasaInicialMinima() {
        return 0.20;
    }
}
