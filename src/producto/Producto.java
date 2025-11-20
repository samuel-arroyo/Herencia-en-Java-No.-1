/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package producto;

/**
 *
 * @author Samuel A
 */
public class Producto 
{
    // Atributos comunes
    private String claveProducto;
    private String nombreProducto;
    private String fechaCaducidad;
    private int numeroLote;
    private double precioVenta;

    /**
     * Constructor de Producto.
     *
     * @param claveProducto  clave identificadora del producto
     * @param nombreProducto nombre del producto
     * @param fechaCaducidad fecha de caducidad (formato libre, p. ej. "yyyy-MM-dd")
     * @param numeroLote     número de lote
     * @param precioVenta    precio de venta
     */
    public Producto(String claveProducto, String nombreProducto, String fechaCaducidad,
                    int numeroLote, double precioVenta) {
        this.claveProducto = claveProducto;
        this.nombreProducto = nombreProducto;
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
        this.precioVenta = precioVenta;
    }

    // Getters y Setters

    public String getClaveProducto() {
        return claveProducto;
    }

    public void setClaveProducto(String claveProducto) {
        this.claveProducto = claveProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public int getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    /**
     * Muestra la información común del producto por consola.
     */
    public void mostrarInfo() {
        System.out.println("Clave: " + claveProducto);
        System.out.println("Nombre: " + nombreProducto);
        System.out.println("Fecha caducidad: " + fechaCaducidad);
        System.out.println("Número de lote: " + numeroLote);
        System.out.println(String.format("Precio de venta: $%.2f", precioVenta));
    }

    
    public static void main(String[] args) 
    {
        // TODO code application logic here
    }
    
}
