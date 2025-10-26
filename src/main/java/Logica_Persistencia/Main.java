
package Logica_Persistencia;
import Logica_Persistencia.logica.TiendaService;
import Logica_Persistencia.Modelo.Producto;

/**
 *
 * @author Malena
 */
public class Main {

    public static void main(String[] args) {
        TiendaService servicio = new TiendaService();

        servicio.agregarProducto(1, "Mouse", 350.0);
        servicio.agregarProducto(2, "Teclado", 500.0);

        System.out.println("Productos en la tienda:");
        for (Producto p : servicio.obtenerProductos()) {
            System.out.println(p);
        }
    }
}
