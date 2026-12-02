package poo.constructora.modelo;

public class ClienteCreditoHipotecario extends Cliente {
    public ClienteCreditoHipotecario(String dni, String nombres, String apellidos, String civilEstado,
                                     String conyugeDatos, String telefono, String correo, double familiarIngreso) {
        super(dni, nombres, apellidos, civilEstado, conyugeDatos, telefono, correo, familiarIngreso);
    }

    @Override
    public String getModalidadCompra() { return "Crédito Hipotecario"; }

    @Override
    public double calcularDescuentoOBono(double basePrecio) {
        return 0.0;
    }

    @Override
    public double getTasaInicialMinima() {
        return 0.10;
    }
}
