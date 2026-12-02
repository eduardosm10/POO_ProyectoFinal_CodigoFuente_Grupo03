package poo.constructora.modelo;

import poo.constructora.interfaces.CalculablePrecio;

public class Adicional implements CalculablePrecio {
    private String codigo;
    private String proyectoCodigo;
    private String nombre;
    private double precio;
    private int disponibleStock;

    public Adicional(String codigo, String proyectoCodigo, String nombre, double precio, int disponibleStock) {
        this.codigo = codigo;
        this.proyectoCodigo = proyectoCodigo;
        this.nombre = nombre;
        this.precio = precio;
        this.disponibleStock = disponibleStock;
    }

    @Override
    public double calcularPrecioFinal() {
        return precio;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getProyectoCodigo() { return proyectoCodigo; }
    public void setProyectoCodigo(String proyectoCodigo) { this.proyectoCodigo = proyectoCodigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getStockDisponible() { return disponibleStock; }
    public void setDisponibleStock(int disponibleStock) { if(disponibleStock<0)throw new IllegalArgumentException("El stock no puede ser negativo"); this.disponibleStock = disponibleStock; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (S/ " + precio + " | Stock: " + disponibleStock + ")";
    }
}
