
package Modelo;

import java.util.ArrayList;
import java.util.List;

public class Orden {
    private int id;
    private List<LineaPedido> itemsPedido;

    public Orden(int id) {
        this.id = id;
        itemsPedido = new ArrayList<>();
    }

    public int getId() {
        return id;
    }
    
    public void añadirItem(int id, int cantidad, Producto producto){
        Producto p1 = new Producto(1, "Carpeta", "Carpeta anillada metálica", 1000);
        Producto p2 = new Producto(2, "Tinta", "Tinta china de color negro", 3000);
        
        LineaPedido linea01 = new LineaPedido(1, 2, p1);
        LineaPedido linea02 = new LineaPedido(2, 3, p2);
        itemsPedido.add(linea01);
        itemsPedido.add(linea02);
    }
    
    public int calcularTotalOrden(){
        int total = 0;
        for(LineaPedido lp : itemsPedido){
            total += lp.calcularSubtotalLineaPedido();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Orden " + id;
    }
    
    
}
