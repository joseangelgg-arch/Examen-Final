
package Modelo;

public class LineaPedido {
    private int id;
    private int cantidad;
    private Producto producto;

    public LineaPedido(int id, int cantidad, Producto producto) {
        this.id = id;
        this.cantidad = cantidad;
        this.producto = producto;
    }

    public int getId() {
        return id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int calcularSubtotalLineaPedido(){
        
        return producto.getPrecio()*cantidad;
    }

    @Override
    public String toString() {
        return producto + "x"+cantidad +" = "+calcularSubtotalLineaPedido();
    }
    
    
    
    
}
