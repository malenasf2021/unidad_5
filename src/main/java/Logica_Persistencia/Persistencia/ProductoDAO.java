
package Logica_Persistencia.Persistencia;
import java.io.*;
import java.util.*;
import Logica_Persistencia.Modelo.Producto;
/**
 *
 * @author Malena
 */
public class ProductoDAO {
    private final String ARCHIVO = "productos.ser";

    public void guardar(Producto p) {
        List<Producto> lista = listar();
        lista.add(p);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(lista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Producto> listar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (List<Producto>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
}
