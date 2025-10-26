package Capa_persistencia;
import java.io.*;
import java.util.*;

/**
 *
 * @author Malena
 */
public class TestPersonaDAO {
    public static void main(String[] args) {
        PersonaDAO dao = new PersonaDAO();
        dao.guardar(new Persona("Juan", 40));
        dao.guardar(new Persona("María", 32));

        System.out.println("Listado de personas guardadas:");
        for (Persona p : dao.listar()) {
            System.out.println(p);
        }
    }
}
