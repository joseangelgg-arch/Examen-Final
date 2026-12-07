
package Principal;

import Modelo.LineaPedido;
import Modelo.Orden;
import Modelo.Producto;


public class Principal {

    public static void main(String[] args) {
        
        Producto p1 = new Producto(1, "Carpeta", "Carpeta anillada metálica", 1000);
        Producto p2 = new Producto(2, "Tinta", "Tinta china de color negro", 3000);
        
        LineaPedido linea01 = new LineaPedido(1, 2, p1);
        LineaPedido linea02 = new LineaPedido(2, 3, p2);
        
        Orden orden = new Orden(1);
        orden.añadirItem(1, 2, p1);
        orden.añadirItem(1, 3, p2);
        
        System.out.println(orden.toString());
        System.out.println(linea01.toString());
        System.out.println(linea02.toString());
        System.out.println("Total: "+orden.calcularTotalOrden());
    }
}
