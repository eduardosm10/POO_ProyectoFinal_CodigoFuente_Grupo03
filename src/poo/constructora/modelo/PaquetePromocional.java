package poo.constructora.modelo;

import poo.constructora.interfaces.CalculablePrecio;

public class PaquetePromocional implements CalculablePrecio {
    private String codigo;
    private String proyectoCodigo;
    private String nombre;
    private Adicional[] incluidosAdicionales;
    private int cantidadAdicionales;
    private double promocionalPrecio;

    public PaquetePromocional(String codigo, String proyectoCodigo, String nombre, double promocionalPrecio) {
        this.codigo = codigo;
        this.proyectoCodigo = proyectoCodigo;
        this.nombre = nombre;
        this.promocionalPrecio = promocionalPrecio;
        this.incluidosAdicionales = new Adicional[10];
        this.cantidadAdicionales = 0;
    }

    public void addComponent(Adicional a) {
        if (cantidadAdicionales >= incluidosAdicionales.length) throw new IllegalArgumentException("Máximo 10 componentes por paquete");
        if (cantidadAdicionales < incluidosAdicionales.length) {
            incluidosAdicionales[cantidadAdicionales++] = a;
        }
    }

    @Override
    public double calcularPrecioFinal() {
        return promocionalPrecio;
    }

    public String getComponenteLista() {
        String detalle = "";
        for (int i = 0; i < cantidadAdicionales; i++) {
            detalle += incluidosAdicionales[i].getNombre();
            if (i < cantidadAdicionales - 1) detalle += ", ";
        }
        return detalle;
    }

    public String getCodigo() { return codigo; }
    public void setProyectoCodigo(String proyectoCodigo){this.proyectoCodigo=proyectoCodigo;}
    public String getProyectoCodigo() { return proyectoCodigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Adicional[] getAdicionalesIncluidos() { return incluidosAdicionales; }
    public int getCantidadAdicionales() { return cantidadAdicionales; }
    public double getPromocionalPrecio() { return promocionalPrecio; }
    public void setPromocionalPrecio(double promocionalPrecio) { this.promocionalPrecio = promocionalPrecio; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " [S/ " + promocionalPrecio + "] (" + getComponenteLista() + ")";
    }
}
