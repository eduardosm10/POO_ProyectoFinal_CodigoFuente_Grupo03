package poo.constructora.modelo;

public class Penthouse extends UnidadInmobiliaria {
    public Penthouse(String codigo, String torre, int piso, double techadaArea, double libreArea,
                     int dormitorios, String vista, double basePrecioPorM2) {
        super(codigo, torre, piso, techadaArea, libreArea, dormitorios, vista, basePrecioPorM2);
    }

    @Override
    public String getTipo() { return "Penthouse"; }

    @Override
    public double calcularPrecioFinal() {
        double base = (techadaArea + libreArea * 0.60) * basePrecioPorM2;
        double vistaRecargo = vista.equalsIgnoreCase("Exterior") ? base * 0.12 : base * 0.08;
        return base + vistaRecargo;
    }
}
