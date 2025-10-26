package Capa_persistencia;
import java.io.*;
import java.util.*;

/**
 *
 * @author Malena
 */
class PersonaDAO {
    private final String ARCHIVO = "personasDAO.ser";

    public void guardar(Persona p) {
        List<Persona> lista = listar();
        lista.add(p);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(lista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Persona> listar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (List<Persona>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
}
