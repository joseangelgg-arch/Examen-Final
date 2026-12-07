
package Modelo;

public class Producto {
    private int id;
    private String nombre;
    private String descripcion;
    private int precio;

    public Producto(int id, String nombre, String descripcion, int precio) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Producto: "+nombre;
    }
    
    
}
