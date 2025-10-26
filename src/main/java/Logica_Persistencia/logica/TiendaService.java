
package Logica_Persistencia.logica;
import Logica_Persistencia.Modelo.Producto;
import Logica_Persistencia.Persistencia.ProductoDAO;
import java.util.*;


/**
 *
 * @author Malena
 */
public class TiendaService {
    private ProductoDAO dao = new ProductoDAO();

    public void agregarProducto(int codigo, String nombre, double precio) {
        dao.guardar(new Producto(codigo, nombre, precio));
    }

    public List<Producto> obtenerProductos() {
        return dao.listar();
    }
}
