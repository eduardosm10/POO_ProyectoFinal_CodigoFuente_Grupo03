package poo.constructora.modelo;

public class Flat extends UnidadInmobiliaria {
    public Flat(String codigo, String torre, int piso, double techadaArea, double libreArea,
                int dormitorios, String vista, double basePrecioPorM2) {
        super(codigo, torre, piso, techadaArea, libreArea, dormitorios, vista, basePrecioPorM2);
    }

    @Override
    public String getTipo() { return "Flat"; }

    @Override
    public double calcularPrecioFinal() {
        double base = techadaArea * basePrecioPorM2;
        double pisoRecargo = (piso >= 5) ? base * 0.015 * (piso - 4) : 0;
        return base + pisoRecargo;
    }
}
