package poo.constructora.modelo;

public class Duplex extends UnidadInmobiliaria {
    public Duplex(String codigo, String torre, int piso, double techadaArea, double libreArea,
                  int dormitorios, String vista, double basePrecioPorM2) {
        super(codigo, torre, piso, techadaArea, libreArea, dormitorios, vista, basePrecioPorM2);
    }

    @Override
    public String getTipo() { return "Duplex"; }

    @Override
    public double calcularPrecioFinal() {
        return (techadaArea * basePrecioPorM2) + (libreArea * (basePrecioPorM2 * 0.50));
    }
}
