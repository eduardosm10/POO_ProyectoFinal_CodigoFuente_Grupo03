package poo.constructora.modelo;

public class ClienteMivivienda extends Cliente {
    public static final double MIVIVIENDA_MAX_VALUE = 464200.0;
    public static final double GOOD_PAYER_BONUS = 25700.0;

    public ClienteMivivienda(String dni, String nombres, String apellidos, String civilEstado,
                             String conyugeDatos, String telefono, String correo, double familiarIngreso) {
        super(dni, nombres, apellidos, civilEstado, conyugeDatos, telefono, correo, familiarIngreso);
    }

    @Override
    public String getModalidadCompra() { return "Crédito Mivivienda"; }

    @Override
    public double calcularDescuentoOBono(double basePrecio) {
        return (basePrecio <= MIVIVIENDA_MAX_VALUE) ? GOOD_PAYER_BONUS : 0.0;
    }

    @Override
    public double getTasaInicialMinima() {
        return 0.075;
    }
}
