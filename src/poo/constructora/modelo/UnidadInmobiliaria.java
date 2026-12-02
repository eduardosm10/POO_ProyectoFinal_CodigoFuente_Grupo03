package poo.constructora.modelo;

import poo.constructora.interfaces.CalculablePrecio;

public abstract class UnidadInmobiliaria implements CalculablePrecio {
    protected String codigo;
    protected String torre;
    protected int piso;
    protected double techadaArea;
    protected double libreArea;
    protected int dormitorios;
    protected String vista;
    protected double basePrecioPorM2;
    protected String estado; 

    public UnidadInmobiliaria(String codigo, String torre, int piso, double techadaArea, double libreArea,
                              int dormitorios, String vista, double basePrecioPorM2) {
        this.codigo = codigo;
        this.torre = torre;
        this.piso = piso;
        this.techadaArea = techadaArea;
        this.libreArea = libreArea;
        this.dormitorios = dormitorios;
        this.vista = vista;
        this.basePrecioPorM2 = basePrecioPorM2;
        this.estado = "Disponible";
    }

    public abstract String getTipo();

    @Override
    public abstract double calcularPrecioFinal();

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getTorre() { return torre; }
    public void setTorre(String torre) { this.torre = torre; }
    public int getPiso() { return piso; }
    public void setPiso(int piso) { this.piso = piso; }
    public double getAreaTechada() { return techadaArea; }
    public void setTechadaArea(double techadaArea) { this.techadaArea = techadaArea; }
    public double getAreaLibre() { return libreArea; }
    public void setLibreArea(double libreArea) { this.libreArea = libreArea; }
    public int getDormitorios() { return dormitorios; }
    public void setDormitorios(int dormitorios) { this.dormitorios = dormitorios; }
    public String getVista() { return vista; }
    public void setVista(String vista) { this.vista = vista; }
    public double getPrecioBasePorM2() { return basePrecioPorM2; }
    public void setBasePrecioPorM2(double basePrecioPorM2) { this.basePrecioPorM2 = basePrecioPorM2; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return codigo + " | Torre " + torre + " Piso " + piso + " (" + getTipo() + ") - " + estado;
    }
}
